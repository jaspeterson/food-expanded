package io.github.jaspeterson.pasturepantry.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import io.github.jaspeterson.pasturepantry.kitchen.CookwareBlock;
import io.github.jaspeterson.pasturepantry.kitchen.SpotCookingBlockEntity;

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
import net.minecraft.world.phys.Vec3;

/** Draws the four pieces of food on a grill, in an oven, or on a drying rack. */
public class SpotRenderer<T extends SpotCookingBlockEntity> implements BlockEntityRenderer<T, SpotRenderer.State> {
	private static final float FLIP_TICKS = 10;
	private static final float FLIP_HEIGHT = 0.5F;

	/**
	 * Where the food goes, in blocks.
	 *
	 * @param surface the height it rests on, or hangs from
	 * @param spread  how far each piece is from the middle of the group
	 * @param forward how far the group is moved toward the front of the block
	 * @param turns   whether the spots turn with the block. If not, they stay under the same part of the crosshair.
	 * @param flips   whether pieces hop when they turn cooked
	 * @param hangs   whether pieces hang upright instead of lying down
	 */
	public record Layout(float surface, float spread, float forward, float scale, boolean turns, boolean flips,
			boolean hangs) {
		public static final Layout GRILL = new Layout(2 / 16F, 0.22F, 0, 0.4F, false, true, false);
		public static final Layout OVEN = new Layout(6 / 16F, 0.18F, 0.14F, 0.34F, true, false, false);
		public static final Layout RACK = new Layout(13 / 16F, 0.2F, 0, 0.5F, false, false, true);
	}

	private final ItemModelResolver itemModels;
	private final Layout layout;

	public SpotRenderer(BlockEntityRendererProvider.Context context, Layout layout) {
		this.itemModels = context.itemModelResolver();
		this.layout = layout;
	}

	public static class State extends BlockEntityRenderState {
		private final ItemStackRenderState[] food = new ItemStackRenderState[SpotCookingBlockEntity.SPOTS];
		/** From 0 when the flip starts to 1 when the food has landed. */
		private final float[] flip = new float[SpotCookingBlockEntity.SPOTS];
		private float rotation;
	}

	@Override
	public State createRenderState() {
		return new State();
	}

	@Override
	public void extractRenderState(T cooker, State state, float partialTick, Vec3 camera,
			ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(cooker, state, partialTick, camera, breakProgress);
		state.rotation = -cooker.getBlockState().getValue(CookwareBlock.FACING).toYRot();
		int seed = (int) cooker.getBlockPos().asLong();
		for (int spot = 0; spot < state.food.length; spot++) {
			state.food[spot] = new ItemStackRenderState();
			this.itemModels.updateForTopItem(state.food[spot], cooker.shown(spot), ItemDisplayContext.NONE, cooker.getLevel(), null, seed + spot);
			state.flip[spot] = this.layout.flips() ? Math.clamp(cooker.ticksSinceTurned(spot, partialTick) / FLIP_TICKS, 0F, 1F) : 1;
		}
	}

	@Override
	public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
		for (int spot = 0; spot < state.food.length; spot++) {
			if (state.food[spot].isEmpty()) {
				continue;
			}
			float x = (spot & 1) == 0 ? -this.layout.spread() : this.layout.spread();
			// An oven fills from the front, where food is easiest to see.
			boolean back = (spot >> 1) == 0 != this.layout.turns();
			float z = back ? -this.layout.spread() : this.layout.spread();
			pose.pushPose();
			pose.translate(0.5F, this.layout.surface() + Mth.sin(state.flip[spot] * Mth.PI) * FLIP_HEIGHT, 0.5F);
			if (this.layout.turns()) {
				pose.rotateDegrees(Axis.YP, state.rotation);
			}
			pose.translate(x, 0, z + this.layout.forward());
			if (!this.layout.turns()) {
				pose.rotateDegrees(Axis.YP, state.rotation);
			}
			if (this.layout.hangs()) {
				ServingRenderer.hang(state.food[spot], pose, collector, state.lightCoords, this.layout.scale());
			} else {
				pose.rotateDegrees(Axis.XP, 180 * (1 - state.flip[spot]));
				ServingRenderer.layDown(state.food[spot], pose, collector, state.lightCoords, 0, this.layout.scale(), 0);
			}
			pose.popPose();
		}
	}
}
