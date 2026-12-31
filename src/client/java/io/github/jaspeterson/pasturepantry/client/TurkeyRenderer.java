package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.animals.Turkey;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class TurkeyRenderer extends PastureRenderer<Turkey> {
	private static final Identifier TOM = texture("turkey_tom");
	private static final Identifier HEN = texture("turkey_hen");
	private static final Identifier POULT = texture("poult");

	public TurkeyRenderer(EntityRendererProvider.Context context) {
		super(context, "turkey", model -> new BirdModel(model, "display"), "poult", model -> new BirdModel(model, null), 0.5F);
	}

	@Override
	public Identifier getTextureLocation(PastureRenderState state) {
		return state.isBaby ? POULT : state.showy ? TOM : HEN;
	}

	@Override
	public void extractRenderState(Turkey turkey, PastureRenderState state, float partialTick) {
		super.extractRenderState(turkey, state, partialTick);
		state.flap = turkey.flap(partialTick);
		state.showy = turkey.isTom();
	}
}
