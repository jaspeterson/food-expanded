package io.github.jaspeterson.pasturepantry.client;

import java.util.ArrayList;
import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import io.github.jaspeterson.pasturepantry.kitchen.CookwareBlock;
import io.github.jaspeterson.pasturepantry.kitchen.CookwareBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.FermentingCrockBlock;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

/** Draws the ingredients in a ring inside a pot or crock. */
public class StockpotRenderer<T extends CookwareBlockEntity<?>> implements BlockEntityRenderer<T, StockpotRenderer.State> {
	/**
	 * Where the ingredients lie, with 1 as the width of a block.
	 *
	 * @param surface how high up
	 * @param radius  how far from the middle
	 * @param scale   the size of each ingredient
	 * @param back    how far the middle of the pot is from the middle of the block, away from its front
	 */
	public record Shape(float surface, float radius, float scale, float back) {
		public static final Shape STOCKPOT = new Shape(8 / 16F, 0.2F, 0.26F, 0);
		public static final Shape CROCK = new Shape(10 / 16F, 0.1F, 0.2F, 1.6F / 16);
	}

	private final ItemModelResolver itemModels;
	private final Shape shape;

	public StockpotRenderer(BlockEntityRendererProvider.Context context, Shape shape) {
		this.shape = shape;
		this.itemModels = context.itemModelResolver();
	}

	public static class State extends BlockEntityRenderState {
		private final List<ItemStackRenderState> ingredients = new ArrayList<>();
		private float rotation;
	}

	@Override
	public State createRenderState() {
		return new State();
	}

	@Override
	public void extractRenderState(T pot, State state, float partialTick, Vec3 camera,
			ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(pot, state, partialTick, camera, breakProgress);
		state.rotation = -pot.getBlockState().getValue(CookwareBlock.FACING).toYRot();
		state.ingredients.clear();
		int seed = (int) pot.getBlockPos().asLong();
		// Nothing can be seen in a crock with its lid on.
		boolean closed = pot.getBlockState().getValueOrElse(FermentingCrockBlock.STAGE, FermentingCrockBlock.Stage.OPEN) == FermentingCrockBlock.Stage.CLOSED;
		for (ItemStack stack : closed ? List.<ItemStack>of() : pot.ingredients()) {
			ItemStackRenderState item = new ItemStackRenderState();
			this.itemModels.updateForTopItem(item, stack, ItemDisplayContext.NONE, pot.getLevel(), null, seed);
			state.ingredients.add(item);
		}
	}

	@Override
	public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
		int count = state.ingredients.size();
		for (int i = 0; i < count; i++) {
			pose.pushPose();
			pose.translate(0.5F, this.shape.surface(), 0.5F);
			pose.rotateDegrees(Axis.YP, state.rotation);
			pose.translate(0, 0, -this.shape.back());
			pose.rotateDegrees(Axis.YP, 360F * i / count);
			pose.translate(0, 0, count == 1 ? 0 : this.shape.radius());
			ServingRenderer.layDown(state.ingredients.get(i), pose, collector, state.lightCoords, 25, this.shape.scale(), i % 2);
			pose.popPose();
		}
	}
}
