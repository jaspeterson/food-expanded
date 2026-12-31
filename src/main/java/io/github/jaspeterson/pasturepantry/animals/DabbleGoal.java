package io.github.jaspeterson.pasturepantry.animals;

import java.util.EnumSet;

import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.world.entity.ai.goal.Goal;

/** Now and then, a floating duck tips over to look for food under water. */
public class DabbleGoal extends Goal {
	/** As long as the duck's dabble animation. */
	public static final int LENGTH = 60;
	private static final int AVERAGE_WAIT = 300;

	private final Duck duck;
	private int ticksLeft;

	public DabbleGoal(Duck duck) {
		this.duck = duck;
		setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
	}

	@Override
	public boolean canUse() {
		return isFloating() && duck.getRandom().nextInt(reducedTickDelay(AVERAGE_WAIT)) == 0;
	}

	@Override
	public boolean canContinueToUse() {
		return ticksLeft > 0 && isFloating();
	}

	@Override
	public boolean requiresUpdateEveryTick() {
		return true;
	}

	@Override
	public void start() {
		ticksLeft = LENGTH;
		duck.getNavigation().stop();
		duck.setDabbling(true);
		duck.playSound(ModSounds.DUCK_DABBLE);
	}

	@Override
	public void tick() {
		ticksLeft--;
	}

	@Override
	public void stop() {
		duck.setDabbling(false);
	}

	private boolean isFloating() {
		return duck.isInWater() && !duck.onGround();
	}
}
