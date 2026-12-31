package io.github.jaspeterson.pasturepantry.client;

import com.mojang.blaze3d.vertex.PoseStack;

import io.github.jaspeterson.pasturepantry.animals.Crab;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

/** A crab goes where it is headed with its side first. Young ones are just smaller. */
public class CrabRenderer extends PastureRenderer<Crab> {
	private static final float SIDEWAYS = 90;
	private static final float YOUNG_SIZE = 0.5F;
	// A pig's colors stand in until Astra's crab is accepted.
	private static final Identifier TEXTURE = vanilla("pig/pig_temperate");

	public CrabRenderer(EntityRendererProvider.Context context) {
		super(context, "placeholder/crab", CrabRenderer::model, "placeholder/crab", CrabRenderer::model, 0.3F);
	}

	/** Its eyes always point the way its shell does. */
	private static PastureModel model(AnimalModel model) {
		return new PastureModel(model, "snap") {
			@Override
			protected void look(PastureRenderState state) {
			}
		};
	}

	@Override
	protected void setupRotations(PastureRenderState state, PoseStack pose, float bodyRotation, float scale) {
		super.setupRotations(state, pose, bodyRotation + SIDEWAYS, scale);
	}

	@Override
	protected void scale(PastureRenderState state, PoseStack pose) {
		if (state.isBaby) {
			pose.scale(YOUNG_SIZE, YOUNG_SIZE, YOUNG_SIZE);
		}
	}

	@Override
	public Identifier getTextureLocation(PastureRenderState state) {
		return TEXTURE;
	}
}
