package io.github.jaspeterson.pasturepantry.kitchen;

import com.mojang.serialization.Codec;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import io.github.jaspeterson.pasturepantry.PasturePantry;

/**
 * Time for food that ages, ferments, or dries. The game's own count of ticks stands still while a night is slept
 * through, so this adds those nights to it.
 */
public final class FoodClock extends SavedData {
	/** Ticks in an hour of the game's day. */
	private static final int HOUR = 1000;
	private static final SavedDataType<FoodClock> TYPE = new SavedDataType<>(PasturePantry.id("food_clock"), () -> new FoodClock(0),
			Codec.LONG.fieldOf("slept").codec().xmap(FoodClock::new, clock -> clock.slept), DataFixTypes.SAVED_DATA_COMMAND_STORAGE);

	/** Ticks slept through since the world began. */
	private long slept;

	private FoodClock(long slept) {
		this.slept = slept;
	}

	private static FoodClock of(ServerLevel level) {
		return level.getServer().getDataStorage().computeIfAbsent(TYPE);
	}

	/** The time now. Only the server knows it. */
	public static long now(Level level) {
		return level instanceof ServerLevel server ? server.getGameTime() + of(server).slept : level.getGameTime();
	}

	/** Lets time pass at once, as sleeping does. */
	public static void skip(ServerLevel level, long ticks) {
		if (ticks > 0) {
			FoodClock clock = of(level);
			clock.slept += ticks;
			clock.setDirty();
		}
	}

	/** Says how long this many ticks are, to put in a message. */
	public static Component describe(long ticks) {
		long hours = Math.ceilDiv(ticks, HOUR);
		return hours <= 1 ? Component.translatable("message.pasture_pantry.time_left.soon")
				: Component.translatable("message.pasture_pantry.time_left.hours", hours);
	}
}
