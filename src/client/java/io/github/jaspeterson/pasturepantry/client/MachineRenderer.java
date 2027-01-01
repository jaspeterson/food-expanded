package io.github.jaspeterson.pasturepantry.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.kitchen.CookwareBlock;
import io.github.jaspeterson.pasturepantry.kitchen.MachineBlock;
import io.github.jaspeterson.pasturepantry.kitchen.MachineBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.MillstoneBlockEntity;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/** Draws a machine's moving part, and the food in it if it can be seen. */
public class MachineRenderer<T extends MachineBlockEntity> implements BlockEntityRenderer<T, MachineRenderer.State> {
	public enum Motion {
		/** A stone that turns a quarter for each stroke, with the grain lying on top. */
		MILLSTONE("millstone_wheel", 12 / 16F, 0.4F),
		/** A plunger that goes down and up again with each stroke. */
		CHURN("butter_churn_plunger", 0, 0),
		/** A plate that is screwed down farther with each stroke, onto the food below it. */
		PRESS("cheese_press_plate", 3 / 16F, 0.55F);

		private final ItemStack part = new ItemStack(Items.STICK);
		private final float foodHeight;
		private final float foodScale;

		/** @param part an item model with the part where it sits at rest, drawn as if it were a whole block */
		Motion(String part, float foodHeight, float foodScale) {
			this.part.set(DataComponents.ITEM_MODEL, PasturePantry.id(part));
			this.foodHeight = foodHeight;
			this.foodScale = foodScale;
		}
	}

	/** What an animal drags around the millstone, drawn like the stone. In its own class, because items aren't ready when this one loads. */
	private static final class Arm {
		private static final ItemStack PART = new ItemStack(Items.STICK);

		static {
			PART.set(DataComponents.ITEM_MODEL, PasturePantry.id("millstone_arm"));
		}
	}

	private static final float PLUNGE_DEPTH = 5 / 16F;
	private static final float PRESS_DEPTH = 4 / 16F;

	private final ItemModelResolver itemModels;

	public MachineRenderer(BlockEntityRendererProvider.Context context) {
		this.itemModels = context.itemModelResolver();
	}

	public static class State extends BlockEntityRenderState {
		private final ItemStackRenderState part = new ItemStackRenderState();
		private final ItemStackRenderState arm = new ItemStackRenderState();
		private final ItemStackRenderState food = new ItemStackRenderState();
		private Motion motion;
		private float rotation;
		private float position;
		private float progress;
	}

	@Override
	public State createRenderState() {
		return new State();
	}

	@Override
	public void extractRenderState(T machine, State state, float partialTick, Vec3 camera,
			ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(machine, state, partialTick, camera, breakProgress);
		state.motion = switch (((MachineBlock) machine.getBlockState().getBlock()).tool()) {
			case CHURN -> Motion.CHURN;
			case PRESS -> Motion.PRESS;
			default -> Motion.MILLSTONE;
		};
		state.rotation = 180 - machine.getBlockState().getValue(CookwareBlock.FACING).toYRot();
		state.position = machine.turned(partialTick);
		state.progress = machine.progress();

		int seed = (int) machine.getBlockPos().asLong();
		this.itemModels.updateForTopItem(state.part, state.motion.part, ItemDisplayContext.NONE, machine.getLevel(), null, seed);
		boolean pulled = machine instanceof MillstoneBlockEntity millstone && millstone.isPulled();
		this.itemModels.updateForTopItem(state.arm, pulled ? Arm.PART : ItemStack.EMPTY, ItemDisplayContext.NONE, machine.getLevel(), null, seed);
		// The press shows the finished cheese. Flour is part of the millstone's own model.
		ItemStack food = state.motion == Motion.CHURN ? ItemStack.EMPTY
				: state.motion == Motion.PRESS && !machine.output().isEmpty() ? machine.output() : machine.input();
		this.itemModels.updateForTopItem(state.food, food, ItemDisplayContext.NONE, machine.getLevel(), null, seed);
	}

	@Override
	public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
		float turn = state.motion == Motion.MILLSTONE ? -90 * (state.position % 4) : 0;
		float drop = switch (state.motion) {
			case MILLSTONE -> 0;
			case CHURN -> Mth.abs(Mth.sin(state.position * Mth.PI)) * PLUNGE_DEPTH;
			case PRESS -> state.progress * PRESS_DEPTH;
		};

		pose.pushPose();
		pose.translate(0.5F, 0.5F - drop, 0.5F);
		pose.rotateDegrees(Axis.YP, state.rotation + turn);
		state.part.submit(pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
		if (!state.arm.isEmpty()) {
			state.arm.submit(pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
		}
		pose.popPose();

		if (!state.food.isEmpty()) {
			pose.pushPose();
			pose.translate(0.5F, state.motion.foodHeight, 0.5F);
			ServingRenderer.layDown(state.food, pose, collector, state.lightCoords, state.rotation + 180 + turn, state.motion.foodScale, 0);
			pose.popPose();
		}
	}
}
