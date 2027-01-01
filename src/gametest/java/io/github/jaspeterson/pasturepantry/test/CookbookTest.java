package io.github.jaspeterson.pasturepantry.test;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.phys.Vec3;

import io.github.jaspeterson.pasturepantry.DishItem;
import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.butchery.DryingRackBlockEntity;
import io.github.jaspeterson.pasturepantry.cookbook.Cookbook;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.cookbook.Page;
import io.github.jaspeterson.pasturepantry.cookbook.Place;
import io.github.jaspeterson.pasturepantry.kitchen.AgingShelfBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.BrickOvenBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.FermentingCrockBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.FoodClock;
import io.github.jaspeterson.pasturepantry.kitchen.GrillBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.StockpotBlockEntity;

public class CookbookTest {
	private static final BlockPos BLOCK = new BlockPos(1, 1, 1);
	private static final int DAY = 24000;

	@GameTest
	public void everyDishIsInTheCookbook(GameTestHelper helper) {
		Map<Item, Page> pages = Cookbook.pages(helper.getLevel().getServer().getRecipeManager()).stream()
				.collect(Collectors.toMap(page -> page.food().value(), page -> page));
		List<Item> missing = BuiltInRegistries.ITEM.stream().filter(DishItem.class::isInstance).filter(dish -> !pages.containsKey(dish)).toList();
		helper.assertTrue(missing.isEmpty(), "Dishes that nothing makes: " + missing);
		pages.values().forEach(page -> page.ways().forEach(way -> {
			helper.assertTrue(!way.ingredients().isEmpty(), page.food() + " should have ingredients");
			way.ingredients().forEach(ingredient -> helper.assertTrue(ingredient.items().findAny().isPresent(),
					page.food() + " has an ingredient that doesn't exist"));
		}));

		Page.Way paella = pages.get(ModItems.REEF_PAELLA).ways().getFirst();
		helper.assertTrue(paella.place() == Place.STOCKPOT && paella.ingredients().size() == 5 && paella.count() == 2
				&& paella.container().isPresent(), "Reef Paella should be right, got " + paella);
		List<Place> oil = pages.get(ModItems.COOKING_OIL).ways().stream().map(Page.Way::place).toList();
		helper.assertValueEqual(oil, List.of(Place.STOCKPOT, Place.STOCKPOT), "ways to make cooking oil");
		helper.succeed();
	}

