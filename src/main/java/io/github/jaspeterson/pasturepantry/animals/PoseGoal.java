package io.github.jaspeterson.pasturepantry.animals;

import java.util.EnumSet;
import java.util.function.BooleanSupplier;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.goal.Goal;

/** Now and then, an animal stops to strike its own pose, such as a duck that tips over to look for food under water. */
public class PoseGoal extends Goal {
	private final PastureAnimal animal;
	private final int length;
	private final int averageWait;
	private final SoundEvent sound;
	private final BooleanSupplier possible;
	private int ticksLeft;

	/**
	 * @param length as long as the animation, in ticks
	 * @param possible whether the animal is in the right place for it, which also has to stay true
	 */
	public PoseGoal(PastureAnimal animal, int length, int averageWait, SoundEvent sound, BooleanSupplier possible) {
		this.animal = animal;
		this.length = length;
		this.averageWait = averageWait;
		this.sound = sound;
		this.possible = possible;
		setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
	}

	@Override
	public boolean canUse() {
		return animal.getRandom().nextInt(reducedTickDelay(averageWait)) == 0 && possible.getAsBoolean();
	}

	@Override
	public boolean canContinueToUse() {
		return ticksLeft > 0 && possible.getAsBoolean();
	}

	@Override
	public boolean requiresUpdateEveryTick() {
		return true;
	}

	@Override
	public void start() {
		ticksLeft = length;
		animal.getNavigation().stop();
		animal.setPosing(true);
		animal.playSound(sound);
	}

	@Override
	public void tick() {
		ticksLeft--;
	}

	@Override
	public void stop() {
		animal.setPosing(false);
	}
}
