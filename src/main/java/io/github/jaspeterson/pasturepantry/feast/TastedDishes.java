package io.github.jaspeterson.pasturepantry.feast;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;

import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.PasturePantry;

/** Remembers which dishes each player has tasted. Every tenth different one gives them a heart that they keep. */
public final class TastedDishes {
	public static final int DISHES_FOR_A_HEART = 10;
	public static final int MOST_HEARTS = 4;
	private static final int HEART = 2;
	private static final Identifier MODIFIER = PasturePantry.id("varied_diet");
	private static final AttachmentType<Set<Identifier>> TASTED = AttachmentRegistry.<Set<Identifier>>create(PasturePantry.id("tasted_dishes"),
			builder -> builder.persistent(Identifier.CODEC.listOf().xmap(Set::copyOf, List::copyOf)).copyOnDeath()
					.syncWith(Identifier.STREAM_CODEC.apply(ByteBufCodecs.list()).map(Set::copyOf, List::copyOf), AttachmentSyncPredicate.targetOnly()));

	private TastedDishes() {
	}

	public static void init() {
		ServerPlayerEvents.JOIN.register(player -> updateHearts(player, of(player).size()));
		ServerPlayerEvents.AFTER_RESPAWN.register((before, player, alive) -> {
			// The new player doesn't have the list yet.
			updateHearts(player, of(before).size());
			if (!alive) {
				player.setHealth(player.getMaxHealth());
			}
		});
	}

	/** What a player has tasted so far. Works on the client for its own player. */
	public static Set<Identifier> of(Player player) {
		return player.getAttachedOrElse(TASTED, Set.of());
	}

	public static void taste(ServerPlayer player, Item dish) {
		Set<Identifier> tasted = new HashSet<>(of(player));
		if (!tasted.add(BuiltInRegistries.ITEM.getKey(dish))) {
			return;
		}
		player.setAttached(TASTED, Set.copyOf(tasted));
		if (updateHearts(player, tasted.size())) {
			player.heal(HEART);
			player.sendOverlayMessage(Component.translatable("message.pasture_pantry.tasted.heart", tasted.size()));
			player.level().sendParticles(ParticleTypes.HEART, player.getX(), player.getY(0.8), player.getZ(), 6, 0.4, 0.3, 0.4, 0);
			ModSounds.play(player.level(), player.blockPosition(), ModSounds.TASTED_HEART);
		}
	}

	/** Returns whether this changed how many extra hearts the player has. */
	private static boolean updateHearts(ServerPlayer player, int dishes) {
		int hearts = Math.min(MOST_HEARTS, dishes / DISHES_FOR_A_HEART);
		AttributeInstance health = player.getAttribute(Attributes.MAX_HEALTH);
		AttributeModifier current = health.getModifier(MODIFIER);
		int before = current == null ? 0 : (int) current.amount() / HEART;
		if (hearts == before) {
			return false;
		}
		health.removeModifier(MODIFIER);
		if (hearts > 0) {
			health.addPermanentModifier(new AttributeModifier(MODIFIER, hearts * HEART, AttributeModifier.Operation.ADD_VALUE));
		}
		return true;
	}
}
