package io.github.jaspeterson.pasturepantry.cookbook;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.crafting.SingleRecipeInput;

import io.github.jaspeterson.pasturepantry.PasturePantry;

/** Remembers which foods each player has made. Only for those, their cookbook says how, so the rest is left to find out. */
public final class Discoveries {
	private static final AttachmentType<Set<Identifier>> DISCOVERED = AttachmentRegistry.<Set<Identifier>>create(
			PasturePantry.id("discovered_recipes"),
			builder -> builder.persistent(Identifier.CODEC.listOf().xmap(Set::copyOf, List::copyOf)).copyOnDeath());

	private Discoveries() {
	}

	/** Loads this class, which registers what it remembers. */
	public static void init() {
	}

	/** What a player has made so far. Only the server knows it. */
	public static Set<Identifier> of(Player player) {
		return player.getAttachedOrElse(DISCOVERED, Set.of());
	}

	/** Call this when a player finishes this or takes it out. Anything that the cookbook doesn't teach is ignored. */
	public static void made(Player player, ItemStack food) {
		if (!(player instanceof ServerPlayer cook) || food.isEmpty()) {
			return;
		}
		Identifier id = BuiltInRegistries.ITEM.getKey(food.getItem());
		Set<Identifier> discovered = new HashSet<>(of(cook));
		RecipeManager recipes = cook.level().getServer().getRecipeManager();
		if (!Cookbook.covers(food) || !discovered.add(id) || Cookbook.pages(recipes).stream().noneMatch(page -> food.is(page.food()))) {
			return;
		}
		cook.setAttached(DISCOVERED, Set.copyOf(discovered));
		// The recipe books of crafting tables and furnaces can show it from now on, too.
		cook.awardRecipes(recipes.getRecipes().stream().filter(holder -> switch (holder.value()) {
			case ShapelessRecipe crafting -> crafting.assemble(CraftingInput.EMPTY).is(food.getItem());
			case AbstractCookingRecipe cooking -> cooking.assemble(new SingleRecipeInput(ItemStack.EMPTY)).is(food.getItem());
			default -> false;
		}).toList());
		if (ServerPlayNetworking.canSend(cook, Cookbook.DiscoveredPayload.TYPE)) {
			ServerPlayNetworking.send(cook, new Cookbook.DiscoveredPayload(BuiltInRegistries.ITEM.wrapAsHolder(food.getItem())));
		}
	}
}
