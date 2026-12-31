package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.animation.KeyframeAnimation;

import org.jspecify.annotations.Nullable;

public class BirdModel extends PastureModel {
	private final KeyframeAnimation flap;
	private final @Nullable KeyframeAnimation pose;

	/** @param pose the animation for the pose it strikes now and then, if it has one */
	public BirdModel(AnimalModel model, @Nullable String pose) {
		super(model);
		flap = model.animation("flap");
		this.pose = pose == null ? null : model.animation(pose);
	}

	@Override
	public void setupAnim(PastureRenderState state) {
		super.setupAnim(state);
		flap.apply(time(state), state.flap);
		if (pose != null) {
			pose.apply(state.pose, state.ageInTicks);
		}
	}
}
