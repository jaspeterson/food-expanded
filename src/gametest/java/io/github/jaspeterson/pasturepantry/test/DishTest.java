package io.github.jaspeterson.pasturepantry.test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModItems;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;

import vectorwing.farmersdelight.common.block.entity.CookingPotBlockEntity;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class DishTest {
	private record PotDish(Item result, int count, Item container, List<Item> ingredients) {
	}

	/** Cooks every cooking pot dish in a real, heated pot and checks what comes out. */
	@GameTest(maxTicks = 400)
	public void potDishesCook(GameTestHelper helper) {
		List<PotDish> dishes = List.of(
				new PotDish(ModItems.REEF_PAELLA, 1, Items.BOWL,
						List.of(fd("rice"), Items.TROPICAL_FISH, Items.SEA_PICKLE, fd("tomato"), fd("onion"))),
				new PotDish(ModItems.RABBIT_RAGU, 1, Items.BOWL,
						List.of(Items.RABBIT, fd("raw_pasta"), fd("tomato_sauce"), Items.BROWN_MUSHROOM)),
				new PotDish(ModItems.CRIMSON_CURRY, 1, Items.BOWL,
						List.of(Items.CHICKEN, Items.CRIMSON_FUNGUS, Items.NETHER_WART, fd("rice"), fd("onion"))),
				new PotDish(ModItems.BAMBOO_PORK_STIR_FRY, 1, Items.BOWL,
						List.of(Items.PORKCHOP, Items.BAMBOO, Items.CARROT, Items.DRIED_KELP)),
				new PotDish(ModItems.BORSCHT, 1, Items.BOWL,
						List.of(Items.BEETROOT, fd("cabbage"), Items.POTATO, Items.MUTTON)),
				new PotDish(ModItems.POTATO_PANCAKES, 2, Items.AIR,
						List.of(Items.POTATO, Items.POTATO, Items.EGG, fd("onion"))),
				new PotDish(ModItems.APPLE_BERRY_COBBLER, 1, Items.BOWL,
						List.of(Items.APPLE, Items.SWEET_BERRIES, fd("wheat_dough"), Items.HONEY_BOTTLE)),
				new PotDish(ModItems.PUMPKIN_SPICE_HOT_CHOCOLATE, 1, Items.GLASS_BOTTLE,
						List.of(fd("milk_bottle"), fd("pumpkin_slice"), Items.COCOA_BEANS, Items.SUGAR)));

		Map<PotDish, CookingPotBlockEntity> pots = new LinkedHashMap<>();
		for (int i = 0; i < dishes.size(); i++) {
			PotDish dish = dishes.get(i);
			BlockPos pos = new BlockPos(i % 4 * 2, 1, i / 4 * 2);
			helper.setBlock(pos, Blocks.MAGMA_BLOCK);
			helper.setBlock(pos.above(), BuiltInRegistries.BLOCK.getValue(fdId("cooking_pot")));

			CookingPotBlockEntity pot = helper.getBlockEntity(pos.above(), CookingPotBlockEntity.class);
			for (int slot = 0; slot < dish.ingredients().size(); slot++) {
				pot.getInventory().setStackInSlot(slot, new ItemStack(dish.ingredients().get(slot)));
			}
			if (dish.container() != Items.AIR) {
				pot.getInventory().setStackInSlot(CookingPotBlockEntity.CONTAINER_SLOT, new ItemStack(dish.container()));
			}
			pots.put(dish, pot);
		}

		helper.succeedWhen(() -> pots.forEach((dish, pot) -> {
			ItemStack output = pot.getInventory().getStackInSlot(CookingPotBlockEntity.OUTPUT_SLOT);
			helper.assertTrue(output.is(dish.result()) && output.getCount() == dish.count(),
					"Expected " + dish.count() + " " + dish.result() + " but the pot made " + output);
		}));
	}

	@GameTest
	public void craftedDishesCraft(GameTestHelper helper) {
		assertCrafts(helper, ModItems.CACTUS_BEEF_WRAP, Items.BREAD, Items.COOKED_BEEF, Items.CACTUS, fd("tomato"));
		assertCrafts(helper, ModItems.CHORUS_SORBET, Items.CHORUS_FRUIT, Items.CHORUS_FRUIT, Items.SNOWBALL,
				Items.SNOWBALL, Items.SUGAR, Items.GLASS_BOTTLE);
		helper.succeed();
	}

	@GameTest
	public void eatingAppliesEffectsAndReturnsContainers(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);

		player.getFoodData().setFoodLevel(2);
		ItemStack bowl = new ItemStack(ModItems.CRIMSON_CURRY).finishUsingItem(helper.getLevel(), player);
		helper.assertTrue(bowl.is(Items.BOWL), "Eating the curry should return a bowl, got " + bowl);
		helper.assertValueEqual(player.getFoodData().getFoodLevel(), 16, "food level after the curry");
		helper.assertTrue(player.hasEffect(ModEffects.NOURISHMENT), "The curry should give Nourishment");
		helper.assertTrue(player.hasEffect(MobEffects.FIRE_RESISTANCE), "The curry should give Fire Resistance");

		ItemStack bottle = new ItemStack(ModItems.PUMPKIN_SPICE_HOT_CHOCOLATE).finishUsingItem(helper.getLevel(), player);
		helper.assertTrue(bottle.is(Items.GLASS_BOTTLE), "Drinking the hot chocolate should return a bottle, got " + bottle);
		ItemStack sundaeGlass = new ItemStack(ModItems.CHORUS_SORBET).finishUsingItem(helper.getLevel(), player);
		helper.assertTrue(sundaeGlass.is(Items.GLASS_BOTTLE), "The sorbet should return its glass, got " + sundaeGlass);
		helper.assertTrue(player.hasEffect(MobEffects.HASTE), "The hot chocolate should give Haste");
		helper.succeed();
	}

	private static void assertCrafts(GameTestHelper helper, Item expected, Item... ingredients) {
		List<ItemStack> grid = new ArrayList<>();
		for (int i = 0; i < 9; i++) {
			grid.add(i < ingredients.length ? new ItemStack(ingredients[i]) : ItemStack.EMPTY);
		}
		CraftingInput input = CraftingInput.of(3, 3, grid);
		ItemStack result = helper.getLevel().getServer().getRecipeManager()
				.getRecipeFor(RecipeType.CRAFTING, input, helper.getLevel())
				.map(recipe -> recipe.value().assemble(input))
				.orElse(ItemStack.EMPTY);
		helper.assertTrue(result.is(expected), "Expected " + expected + " but crafted " + result);
	}

	private static Identifier fdId(String name) {
		return Identifier.fromNamespaceAndPath("farmersdelight", name);
	}

	private static Item fd(String name) {
		return BuiltInRegistries.ITEM.getValue(fdId(name));
	}
}
