package io.github.jaspeterson.pasturepantry.animals;

import java.util.Comparator;
import java.util.EnumSet;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;

import org.jspecify.annotations.Nullable;

/** Walks back to the nearest animal of its kind after wandering off, so that flocks and herds don't drift apart. */
public class StayTogetherGoal extends Goal {
	private static final int AVERAGE_WAIT = 60;
	private static final double SEARCH = 20;
	private static final double SEARCH_HEIGHT = 6;
	private static final double TOO_FAR = 7;
	private static final double CLOSE = 3;

	private final PathfinderMob mob;
	private final double speed;
	private @Nullable PathfinderMob friend;

	public StayTogetherGoal(PathfinderMob mob, double speed) {
		this.mob = mob;
		this.speed = speed;
		setFlags(EnumSet.of(Flag.MOVE));
	}

	@Override
	public boolean canUse() {
		if (mob.getRandom().nextInt(reducedTickDelay(AVERAGE_WAIT)) != 0) {
			return false;
		}
		friend = mob.level().getEntitiesOfClass(PathfinderMob.class, mob.getBoundingBox().inflate(SEARCH, SEARCH_HEIGHT, SEARCH),
				other -> other != mob && other.getType() == mob.getType() && other.isAlive())
				.stream().min(Comparator.comparingDouble(mob::distanceToSqr)).orElse(null);
		return friend != null && mob.distanceToSqr(friend) > TOO_FAR * TOO_FAR;
	}

	@Override
	public boolean canContinueToUse() {
		return friend != null && friend.isAlive() && !mob.getNavigation().isDone() && mob.distanceToSqr(friend) > CLOSE * CLOSE;
	}

	@Override
	public void start() {
		mob.getNavigation().moveTo(friend, speed);
	}

	@Override
	public void stop() {
		friend = null;
		mob.getNavigation().stop();
	}
}
