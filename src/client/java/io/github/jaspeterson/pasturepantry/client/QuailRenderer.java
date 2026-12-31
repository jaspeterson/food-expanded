package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.animals.Quail;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class QuailRenderer extends PastureRenderer<Quail> {
	// Small chickens stand in until Astra's quail is accepted.
	private static final Identifier ADULT = vanilla("chicken/chicken_cold");
	private static final Identifier CHICK = vanilla("chicken/chicken_cold_baby");

	public QuailRenderer(EntityRendererProvider.Context context) {
		super(context, "placeholder/quail", model -> new BirdModel(model, null), "placeholder/quail_chick", model -> new BirdModel(model, null), 0.2F);
	}

	@Override
	public Identifier getTextureLocation(PastureRenderState state) {
		return state.isBaby ? CHICK : ADULT;
	}

	@Override
	public void extractRenderState(Quail quail, PastureRenderState state, float partialTick) {
		super.extractRenderState(quail, state, partialTick);
		state.flap = quail.flap(partialTick);
	}
}
