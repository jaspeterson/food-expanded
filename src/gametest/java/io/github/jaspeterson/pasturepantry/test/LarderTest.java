package io.github.jaspeterson.pasturepantry.test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.GameType;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.ModRecipes;
import io.github.jaspeterson.pasturepantry.kitchen.CookwareRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.FermentingCrockBlock;
import io.github.jaspeterson.pasturepantry.kitchen.FermentingCrockBlock.Stage;
import io.github.jaspeterson.pasturepantry.kitchen.FermentingCrockBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.FoodClock;
import io.github.jaspeterson.pasturepantry.kitchen.TimedRecipe;

/** The fermenting crock, preserves, and the dishes that use the newer crops. */
public class LarderTest {
	private static final BlockPos CROCK = new BlockPos(1, 1, 1);
	private static final int DAY = 24000;

	@GameTest
	public void vegetablesFermentInACrock(GameTestHelper helper) {
		ferment(helper, ModItems.SAUERKRAUT, 3, Items.AIR, ModItems.CABBAGE, ModItems.CABBAGE, ModItems.CABBAGE);
		ferment(helper, ModItems.KIMCHI, 3, Items.AIR, ModItems.CABBAGE, ModItems.CHILI_PEPPER, ModItems.GARLIC, ModItems.CABBAGE);
		ferment(helper, ModItems.SOY_SAUCE, 3, Items.GLASS_BOTTLE, ModItems.SOYBEANS, ModItems.SOYBEANS, Items.WHEAT, ModItems.SOYBEANS);
		ferment(helper, ModItems.CURED_OLIVES, 4, Items.AIR, ModItems.OLIVES, ModItems.OLIVES, ModItems.OLIVES, ModItems.OLIVES);
		ferment(helper, ModItems.PICKLED_QUAIL_EGGS, 3, Items.AIR, ModItems.QUAIL_EGG, ModItems.QUAIL_EGG, ModItems.QUAIL_EGG, Items.BEETROOT);
		helper.succeed();
	}

	private static void ferment(GameTestHelper helper, Item result, int servings, Item container, Item... ingredients) {
		helper.setBlock(CROCK, ModBlocks.FERMENTING_CROCK);
		FermentingCrockBlockEntity crock = helper.getBlockEntity(CROCK, FermentingCrockBlockEntity.class);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		for (Item ingredient : ingredients) {
			helper.assertBlockProperty(CROCK, FermentingCrockBlock.STAGE, Stage.OPEN);
			Hands.hold(player, ingredient, 1);
			Hands.click(helper, player, CROCK);
			helper.assertTrue(player.getMainHandItem().isEmpty(), ingredient + " should go in");
		}
		helper.assertBlockProperty(CROCK, FermentingCrockBlock.STAGE, Stage.CLOSED);
		long now = FoodClock.now(helper.getLevel());
		crock.ferment(helper.getLevel(), now + DAY - 1);
		helper.assertBlockProperty(CROCK, FermentingCrockBlock.STAGE, Stage.CLOSED);
		crock.ferment(helper.getLevel(), now + DAY);
		helper.assertBlockProperty(CROCK, FermentingCrockBlock.STAGE, Stage.READY);

		if (container != Items.AIR) {
			// Bare hands can't hold a sauce.
			Hands.click(helper, player, CROCK);
			helper.assertValueEqual(crock.meal().getCount(), servings, "servings left after using an empty hand");
			Hands.hold(player, container, servings);
		}
		Hands.click(helper, player, CROCK, servings);
		helper.assertValueEqual(player.getInventory().countItem(result), servings, "servings of " + result);
		helper.assertBlockProperty(CROCK, FermentingCrockBlock.STAGE, Stage.OPEN);
	}

