package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.animals.Duck;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class DuckRenderer extends PastureRenderer<Duck> {
	private static final Identifier ADULT = texture("duck");
	private static final Identifier BABY = texture("duckling");

	public DuckRenderer(EntityRendererProvider.Context context) {
		super(context, "duck", DuckModel::new, "duckling", DuckModel::new, 0.3F);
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
