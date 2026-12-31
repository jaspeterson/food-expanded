package io.github.jaspeterson.pasturepantry.animals;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;

import org.jspecify.annotations.Nullable;

/** Wanders on land and water. Ducks look for water, and mostly stay once they are on it. */
public class DuckStrollGoal extends RandomStrollGoal {
	private static final float STAY_ON_WATER = 0.8F;
	private static final float GO_TO_WATER = 0.3F;
	private static final int DISTANCE = 10;
	private static final int HEIGHT = 3;
	private static final int TRIES = 20;

	public DuckStrollGoal(PathfinderMob mob, double speed) {
		super(mob, speed);
	}

	@Override
	protected @Nullable Vec3 getPosition() {
		if (mob.getRandom().nextFloat() < (mob.isInWater() ? STAY_ON_WATER : GO_TO_WATER)) {
			Vec3 water = findWater();
			if (water != null) {
				return water;
			}
		}
		return LandRandomPos.getPos(mob, DISTANCE, HEIGHT);
	}

	private @Nullable Vec3 findWater() {
		RandomSource random = mob.getRandom();
		for (int i = 0; i < TRIES; i++) {
			BlockPos pos = mob.blockPosition().offset(random.nextIntBetweenInclusive(-DISTANCE, DISTANCE),
					random.nextIntBetweenInclusive(-HEIGHT, HEIGHT), random.nextIntBetweenInclusive(-DISTANCE, DISTANCE));
			if (mob.level().getFluidState(pos).is(FluidTags.WATER) && mob.level().getBlockState(pos.above()).isAir() && mob.isWithinHome(pos)) {
				return Vec3.atBottomCenterOf(pos);
			}
		}
		return null;
	}
}
