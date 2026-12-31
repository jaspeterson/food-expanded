package io.github.jaspeterson.pasturepantry.animals;

import java.util.EnumSet;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

import org.jspecify.annotations.Nullable;

/** Runs from people it is scared of. Vanilla's goal for this only sees players that could be fought, so not in Peaceful. */
public class RunAwayGoal extends Goal {
	private static final int RUN = 16;
	private static final int RUN_HEIGHT = 7;
	private static final double VERY_CLOSE = 7;

	private final PastureAnimal animal;
	private final double distance;
	private final double speed;
	private final double sprint;
	private final @Nullable SoundEvent sound;
	private @Nullable Player person;
	private @Nullable Path path;

	/** @param sprint its speed while the person is very close */
	public RunAwayGoal(PastureAnimal animal, double distance, double speed, double sprint, @Nullable SoundEvent sound) {
		this.animal = animal;
		this.distance = distance;
		this.speed = speed;
		this.sprint = sprint;
		this.sound = sound;
		setFlags(EnumSet.of(Flag.MOVE));
	}

	@Override
	public boolean canUse() {
		person = animal.findScaryPlayer(distance);
		if (person == null || !animal.hasLineOfSight(person)) {
			return false;
		}
		Vec3 away = DefaultRandomPos.getPosAway(animal, RUN, RUN_HEIGHT, person.position());
		if (away == null || person.distanceToSqr(away) < person.distanceToSqr(animal)) {
			return false;
		}
		path = animal.getNavigation().createPath(away.x, away.y, away.z, 0);
		return path != null;
	}

	@Override
	public boolean canContinueToUse() {
		return !animal.getNavigation().isDone();
	}

	@Override
	public void start() {
		animal.getNavigation().moveTo(path, speed);
		if (sound != null) {
			animal.playSound(sound);
		}
	}

	@Override
	public void tick() {
		animal.getNavigation().setSpeedModifier(animal.distanceToSqr(person) < VERY_CLOSE * VERY_CLOSE ? sprint : speed);
	}

	@Override
	public void stop() {
		person = null;
		path = null;
	}
}
