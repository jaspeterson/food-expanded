package io.github.jaspeterson.pasturepantry.client;

import java.util.ArrayList;
import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletBlock;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletRecipe;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

/** Draws the food in a skillet. When it is flipped, it hops and lands with its cooked side up. */
public class SkilletRenderer implements BlockEntityRenderer<SkilletBlockEntity, SkilletRenderer.State> {
	/** The height of the inside of the pan in its model. */
	private static final float SURFACE = 1 / 16F;
	private static final float SPREAD = 0.14F;
	private static final float SCALE = 0.3F;
	private static final float SCALE_ALONE = 0.42F;
	private static final float FLIP_TICKS = 10;
	private static final float FLIP_HEIGHT = 0.5F;

	private final ItemModelResolver itemModels;

	public SkilletRenderer(BlockEntityRendererProvider.Context context) {
		this.itemModels = context.itemModelResolver();
	}

	public static class State extends BlockEntityRenderState {
		private final List<ItemStackRenderState> food = new ArrayList<>();
		private float rotation;
		/** From 0 when the flip starts to 1 when the food has landed. */
		private float flip;
	}

	@Override
	public State createRenderState() {
		return new State();
	}

	@Override
	public void extractRenderState(SkilletBlockEntity pan, State state, float partialTick, Vec3 camera,
			ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(pan, state, partialTick, camera, breakProgress);
		state.rotation = -pan.getBlockState().getValue(SkilletBlock.FACING).toYRot();
		state.flip = Math.clamp(pan.ticksSinceFlip(partialTick) / FLIP_TICKS, 0F, 1F);
		state.food.clear();

		ItemStack cooked = pan.cookedSide();
		List<ItemStack> food = pan.ingredients();
		if (!cooked.isEmpty()) {
			food = new ArrayList<>();
			for (int i = 0; i < Math.min(cooked.getCount(), SkilletRecipe.MAX_INGREDIENTS); i++) {
				food.add(cooked);
			}
		}
		int seed = (int) pan.getBlockPos().asLong();
		for (ItemStack stack : food) {
			ItemStackRenderState item = new ItemStackRenderState();
			this.itemModels.updateForTopItem(item, stack, ItemDisplayContext.NONE, pan.getLevel(), null, seed);
			state.food.add(item);
		}
	}

	@Override
	public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
		boolean alone = state.food.size() == 1;
		for (int i = 0; i < state.food.size(); i++) {
			pose.pushPose();
			pose.translate(0.5F, SURFACE + Mth.sin(state.flip * Mth.PI) * FLIP_HEIGHT, 0.5F);
			pose.rotateDegrees(Axis.YP, state.rotation);
			if (!alone) {
				pose.translate((i & 1) == 0 ? -SPREAD : SPREAD, 0, (i >> 1) == 0 ? -SPREAD : SPREAD);
			}
			pose.rotateDegrees(Axis.XP, 180 * (1 - state.flip));
			ServingRenderer.layDown(state.food.get(i), pose, collector, state.lightCoords, alone ? 0 : i * 20, alone ? SCALE_ALONE : SCALE, 0);
			pose.popPose();
		}
	}
}
