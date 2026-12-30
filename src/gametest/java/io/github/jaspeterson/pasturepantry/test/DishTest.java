package io.github.jaspeterson.pasturepantry.test;

import java.util.ArrayList;
import java.util.List;

import io.github.jaspeterson.pasturepantry.ModEffects;
import io.github.jaspeterson.pasturepantry.ModItems;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.GameType;

public class DishTest {
	@GameTest
	public void craftedDishesCraft(GameTestHelper helper) {
		assertCrafts(helper, ModItems.CACTUS_BEEF_WRAP, Items.BREAD, Items.COOKED_BEEF, Items.CACTUS, ModItems.TOMATO);
		assertCrafts(helper, ModItems.CHORUS_SORBET, Items.CHORUS_FRUIT, Items.CHORUS_FRUIT, Items.SNOWBALL,
				Items.SNOWBALL, Items.SUGAR, Items.GLASS_BOTTLE);
		assertCrafts(helper, ModItems.RAW_GARDEN_SKEWER, Items.STICK, Items.STICK, Items.PORKCHOP, ModItems.ONION, ModItems.TOMATO);
		assertCrafts(helper, ModItems.UNBAKED_COBBLER, Items.APPLE, Items.SWEET_BERRIES, ModItems.WHEAT_DOUGH, Items.HONEY_BOTTLE,
				Items.BOWL, Items.BOWL);
		assertCrafts(helper, ModItems.UNBAKED_POT_PIE, ModItems.WHEAT_DOUGH, Items.CHICKEN, Items.CARROT, Items.POTATO, ModItems.ONION);
		assertCrafts(helper, ModItems.UNCOOKED_ROAST, Items.MUTTON, Items.POTATO, Items.CARROT, ModItems.ONION, ModItems.COOKING_OIL,
				Items.BOWL, Items.BOWL);
		assertCrafts(helper, ModItems.UNBAKED_PIZZA, ModItems.WHEAT_DOUGH, ModItems.TOMATO, ModItems.FRESH_CHEESE, ModItems.GARLIC);
		SingleRecipeInput corn = new SingleRecipeInput(new ItemStack(ModItems.CORN));
		ItemStack roasted = helper.getLevel().recipeAccess()
				.getRecipeFor(RecipeType.CAMPFIRE_COOKING, corn, helper.getLevel())
				.map(recipe -> recipe.value().assemble(corn)).orElse(ItemStack.EMPTY);
		helper.assertTrue(roasted.is(ModItems.ROASTED_CORN), "Corn should roast on a campfire, got " + roasted);
		helper.succeed();
	}

	@GameTest
	public void breadIsBakedFromDough(GameTestHelper helper) {
		assertCrafts(helper, Items.AIR, Items.WHEAT, Items.WHEAT, Items.WHEAT);
		SingleRecipeInput dough = new SingleRecipeInput(new ItemStack(ModItems.WHEAT_DOUGH));
		for (var type : List.of(RecipeType.SMELTING, RecipeType.SMOKING, RecipeType.CAMPFIRE_COOKING)) {
			helper.assertTrue(helper.getLevel().recipeAccess().getRecipeFor(type, dough, helper.getLevel())
					.filter(recipe -> recipe.value().assemble(dough).is(Items.BREAD)).isPresent(), "Dough should bake into bread by " + type);
		}
		helper.succeed();
	}

	@GameTest
	public void eatingAppliesEffectsAndReturnsContainers(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		player.getFoodData().setFoodLevel(2);
		float health = player.getMaxHealth();

		ItemStack bowl = eat(helper, player, ModItems.CRIMSON_CURRY);
		helper.assertTrue(bowl.is(Items.BOWL), "Eating the curry should return a bowl, got " + bowl);
		helper.assertValueEqual(player.getFoodData().getFoodLevel(), 16, "food level after the curry");
		helper.assertTrue(player.hasEffect(ModEffects.HEARTY), "The curry should give Hearty");
		helper.assertValueEqual(player.getMaxHealth(), health + 4, "max health while Hearty");
		helper.assertTrue(player.hasEffect(MobEffects.FIRE_RESISTANCE), "The curry should give Fire Resistance");
		player.removeEffect(ModEffects.HEARTY);
		helper.assertValueEqual(player.getMaxHealth(), health, "max health after Hearty");

		ItemStack bottle = eat(helper, player, ModItems.PUMPKIN_SPICE_HOT_CHOCOLATE);
		helper.assertTrue(bottle.is(Items.GLASS_BOTTLE), "Drinking the hot chocolate should return a bottle, got " + bottle);
		helper.assertTrue(player.hasEffect(MobEffects.HASTE), "The hot chocolate should give Haste");
		ItemStack glass = eat(helper, player, ModItems.CHORUS_SORBET);
		helper.assertTrue(glass.is(Items.GLASS_BOTTLE), "The sorbet should return its glass, got " + glass);
		helper.succeed();
	}

	private static ItemStack eat(GameTestHelper helper, Player player, Item food) {
		return new ItemStack(food).finishUsingItem(helper.getLevel(), player);
	}

	private static void assertCrafts(GameTestHelper helper, Item expected, Item... ingredients) {
		List<ItemStack> grid = new ArrayList<>();
		for (int i = 0; i < 9; i++) {
			grid.add(i < ingredients.length ? new ItemStack(ingredients[i]) : ItemStack.EMPTY);
		}
		CraftingInput input = CraftingInput.of(3, 3, grid);
		ItemStack result = helper.getLevel().recipeAccess()
				.getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel())
				.map(recipe -> recipe.value().assemble(input))
				.orElse(ItemStack.EMPTY);
		helper.assertTrue(result.is(expected), "Expected " + expected + " but crafted " + result);
	}
}
