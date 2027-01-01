package io.github.jaspeterson.pasturepantry.feast;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;

import io.github.jaspeterson.pasturepantry.PasturePantry;

/** Remembers which dishes each player has ever tasted, for the cookbook. */
public final class TastedDishes {
	/** Worlds from before December 31, 2026 may still have hearts that never ran out. */
	private static final Identifier OLD_HEARTS = PasturePantry.id("varied_diet");
	private static final AttachmentType<Set<Identifier>> TASTED = AttachmentRegistry.<Set<Identifier>>create(PasturePantry.id("tasted_dishes"),
			builder -> builder.persistent(Identifier.CODEC.listOf().xmap(Set::copyOf, List::copyOf)).copyOnDeath()
					.syncWith(Identifier.STREAM_CODEC.apply(ByteBufCodecs.list()).map(Set::copyOf, List::copyOf), AttachmentSyncPredicate.targetOnly()));

	private TastedDishes() {
	}

	public static void init() {
		ServerPlayerEvents.JOIN.register(player -> player.getAttribute(Attributes.MAX_HEALTH).removeModifier(OLD_HEARTS));
	}

	/** What a player has tasted so far. Works on the client for its own player. */
	public static Set<Identifier> of(Player player) {
		return player.getAttachedOrElse(TASTED, Set.of());
	}

	public static void taste(ServerPlayer player, Item dish) {
		Set<Identifier> tasted = new HashSet<>(of(player));
		if (tasted.add(BuiltInRegistries.ITEM.getKey(dish))) {
			player.setAttached(TASTED, Set.copyOf(tasted));
		}
	}
}
