package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.animals.Quail;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class QuailRenderer extends PastureRenderer<Quail> {
	private static final Identifier ADULT = texture("quail");
	private static final Identifier CHICK = texture("quail_chick");

	public QuailRenderer(EntityRendererProvider.Context context) {
		super(context, "quail", model -> new BirdModel(model, null), "quail_chick", model -> new BirdModel(model, null), 0.2F);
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
