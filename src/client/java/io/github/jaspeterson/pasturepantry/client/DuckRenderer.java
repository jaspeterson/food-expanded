package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.animals.Duck;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class DuckRenderer extends PastureRenderer<Duck> {
	// A chicken stands in until Astra's duck is accepted. Then these become our own textures, and the models lose "placeholder/".
	private static final Identifier ADULT = vanilla("chicken/chicken_temperate");
	private static final Identifier BABY = vanilla("chicken/chicken_temperate_baby");

	public DuckRenderer(EntityRendererProvider.Context context) {
		super(context, "placeholder/duck", DuckModel::new, "placeholder/duckling", DuckModel::new, 0.3F);
	}

	@Override
	public Identifier getTextureLocation(PastureRenderState state) {
		return state.isBaby ? BABY : ADULT;
	}

	@Override
	public void extractRenderState(Duck duck, PastureRenderState state, float partialTick) {
		super.extractRenderState(duck, state, partialTick);
		state.swim = duck.swim(partialTick);
		state.flap = duck.flap(partialTick);
	}
}
