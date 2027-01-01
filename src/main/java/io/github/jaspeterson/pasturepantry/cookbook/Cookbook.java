package io.github.jaspeterson.pasturepantry.cookbook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.crafting.SingleRecipeInput;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

import io.github.jaspeterson.pasturepantry.DishItem;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.kitchen.CrockRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.PrepRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.StockpotRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.TimedRecipe;

/**
 * Writes the cookbook from the recipes that are really in the game, so it is never out of date and also shows what a
 * data pack changed. When somebody opens the book, the server sends what they have made before.
 */
public final class Cookbook {
	/**
	 * Opens the book on the client.
	 *
	 * @param pages what the reader has discovered
	 * @param total how many pages there could be
	 */
	public record OpenPayload(List<Page> pages, int total) implements CustomPacketPayload {
		public static final Type<OpenPayload> TYPE = new Type<>(PasturePantry.id("open_cookbook"));
		static final StreamCodec<RegistryFriendlyByteBuf, OpenPayload> STREAM_CODEC = StreamCodec.composite(
				Page.STREAM_CODEC.apply(ByteBufCodecs.list()), OpenPayload::pages,
				ByteBufCodecs.VAR_INT, OpenPayload::total,
				OpenPayload::new);

		@Override
		public Type<OpenPayload> type() {
			return TYPE;
		}
	}

	/** Tells a player that this food is now in their cookbook. */
	public record DiscoveredPayload(Holder<Item> food) implements CustomPacketPayload {
		public static final Type<DiscoveredPayload> TYPE = new Type<>(PasturePantry.id("discovered_recipe"));
		static final StreamCodec<RegistryFriendlyByteBuf, DiscoveredPayload> STREAM_CODEC =
				Item.STREAM_CODEC.map(DiscoveredPayload::new, DiscoveredPayload::food);

		@Override
		public Type<DiscoveredPayload> type() {
			return TYPE;
		}
	}

	private Cookbook() {
	}

	public static void init() {
		PayloadTypeRegistry.clientboundPlay().register(OpenPayload.TYPE, OpenPayload.STREAM_CODEC);
		PayloadTypeRegistry.clientboundPlay().register(DiscoveredPayload.TYPE, DiscoveredPayload.STREAM_CODEC);
	}

	public static void open(ServerPlayer player) {
		ModSounds.play(player.level(), player.blockPosition(), ModSounds.COOKBOOK_OPEN);
		if (ServerPlayNetworking.canSend(player, OpenPayload.TYPE)) {
			List<Page> all = pages(player.level().getServer().getRecipeManager());
			ServerPlayNetworking.send(player, new OpenPayload(discovered(player, all), all.size()));
		}
	}

	/** Those of these pages that this player can read. */
	public static List<Page> discovered(Player player, List<Page> pages) {
		Set<Identifier> made = Discoveries.of(player);
		return pages.stream().filter(page -> made.contains(BuiltInRegistries.ITEM.getKey(page.food().value()))).toList();
	}

	/** Every food, with the finished dishes first. */
	public static List<Page> pages(RecipeManager recipes) {
		Map<Item, List<Page.Way>> ways = new HashMap<>();
		recipes.getRecipes().forEach(holder -> {
			if (holder.id().identifier().getNamespace().equals(PasturePantry.MOD_ID)) {
				read(holder.value(), ways);
			}
		});
		return ways.entrySet().stream()
				.sorted(Comparator.comparing((Map.Entry<Item, List<Page.Way>> entry) -> !(entry.getKey() instanceof DishItem))
						.thenComparing(entry -> BuiltInRegistries.ITEM.getId(entry.getKey())))
				.map(entry -> new Page(BuiltInRegistries.ITEM.wrapAsHolder(entry.getKey()),
						entry.getValue().stream().sorted(Comparator.comparing(Page.Way::place)).toList()))
				.toList();
	}

	private static void read(Recipe<?> recipe, Map<Item, List<Page.Way>> ways) {
		switch (recipe) {
			case StockpotRecipe pot -> add(ways, pot.result(), Place.STOCKPOT, pot.ingredients(), pot.container());
			case SkilletRecipe pan -> add(ways, pan.result(), Place.SKILLET, pan.ingredients(), Optional.empty());
			case CrockRecipe crock -> add(ways, crock.result(), Place.CROCK, crock.ingredients(), crock.container());
			case PrepRecipe prep -> add(ways, prep.result(), Place.of(prep.tool()), Collections.nCopies(prep.count(), prep.ingredient()),
					Optional.empty());
			case TimedRecipe timed -> add(ways, timed.result(), switch (timed.kind()) {
				case BAKING -> Place.OVEN;
				case AGING -> Place.SHELF;
				case DRYING -> Place.RACK;
				case SMOKING -> Place.SMOKE;
			}, List.of(timed.ingredient()), Optional.empty());
			// Furnaces and smokers cook the same things, so the grill stands for all of them.
			case CampfireCookingRecipe fire -> add(ways, fire.assemble(new SingleRecipeInput(ItemStack.EMPTY)), Place.GRILL,
					List.of(fire.input()), Optional.empty());
			case ShapelessRecipe crafting -> add(ways, crafting.assemble(CraftingInput.EMPTY), Place.CRAFTING,
					crafting.placementInfo().ingredients(), Optional.empty());
			default -> {
			}
		}
	}

	private static void add(Map<Item, List<Page.Way>> ways, ItemStackTemplate made, Place place, List<Ingredient> ingredients,
			Optional<ItemStackTemplate> container) {
		add(ways, made.create(), place, ingredients, container);
	}

	private static void add(Map<Item, List<Page.Way>> ways, ItemStack made, Place place, List<Ingredient> ingredients,
			Optional<ItemStackTemplate> container) {
		if (covers(made)) {
			ways.computeIfAbsent(made.getItem(), item -> new ArrayList<>()).add(new Page.Way(place, List.copyOf(ingredients), made.getCount(), container));
		}
	}

	/** Whether this is something that the book could teach: our own food, and bread, which we changed. */
	static boolean covers(ItemStack made) {
		boolean ours = BuiltInRegistries.ITEM.getKey(made.getItem()).getNamespace().equals(PasturePantry.MOD_ID);
		return ours && !made.is(ModItems.COOKBOOK) || made.is(Items.BREAD);
	}
}
