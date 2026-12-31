package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.animals.Turkey;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class TurkeyRenderer extends PastureRenderer<Turkey> {
	// Big chickens stand in until Astra's turkey is accepted.
	private static final Identifier TOM = vanilla("chicken/chicken_warm");
	private static final Identifier HEN = vanilla("chicken/chicken_temperate");
	private static final Identifier POULT = vanilla("chicken/chicken_warm_baby");

	public TurkeyRenderer(EntityRendererProvider.Context context) {
		super(context, "placeholder/turkey", model -> new BirdModel(model, "display"), "placeholder/poult", model -> new BirdModel(model, null), 0.5F);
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
