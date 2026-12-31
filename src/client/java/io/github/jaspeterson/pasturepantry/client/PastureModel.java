package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import org.jspecify.annotations.Nullable;

/** Decides when an animal's animations play. What they look like is in the animation file. */
public class PastureModel extends EntityModel<PastureRenderState> {
	private static final int MILLIS_PER_TICK = 50;
	/** With this, a walk that takes one second matches the pace of vanilla's animals. */
	private static final float WALK_PACE = 2;
	/** How much sooner a slow walk uses the whole movement. */
	private static final float WALK_STRENGTH = 2.5F;

	private final ModelPart head;
	private final KeyframeAnimation idle;
	private final KeyframeAnimation walk;
	private final @Nullable KeyframeAnimation pose;

	/** @param pose the animation for the pose it strikes now and then, if it has one */
	public PastureModel(AnimalModel model, @Nullable String pose) {
		super(model.root());
		head = model.root().createPartLookup().apply("head");
		if (head == null) {
			throw new IllegalArgumentException("An animal needs a bone called head");
		}
		idle = model.animation("idle");
		walk = model.animation("walk");
		this.pose = pose == null ? null : model.animation(pose);
	}

	@Override
	public void setupAnim(PastureRenderState state) {
		super.setupAnim(state);
		idle.apply(time(state), 1);
		walk.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, WALK_PACE, WALK_STRENGTH * (1 - state.swim) * (1 - state.flap));
		if (pose != null) {
			pose.apply(state.pose, state.ageInTicks);
		}
		if (!state.pose.isStarted()) {
			look(state);
		}
	}

	/** Turns the head to what the animal is looking at. */
	protected void look(PastureRenderState state) {
		head.xRot += state.xRot * Mth.DEG_TO_RAD;
		head.yRot += state.yRot * Mth.DEG_TO_RAD;
	}

	/** In milliseconds, for animations that never stop. */
	protected static long time(PastureRenderState state) {
		return ticks(state.ageInTicks);
	}

	protected static long ticks(float ticks) {
		return (long) (ticks * MILLIS_PER_TICK);
	}
}
