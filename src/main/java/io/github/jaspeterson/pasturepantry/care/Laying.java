package io.github.jaspeterson.pasturepantry.care;

import io.github.jaspeterson.pasturepantry.animals.Bird;

import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.chicken.Chicken;

/** The time until a bird lays its next egg, for vanilla's chickens and our own birds. */
final class Laying {
	static final int NEVER = Integer.MAX_VALUE;

	private Laying() {
	}

	static int timeLeft(Animal animal) {
		if (animal.isBaby()) {
			return NEVER;
		}
		return switch (animal) {
			case Chicken chicken when !chicken.isChickenJockey() -> chicken.eggTime;
			case Bird bird when bird.laysEggs() -> bird.eggTime();
			default -> NEVER;
		};
	}

	static void setTimeLeft(Animal animal, int ticks) {
		if (animal instanceof Chicken chicken) {
			chicken.eggTime = ticks;
		} else if (animal instanceof Bird bird) {
			bird.setEggTime(ticks);
		}
	}
}