	@GameTest
	public void aCrockGivesItsIngredientsBack(GameTestHelper helper) {
		helper.setBlock(CROCK, ModBlocks.FERMENTING_CROCK);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.CABBAGE, 3);
		Hands.click(helper, player, CROCK, 3);
		Hands.empty(player);
		player.setShiftKeyDown(true);
		Hands.click(helper, player, CROCK);
		helper.assertBlockProperty(CROCK, FermentingCrockBlock.STAGE, Stage.OPEN);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.CABBAGE), 1, "cabbages taken back");
		helper.getLevel().destroyBlock(helper.absolutePos(CROCK), true);
		helper.assertItemEntityCountIs(ModItems.CABBAGE, CROCK, 2, 2);
		helper.succeed();
	}

	@GameTest
	public void newDishesHaveRecipes(GameTestHelper helper) {
		assertCooks(helper, ModRecipes.STOCKPOT, ModItems.STRAWBERRY_JAM, ModItems.STRAWBERRY, ModItems.STRAWBERRY, ModItems.STRAWBERRY, Items.SUGAR);
		assertCooks(helper, ModRecipes.STOCKPOT, ModItems.GRAPE_JELLY, ModItems.GRAPES, ModItems.GRAPES, ModItems.GRAPES, Items.SUGAR);
		assertCooks(helper, ModRecipes.STOCKPOT, ModItems.LEMON_MARMALADE, ModItems.LEMON, ModItems.LEMON, ModItems.LEMON, Items.SUGAR);
		assertCooks(helper, ModRecipes.STOCKPOT, ModItems.COOKING_OIL, ModItems.OLIVES, ModItems.OLIVES, ModItems.OLIVES);
		for (Item meat : List.of(Items.BEEF, ModItems.RAW_VENISON)) {
			assertCooks(helper, ModRecipes.STOCKPOT, ModItems.FARMHOUSE_CHILI, meat, ModItems.CHILI_PEPPER, ModItems.SOYBEANS,
					ModItems.TOMATO, ModItems.ONION);
		}
		assertCooks(helper, ModRecipes.STOCKPOT, ModItems.LEMON_SHRIMP_PASTA, ModItems.RAW_SHRIMP, ModItems.RAW_SHRIMP, ModItems.RAW_PASTA,
				ModItems.LEMON, ModItems.GARLIC, ModItems.BUTTER);
		assertCooks(helper, ModRecipes.STOCKPOT, ModItems.COOKED_RICE, ModItems.RICE, ModItems.RICE);
		assertCooks(helper, ModRecipes.STOCKPOT, ModItems.FRENCH_ONION_SOUP, ModItems.ONION, ModItems.ONION, ModItems.BONE_BROTH, Items.BREAD,
				ModItems.AGED_CHEESE);
		assertCooks(helper, ModRecipes.STOCKPOT, ModItems.HUNTERS_STEW, ModItems.RAW_VENISON, Items.BROWN_MUSHROOM, Items.CARROT, Items.POTATO);
		assertCooks(helper, ModRecipes.SKILLET, ModItems.SCOTCH_EGGS, ModItems.FLOUR, ModItems.QUAIL_EGG, ModItems.QUAIL_EGG, ModItems.RAW_SAUSAGE);
		assertCooks(helper, ModRecipes.SKILLET, ModItems.VENISON_STEAK_WITH_CHERRY_SAUCE, ModItems.CHERRIES, ModItems.CHERRIES, ModItems.GARLIC,
				ModItems.RAW_VENISON);
		assertCrafts(helper, ModItems.UNBAKED_MACARONI, ModItems.RAW_PASTA, ModItems.AGED_CHEESE, Items.MILK_BUCKET, ModItems.BUTTER, Items.BOWL,
				Items.BOWL);
		assertBakes(helper, ModItems.UNBAKED_MACARONI, ModItems.BAKED_MACARONI);
		for (Item poultry : List.of(Items.CHICKEN, ModItems.RAW_DUCK, ModItems.RAW_TURKEY, ModItems.RAW_QUAIL)) {
			assertCooks(helper, ModRecipes.STOCKPOT, ModItems.CRIMSON_CURRY, poultry, Items.CRIMSON_FUNGUS, Items.NETHER_WART, ModItems.RICE,
					ModItems.ONION);
			assertCrafts(helper, ModItems.UNBAKED_POT_PIE, ModItems.WHEAT_DOUGH, poultry, Items.CARROT, Items.POTATO, ModItems.ONION);
		}
		assertCooks(helper, ModRecipes.STOCKPOT, ModItems.KIMCHI_FRIED_RICE, ModItems.RICE, ModItems.RICE, ModItems.KIMCHI, ModItems.QUAIL_EGG,
				ModItems.SOY_SAUCE);
		assertCooks(helper, ModRecipes.SKILLET, ModItems.TERIYAKI_DUCK, ModItems.RAW_DUCK, ModItems.SOY_SAUCE, Items.SUGAR, ModItems.GARLIC);
		assertCooks(helper, ModRecipes.SKILLET, ModItems.SAUSAGE_AND_SAUERKRAUT, ModItems.RAW_SAUSAGE, ModItems.RAW_SAUSAGE, ModItems.SAUERKRAUT,
				Items.POTATO);

		assertCrafts(helper, ModItems.UNBAKED_FOCACCIA, ModItems.WHEAT_DOUGH, ModItems.CURED_OLIVES, ModItems.GARLIC, ModItems.COOKING_OIL);
		assertBakes(helper, ModItems.UNBAKED_FOCACCIA, ModItems.OLIVE_FOCACCIA);
		assertCrafts(helper, ModItems.UNBAKED_SHORTCAKE, ModItems.WHEAT_DOUGH, ModItems.STRAWBERRY, ModItems.STRAWBERRY, ModItems.BUTTER, Items.SUGAR);
		assertBakes(helper, ModItems.UNBAKED_SHORTCAKE, ModItems.STRAWBERRY_SHORTCAKE);
		assertCrafts(helper, ModItems.FRUIT_SALAD, ModItems.GRAPES, ModItems.STRAWBERRY, Items.APPLE, Items.MELON_SLICE, Items.BOWL);
		assertCrafts(helper, ModItems.JAM_TOAST, Items.BREAD, ModItems.GRAPE_JELLY);
		assertCrafts(helper, ModItems.LEMONADE, ModItems.LEMON, ModItems.LEMON, Items.SUGAR, Items.WATER_BUCKET, Items.GLASS_BOTTLE,
				Items.GLASS_BOTTLE, Items.GLASS_BOTTLE);
		helper.succeed();
	}

	private static <R extends CookwareRecipe> void assertCooks(GameTestHelper helper, RecipeType<R> type, Item expected, Item... ingredients) {
		List<ItemStack> items = Stream.of(ingredients).map(ItemStack::new).toList();
		ItemStack made = CookwareRecipe.find(helper.getLevel(), type, items)
				.map(recipe -> recipe.assemble(new CookwareRecipe.Input(items))).orElse(ItemStack.EMPTY);
		helper.assertTrue(made.is(expected), "Expected " + expected + " but cooked " + made);
	}

	private static void assertBakes(GameTestHelper helper, Item unbaked, Item expected) {
		ItemStack stack = new ItemStack(unbaked);
		ItemStack made = TimedRecipe.Kind.BAKING.find(helper.getLevel(), stack)
				.map(recipe -> recipe.assemble(new SingleRecipeInput(stack))).orElse(ItemStack.EMPTY);
		helper.assertTrue(made.is(expected), "Expected " + expected + " but baked " + made);
	}

	private static void assertCrafts(GameTestHelper helper, Item expected, Item... ingredients) {
		List<ItemStack> grid = new ArrayList<>();
		for (int i = 0; i < 9; i++) {
			grid.add(i < ingredients.length ? new ItemStack(ingredients[i]) : ItemStack.EMPTY);
		}
		CraftingInput input = CraftingInput.of(3, 3, grid);
		ItemStack made = helper.getLevel().recipeAccess().getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel())
				.map(recipe -> recipe.value().assemble(input)).orElse(ItemStack.EMPTY);
		helper.assertTrue(made.is(expected), "Expected " + expected + " but crafted " + made);
	}
}
