package io.github.jaspeterson.pasturepantry.feast;

import java.util.HashSet;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.phys.AABB;

import io.github.jaspeterson.pasturepantry.ModEffects;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

/** Eating from a plate is better at a table with many different things on it, and better still in company. */
public final class SharedTable {
	/** How far from the plate the table reaches. */
	public static final int REACH = 5;
	private static final int HEIGHT = 2;
	/** The least variety that makes a difference. */
	public static final int SHARED = 3;
	/** From here on it is a feast, which makes Hearty stronger, and stronger again in company. */
	public static final int FEAST = 8;
	/** Each different food counts as one, and a centerpiece as this much more. */
	private static final int CENTERPIECE = 2;
	private static final int MOST_MINUTES = 12;
	/** How many others at the table count, and how many minutes each of them adds. */
	private static final int MOST_COMPANY = 4;
	private static final int MINUTES_PER_COMPANION = 2;
	private static final int MINUTE = 1200;

	private SharedTable() {
	}

	/** How much variety there is on the tableware around here. */
	public static int variety(ServerLevel level, BlockPos plate) {
		Set<Item> foods = new HashSet<>();
		for (BlockPos pos : BlockPos.betweenClosed(plate.offset(-REACH, -HEIGHT, -REACH), plate.offset(REACH, HEIGHT, REACH))) {
			if (level.isLoaded(pos) && level.getBlockState(pos).is(ModTags.TABLEWARE)
					&& level.getBlockEntity(pos) instanceof ServingBlockEntity dish) {
				for (int pile = 0; pile < dish.layout().piles(); pile++) {
					ItemStack food = dish.getPile(pile);
					if (food.has(DataComponents.CONSUMABLE)) {
						foods.add(food.getItem());
					}
				}
			}
		}
		int centerpieces = (int) foods.stream().filter(food -> new ItemStack(food).is(ModTags.CENTERPIECES)).count();
		return foods.size() + centerpieces * CENTERPIECE;
	}

	/** How many other players are at the table. They don't have to sit or eat. */
	public static int company(ServerLevel level, BlockPos plate, Player eater) {
		AABB table = new AABB(plate).inflate(REACH, HEIGHT, REACH);
		return Math.min(MOST_COMPANY, level.getEntitiesOfClass(Player.class, table,
				other -> other != eater && other.isAlive() && !other.isSpectator()).size());
	}

	/**
	 * Gives Hearty for a minute for each bit of variety and two for each companion, on top of what the food itself gives.
	 * Call this while the food is still on the plate, so that it counts too.
	 */
	public static void reward(ServerLevel level, BlockPos plate, Player player, ItemStack eaten) {
		int variety = variety(level, plate);
		if (variety < SHARED || !eaten.has(DataComponents.FOOD)) {
			return;
		}
		int company = company(level, plate, player);
		int minutes = Math.min(variety, MOST_MINUTES) + company * MINUTES_PER_COMPANION;
		boolean feast = variety >= FEAST;
		int strength = !feast ? 0 : company == 0 ? 1 : 2;
		player.addEffect(new MobEffectInstance(ModEffects.HEARTY, heartyTicks(eaten) + minutes * MINUTE, strength));
		player.sendOverlayMessage(Component.translatable("message.pasture_pantry.shared_table." + (feast ? "feast" : "shared")
				+ (company == 0 ? "_alone" : ""), minutes, company + 1));
		level.sendParticles(ParticleTypes.HAPPY_VILLAGER, plate.getX() + 0.5, plate.getY() + 0.5, plate.getZ() + 0.5, 6, 0.4, 0.2, 0.4, 0);
		ModSounds.play(level, plate, feast ? ModSounds.TABLE_FEAST : ModSounds.TABLE_SHARED);
	}

	/** How long the food would make somebody Hearty by itself. */
	private static int heartyTicks(ItemStack food) {
		Consumable consumable = food.get(DataComponents.CONSUMABLE);
		return consumable == null ? 0 : consumable.onConsumeEffects().stream()
				.filter(ApplyStatusEffectsConsumeEffect.class::isInstance).map(ApplyStatusEffectsConsumeEffect.class::cast)
				.flatMap(effect -> effect.effects().stream()).filter(effect -> effect.is(ModEffects.HEARTY))
				.mapToInt(MobEffectInstance::getDuration).max().orElse(0);
	}
}
