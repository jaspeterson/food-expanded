package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.animation.KeyframeAnimation;

public class DuckModel extends BirdModel {
	/** How much faster the feet paddle when the duck is going somewhere. */
	private static final float PADDLE_PACE = 2;

	private final KeyframeAnimation swim;

	public DuckModel(AnimalModel model) {
		super(model, "dabble");
		swim = model.animation("swim");
	}

	@Override
	public void setupAnim(PastureRenderState state) {
		super.setupAnim(state);
		swim.apply(time(state) + ticks(state.walkAnimationPos * PADDLE_PACE), state.swim);
	}
}
