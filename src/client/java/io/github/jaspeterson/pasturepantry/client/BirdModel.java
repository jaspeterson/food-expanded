package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.animation.KeyframeAnimation;

import org.jspecify.annotations.Nullable;

public class BirdModel extends PastureModel {
	private final KeyframeAnimation flap;

	public BirdModel(AnimalModel model, @Nullable String pose) {
		super(model, pose);
		flap = model.animation("flap");
	}

	@Override
	public void setupAnim(PastureRenderState state) {
		super.setupAnim(state);
		flap.apply(time(state), state.flap);
	}
}
