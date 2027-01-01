package io.github.jaspeterson.pasturepantry.feast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.StringUtil;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;

import io.github.jaspeterson.pasturepantry.ModEffects;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.PasturePantry;

/**
 * Remembers the last dishes each player ate. Many different ones make the player Wholesome. Variety decides how many
 * hearts that gives, and how filling the dishes were decides how long it lasts.
 */
public final class Diet {
	/** How many dishes back the game looks. */
	public static final int REMEMBERED = 12;
	public static final int DISHES_FOR_A_HEART = 3;
	/** What each point of hunger that a dish restores adds to the time. */
	public static final int TICKS_PER_HUNGER = 200;

	private record Meal(Identifier dish, int hunger) {
		private static final Codec<Meal> CODEC = RecordCodecBuilder.create(instance -> instance.group(
				Identifier.CODEC.fieldOf("dish").forGetter(Meal::dish),
				Codec.INT.fieldOf("hunger").forGetter(Meal::hunger)
		).apply(instance, Meal::new));
	}

	/** Dying starts it over, because it isn't copied then. */
	private static final AttachmentType<List<Meal>> RECENT = AttachmentRegistry.<List<Meal>>create(PasturePantry.id("recent_meals"),
			builder -> builder.persistent(Meal.CODEC.listOf()));

	private Diet() {
	}

	/** Loads this class, which registers everything in it. */
	public static void init() {
	}

	/** Call this while the dish is still whole. */
	public static void eat(ServerPlayer player, ItemStack dish) {
		List<Meal> recent = new ArrayList<>(player.getAttachedOrElse(RECENT, List.of()));
		FoodProperties food = dish.get(DataComponents.FOOD);
		recent.add(new Meal(BuiltInRegistries.ITEM.getKey(dish.getItem()), food == null ? 0 : food.nutrition()));
		if (recent.size() > REMEMBERED) {
			recent.removeFirst();
		}
		player.setAttached(RECENT, List.copyOf(recent));
		reward(player, recent);
	}

	private static void reward(ServerPlayer player, List<Meal> recent) {
		// The same dish counts once, with its best serving.
		Map<Identifier, Integer> different = new HashMap<>();
		recent.forEach(meal -> different.merge(meal.dish, meal.hunger, Math::max));
		int hearts = different.size() / DISHES_FOR_A_HEART;
		int ticks = different.values().stream().mapToInt(Integer::intValue).sum() * TICKS_PER_HUNGER;
		if (hearts == 0 || ticks == 0) {
			return;
		}
		MobEffectInstance before = player.getEffect(ModEffects.WHOLESOME);
		// The game keeps whatever is better, so a worse diet never takes anything away. It only stops adding to it.
		player.addEffect(new MobEffectInstance(ModEffects.WHOLESOME, ticks, hearts - 1));
		if (before == null || before.getAmplifier() < hearts - 1) {
			player.sendOverlayMessage(Component.translatable("message.pasture_pantry.diet.wholesome", different.size(),
					StringUtil.formatTickDuration(ticks, player.level().tickRateManager().tickrate())));
			player.level().sendParticles(ParticleTypes.HEART, player.getX(), player.getY(0.8), player.getZ(), 2 + hearts, 0.4, 0.3, 0.4, 0);
			ModSounds.play(player.level(), player.blockPosition(), ModSounds.DIET_WHOLESOME);
		}
	}
}
