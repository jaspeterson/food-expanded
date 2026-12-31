package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Decides when each of the duck's animations plays. What they look like is in the animation file. */
public class DuckModel extends EntityModel<DuckRenderState> {
	private static final int MILLIS_PER_TICK = 50;
	/** With this, a walk that takes one second matches the pace of vanilla's animals. */
	private static final float WALK_PACE = 2;
	/** How much sooner a slow walk uses the whole movement. */
	private static final float WALK_STRENGTH = 2.5F;
	/** How much faster the feet paddle when the duck is going somewhere. */
	private static final float PADDLE_PACE = 2;

	private final ModelPart head;
	private final KeyframeAnimation idle;
	private final KeyframeAnimation walk;
	private final KeyframeAnimation swim;
	private final KeyframeAnimation flap;
	private final KeyframeAnimation dabble;

	public DuckModel(AnimalModel model) {
		super(model.root());
		head = model.root().createPartLookup().apply("head");
		if (head == null) {
			throw new IllegalArgumentException("A duck needs a bone called head");
		}
		idle = model.animation("idle");
		walk = model.animation("walk");
		swim = model.animation("swim");
		flap = model.animation("flap");
		dabble = model.animation("dabble");
	}

	@Override
	public void setupAnim(DuckRenderState state) {
		super.setupAnim(state);
		long time = (long) (state.ageInTicks * MILLIS_PER_TICK);
		float land = 1 - state.swim;
		idle.apply(time, 1);
		walk.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, WALK_PACE, WALK_STRENGTH * land * (1 - state.flap));
		swim.apply(time + (long) (state.walkAnimationPos * MILLIS_PER_TICK * PADDLE_PACE), state.swim);
		flap.apply(time, state.flap);
		dabble.apply(state.dabble, state.ageInTicks);
		if (!state.dabble.isStarted()) {
			head.xRot += state.xRot * Mth.DEG_TO_RAD;
			head.yRot += state.yRot * Mth.DEG_TO_RAD;
		}
	}
}
