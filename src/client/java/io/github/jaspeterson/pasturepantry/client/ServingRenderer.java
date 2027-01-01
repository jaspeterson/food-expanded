package io.github.jaspeterson.pasturepantry.client;

import java.util.ArrayList;
import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

/**
 * Draws what is on a piece of tableware. Flat item sprites lie down; anything with a 3D model stands up.
 *
 * <p>Items are drawn in the {@link ItemDisplayContext#NONE} context, which nothing else in the game uses for
 * items like these. A food can have its own placed model by selecting on {@code display_context: none} in its
 * item definition, with no code.
 */
public class ServingRenderer<T extends ServingBlockEntity> implements BlockEntityRenderer<T, ServingRenderer.State> {
	private static final int MAX_VISIBLE = 4;
	private static final float SPRITE_THICKNESS = 1 / 16F;
	/** How deep a carcass is from front to back in its model, which hangs upright. */
	private static final float CARCASS_DEPTH = 8 / 16F;
	/** How far apart two carcasses or sides of meat lie on a butcher's block. */
	private static final float SIDE_BY_SIDE = 7 / 16F;

	private final ItemModelResolver itemModels;

	public ServingRenderer(BlockEntityRendererProvider.Context context) {
		this.itemModels = context.itemModelResolver();
	}

	public static class State extends BlockEntityRenderState {
		private final List<Pile> piles = new ArrayList<>();
		private ServingBlock.Layout layout;
		private float rotation;
		/** Whether models lie on their backs, as carcasses do on a butcher's block. */
		private boolean onItsBack;
	}

	private record Pile(int index, int count, ItemStackRenderState item) {
	}

	@Override
	public State createRenderState() {
		return new State();
	}

	@Override
	public void extractRenderState(T serving, State state, float partialTick, Vec3 camera,
			ModelFeatureRenderer.CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(serving, state, partialTick, camera, breakProgress);
		state.layout = serving.layout();
		state.rotation = -serving.getBlockState().getValue(ServingBlock.FACING).toYRot();
		state.onItsBack = serving.getBlockState().is(ModBlocks.BUTCHERS_BLOCK);
		state.piles.clear();
		int seed = (int) serving.getBlockPos().asLong();
		for (int index = 0; index < state.layout.piles(); index++) {
			ItemStack stack = serving.getPile(index);
			// A mug shows its drink in its own model.
			if (!stack.isEmpty() && !serving.getBlockState().is(ModBlocks.MUG)) {
				ItemStackRenderState item = new ItemStackRenderState();
				this.itemModels.updateForTopItem(item, stack, ItemDisplayContext.NONE, serving.getLevel(), null, seed + index);
				state.piles.add(new Pile(index, stack.getCount(), item));
			}
		}
	}

	@Override
	public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
		float scale = state.layout.foodScale();
		for (Pile pile : state.piles) {
			boolean standing = pile.item().usesBlockLight();
			boolean onItsBack = standing && state.onItsBack;
			// Standing food hides what is under it, so only flat sprites are drawn as a stack. Two models on their backs fit side by side.
			int visible = Math.min(pile.count(), onItsBack ? 2 : standing ? 1 : MAX_VISIBLE);
			for (int layer = 0; layer < visible; layer++) {
				pose.pushPose();
				pose.translate(offset(state.layout, pile.index() & 1), state.layout.surface() / 16F,
						offset(state.layout, pile.index() >> 1));
				if (onItsBack) {
					pose.rotateDegrees(Axis.YP, state.rotation + 180);
					pose.translate((layer - (visible - 1) / 2F) * SIDE_BY_SIDE, CARCASS_DEPTH / 2 * scale, 0);
					pose.rotateDegrees(Axis.XP, 90);
					pose.scale(scale, scale, scale);
					pile.item().submit(pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
				} else {
					layDown(pile.item(), pose, collector, state.lightCoords, state.rotation + layer * 35, scale, layer);
				}
				pose.popPose();
			}
		}
	}

	/** Draws an item resting on the current position: sprites flat, and 3D models upright. */
	static void layDown(ItemStackRenderState item, PoseStack pose, SubmitNodeCollector collector, int light,
			float rotation, float scale, int layer) {
		pose.rotateDegrees(Axis.YP, rotation);
		if (item.usesBlockLight()) {
			// Models are built facing north, while sprites face south.
			pose.rotateDegrees(Axis.YP, 180);
			pose.translate(0, scale / 2, 0);
		} else {
			pose.translate(0, (layer + 0.5F) * SPRITE_THICKNESS * scale, 0);
			pose.rotateDegrees(Axis.XP, -90);
		}
		pose.scale(scale, scale, scale);
		item.submit(pose, collector, light, OverlayTexture.NO_OVERLAY, 0);
	}

	/** Draws an item hanging down from the current position. */
	static void hang(ItemStackRenderState item, PoseStack pose, SubmitNodeCollector collector, int light, float scale) {
		if (item.usesBlockLight()) {
			// Models are built facing north, while sprites face south.
			pose.rotateDegrees(Axis.YP, 180);
		}
		pose.translate(0, -scale / 2, 0);
		pose.scale(scale, scale, scale);
		item.submit(pose, collector, light, OverlayTexture.NO_OVERLAY, 0);
	}

	private static float offset(ServingBlock.Layout layout, int side) {
		return layout.piles() == 1 ? 0.5F : 0.27F + side * 0.46F;
	}
}