	@GameTest
	public void sneakingPutsTheCookbookDown(GameTestHelper helper) {
		BlockPos counter = new BlockPos(1, 1, 1);
		helper.setBlock(counter, Blocks.OAK_PLANKS);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.COOKBOOK, 1);
		Hands.click(helper, player, counter);
		helper.assertBlockPresent(Blocks.AIR, counter.above());
		player.setShiftKeyDown(true);
		Hands.click(helper, player, counter);
		helper.assertBlockPresent(ModBlocks.COOKBOOK, counter.above());
		helper.setBlock(counter, Blocks.AIR);
		helper.assertBlockPresent(Blocks.AIR, counter.above());
		helper.succeed();
	}

	/** Every station writes down what it makes, but only for the one who made it, and only once it is done. */
	@GameTest
	public void makingFoodDiscoversIt(GameTestHelper helper) {
		ServerLevel level = helper.getLevel();
		Visitor cook = Visitor.arrive(helper, new Vec3(1, 1, 3));
		Visitor other = Visitor.arrive(helper, new Vec3(3, 1, 3));
		RecipeManager recipes = level.getServer().getRecipeManager();
		List<Page> pages = Cookbook.pagesFor(cook, recipes);
		helper.assertValueEqual(pages.size(), Cookbook.pages(recipes).size(), "foods in a new cookbook");
		helper.assertTrue(pages.stream().noneMatch(Page::isDiscovered), "A new cookbook shouldn't say how to make anything");

		helper.setBlock(BLOCK, ModBlocks.KITCHEN_COUNTER);
		Hands.hold(cook, ModItems.FLOUR, 2);
		Hands.click(helper, cook, BLOCK);
		Hands.click(helper, cook, BLOCK, 3);
		assertNotMade(helper, cook, ModItems.WHEAT_DOUGH);
		Hands.click(helper, cook, BLOCK);
		assertMade(helper, cook, ModItems.WHEAT_DOUGH);

		helper.setBlock(BLOCK, ModBlocks.MILLSTONE);
		Hands.hold(cook, Items.WHEAT, 1);
		Hands.click(helper, cook, BLOCK);
		Hands.click(helper, cook, BLOCK, 4);
		assertMade(helper, cook, ModItems.FLOUR);

		helper.setBlock(BLOCK, ModBlocks.AGING_SHELF);
		Hands.hold(cook, ModItems.FRESH_CHEESE_WHEEL, 1);
		Hands.click(helper, cook, BLOCK, 0.2, 0.2);
		Hands.empty(cook);
		Hands.click(helper, cook, BLOCK, 0.2, 0.2);
		assertNotMade(helper, cook, ModItems.FRESH_CHEESE_WHEEL);
		helper.getBlockEntity(BLOCK, AgingShelfBlockEntity.class).age(level, FoodClock.now(level) + DAY);
		Hands.click(helper, cook, BLOCK, 0.2, 0.2);
		assertMade(helper, cook, ModItems.AGED_CHEESE_WHEEL);

		helper.setBlock(BLOCK, ModBlocks.DRYING_RACK);
		DryingRackBlockEntity rack = helper.getBlockEntity(BLOCK, DryingRackBlockEntity.class);
		Hands.hold(cook, ModItems.RAW_VENISON, 1);
		Hands.click(helper, cook, BLOCK, 0.2, 0.2);
		Hands.empty(cook);
		rack.dry(level, DAY);
		Hands.click(helper, cook, BLOCK, 0.2, 0.2);
		assertMade(helper, cook, ModItems.JERKY);

		helper.setBlock(BLOCK, ModBlocks.FERMENTING_CROCK);
		for (Item ingredient : List.of(ModItems.QUAIL_EGG, ModItems.QUAIL_EGG, Items.BEETROOT, ModItems.QUAIL_EGG)) {
			Hands.hold(cook, ingredient, 1);
			Hands.click(helper, cook, BLOCK);
		}
		helper.getBlockEntity(BLOCK, FermentingCrockBlockEntity.class).ferment(level, FoodClock.now(level) + DAY);
		Hands.click(helper, cook, BLOCK);
		assertMade(helper, cook, ModItems.PICKLED_QUAIL_EGGS);

		helper.setBlock(BLOCK, ModBlocks.BRICK_OVEN);
		BrickOvenBlockEntity oven = helper.getBlockEntity(BLOCK, BrickOvenBlockEntity.class);
		oven.addWood(new ItemStack(Items.OAK_LOG));
		oven.light();
		Hands.hold(cook, ModItems.UNBAKED_MACARONI, 1);
		Hands.click(helper, cook, BLOCK);
		run(400, () -> BrickOvenBlockEntity.serverTick(level, oven.getBlockPos(), oven.getBlockState(), oven));
		assertNotMade(helper, cook, ModItems.BAKED_MACARONI);
		Hands.click(helper, cook, BLOCK);
		assertMade(helper, cook, ModItems.BAKED_MACARONI);

		helper.setBlock(BLOCK, Blocks.CAMPFIRE);
		CampfireBlockEntity fire = helper.getBlockEntity(BLOCK, CampfireBlockEntity.class);
		fire.placeFood(level, cook, new ItemStack(ModItems.CORN));
		assertMade(helper, cook, ModItems.ROASTED_CORN);

		BlockPos above = BLOCK.above();
		helper.setBlock(above, ModBlocks.GRILL);
		GrillBlockEntity grill = helper.getBlockEntity(above, GrillBlockEntity.class);
		Hands.hold(cook, ModItems.RAW_VENISON, 1);
		Hands.click(helper, cook, above, 0.2, 0.2);
		Hands.empty(cook);
		cook.setShiftKeyDown(true);
		Hands.click(helper, cook, above, 0.2, 0.2);
		cook.setShiftKeyDown(false);
		assertNotMade(helper, cook, ModItems.COOKED_VENISON);
		Hands.hold(cook, ModItems.RAW_VENISON, 1);
		Hands.click(helper, cook, above, 0.2, 0.2);
		run(150, () -> GrillBlockEntity.serverTick(level, grill.getBlockPos(), grill.getBlockState(), grill));
		Hands.click(helper, cook, above, 0.2, 0.2);
		run(150, () -> GrillBlockEntity.serverTick(level, grill.getBlockPos(), grill.getBlockState(), grill));
		Hands.click(helper, cook, above, 0.2, 0.2);
		assertMade(helper, cook, ModItems.COOKED_VENISON);

		helper.setBlock(above, ModBlocks.SKILLET);
		SkilletBlockEntity pan = helper.getBlockEntity(above, SkilletBlockEntity.class);
		for (Item ingredient : List.of(ModItems.FLOUR, ModItems.RAW_SAUSAGE, ModItems.QUAIL_EGG, ModItems.QUAIL_EGG)) {
			Hands.hold(cook, ingredient, 1);
			Hands.click(helper, cook, above);
		}
		run(160, () -> SkilletBlockEntity.serverTick(level, pan.getBlockPos(), pan.getBlockState(), pan));
		Hands.click(helper, cook, above);
		run(160, () -> SkilletBlockEntity.serverTick(level, pan.getBlockPos(), pan.getBlockState(), pan));
		Hands.click(helper, cook, above);
		assertMade(helper, cook, ModItems.SCOTCH_EGGS);

		helper.setBlock(above, ModBlocks.STOCKPOT);
		StockpotBlockEntity pot = helper.getBlockEntity(above, StockpotBlockEntity.class);
		for (Item ingredient : List.of(ModItems.ONION, ModItems.BONE_BROTH, ModItems.ONION, Items.BREAD, ModItems.AGED_CHEESE)) {
			Hands.hold(cook, ingredient, 1);
			Hands.click(helper, cook, above);
		}
		run(200, () -> StockpotBlockEntity.serverTick(level, pot.getBlockPos(), pot.getBlockState(), pot));
		Hands.click(helper, cook, above);
		run(200, () -> StockpotBlockEntity.serverTick(level, pot.getBlockPos(), pot.getBlockState(), pot));
		assertNotMade(helper, cook, ModItems.FRENCH_ONION_SOUP);
		Hands.hold(cook, Items.BOWL, 1);
		Hands.click(helper, cook, above);
		assertMade(helper, cook, ModItems.FRENCH_ONION_SOUP);
		helper.assertItemEntityCountIs(Items.BOWL, above, 2, 1);

		assertInRecipeBook(helper, cook, "jam_toast", false);
		new ItemStack(ModItems.JAM_TOAST).onCraftedBy(cook, 1);
		assertInRecipeBook(helper, cook, "jam_toast", true);
		assertInRecipeBook(helper, cook, "cooked_venison", true);
		assertInRecipeBook(helper, cook, "fruit_salad", false);
		assertMade(helper, cook, ModItems.JAM_TOAST);
		new ItemStack(ModBlocks.PLATE).onCraftedBy(cook, 1);
		assertNotMade(helper, cook, ModBlocks.PLATE);
		new ItemStack(ModItems.COOKBOOK).onCraftedBy(cook, 1);
		assertNotMade(helper, cook, ModItems.COOKBOOK);

		helper.assertValueEqual((int) Cookbook.pagesFor(cook, recipes).stream().filter(Page::isDiscovered).count(), Discoveries.of(cook).size(),
				"recipes in the cookbook");
		helper.assertTrue(Discoveries.of(other).isEmpty(), "Watching shouldn't teach anything");
		var respawned = level.getServer().getPlayerList().respawn(cook, false, Entity.RemovalReason.KILLED);
		assertMade(helper, respawned, ModItems.JAM_TOAST);
		level.getServer().getPlayerList().remove(respawned);
		other.leave();
		helper.succeed();
	}

	/** Nothing may unlock a food in the recipe book of a crafting table or furnace before it has been made. */
	@GameTest
	public void ingredientsDontGiveRecipesAway(GameTestHelper helper) {
		helper.getLevel().getServer().getAdvancements().getAllAdvancements().stream()
				.filter(holder -> !holder.value().criteria().keySet().equals(Set.of("has_the_recipe")))
				.forEach(holder -> holder.value().rewards().recipes().forEach(key -> {
					Identifier id = key.identifier();
					Item item = BuiltInRegistries.ITEM.getValue(id);
					boolean food = id.getNamespace().equals(PasturePantry.MOD_ID) && item.components().has(DataComponents.FOOD);
					helper.assertFalse(food || id.getPath().startsWith("bread"), holder.id() + " gives away " + id);
				}));
		helper.succeed();
	}

	private static void assertInRecipeBook(GameTestHelper helper, Visitor cook, String recipe, boolean expected) {
		helper.assertValueEqual(cook.getRecipeBook().contains(ResourceKey.create(Registries.RECIPE, PasturePantry.id(recipe))), expected,
				recipe + " in the recipe book");
	}

	private static void run(int ticks, Runnable tick) {
		for (int i = 0; i < ticks; i++) {
			tick.run();
		}
	}

	private static void assertMade(GameTestHelper helper, Player cook, ItemLike food) {
		helper.assertTrue(Discoveries.of(cook).contains(BuiltInRegistries.ITEM.getKey(food.asItem())), food.asItem() + " should be discovered");
	}

	private static void assertNotMade(GameTestHelper helper, Player cook, ItemLike food) {
		helper.assertFalse(Discoveries.of(cook).contains(BuiltInRegistries.ITEM.getKey(food.asItem())), food.asItem() + " shouldn't be discovered");
	}
}
