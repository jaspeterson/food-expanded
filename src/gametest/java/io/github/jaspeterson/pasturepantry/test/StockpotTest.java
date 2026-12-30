package io.github.jaspeterson.pasturepantry.test;

import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.kitchen.StockpotBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.StockpotBlockEntity.Stage;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class StockpotTest {
	private static final BlockPos FIRE = new BlockPos(1, 1, 1);
	private static final BlockPos POT = FIRE.above();
	/** Half of the default cooking time, which is when the pot asks for a stir. */
	private static final int HALF = 200;

	private record Dish(Item result, int servings, Item container, Item... ingredients) {
	}

	@GameTest
	public void everyDishCooks(GameTestHelper helper) {
		List<Dish> dishes = List.of(
				new Dish(ModItems.REEF_PAELLA, 2, Items.BOWL,
						ModItems.RICE, Items.TROPICAL_FISH, Items.SEA_PICKLE, ModItems.TOMATO, ModItems.ONION),
				new Dish(ModItems.RABBIT_RAGU, 2, Items.BOWL,
						Items.RABBIT, ModItems.RAW_PASTA, ModItems.TOMATO, ModItems.TOMATO, ModItems.GARLIC, Items.BROWN_MUSHROOM),
				new Dish(ModItems.CRIMSON_CURRY, 2, Items.BOWL,
						Items.CHICKEN, Items.CRIMSON_FUNGUS, Items.NETHER_WART, ModItems.RICE, ModItems.ONION),
				new Dish(ModItems.BAMBOO_PORK_STIR_FRY, 2, Items.BOWL,
						Items.PORKCHOP, Items.BAMBOO, Items.CARROT, Items.DRIED_KELP, ModItems.GARLIC),
				new Dish(ModItems.BORSCHT, 2, Items.BOWL, Items.BEETROOT, ModItems.CABBAGE, Items.POTATO, Items.MUTTON),
				new Dish(ModItems.POTATO_PANCAKES, 4, Items.AIR, Items.POTATO, Items.POTATO, Items.EGG, ModItems.ONION),
				new Dish(ModItems.APPLE_BERRY_COBBLER, 2, Items.BOWL,
						Items.APPLE, Items.SWEET_BERRIES, ModItems.WHEAT_DOUGH, Items.HONEY_BOTTLE),
				new Dish(ModItems.PUMPKIN_SPICE_HOT_CHOCOLATE, 3, Items.GLASS_BOTTLE,
						Items.MILK_BUCKET, ModItems.PUMPKIN_SLICE, Items.COCOA_BEANS, Items.SUGAR));

		StockpotBlockEntity pot = place(helper, Blocks.CAMPFIRE);
		for (Dish dish : dishes) {
			Player player = helper.makeMockPlayer(GameType.SURVIVAL);
			for (Item ingredient : dish.ingredients()) {
				add(helper, player, ingredient);
			}
			cook(helper, pot, HALF);
			assertStage(helper, pot, Stage.NEEDS_STIR);
			Hands.click(helper, player, POT);
			cook(helper, pot, HALF);
			assertStage(helper, pot, Stage.READY);

			// Stirred right away, so there is one extra.
			int servings = dish.servings() + 1;
			if (dish.container() != Items.AIR) {
				Hands.hold(player, dish.container(), servings);
			}
			Hands.click(helper, player, POT, servings);
			helper.assertValueEqual(player.getInventory().countItem(dish.result()), servings, "servings of " + dish.result());
			assertStage(helper, pot, Stage.EMPTY);
		}
		helper.assertItemEntityPresent(Items.BUCKET, POT, 3);
		helper.assertItemEntityPresent(Items.GLASS_BOTTLE, POT, 3);
		helper.succeed();
	}

	@GameTest
	public void waitsForHeatAndForAStir(GameTestHelper helper) {
		StockpotBlockEntity pot = place(helper, Blocks.STONE);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		addBorscht(helper, player);
		cook(helper, pot, HALF * 3);
		assertStage(helper, pot, Stage.NO_HEAT);

		helper.setBlock(FIRE, Blocks.CAMPFIRE);
		// A long wait never ruins the food. It only loses the extra serving.
		cook(helper, pot, HALF * 5);
		assertStage(helper, pot, Stage.NEEDS_STIR);
		Hands.click(helper, player, POT);
		cook(helper, pot, HALF);
		assertStage(helper, pot, Stage.READY);
		helper.assertValueEqual(pot.meal().getCount(), 2, "servings after a late stir");

		// Something other than a bowl takes nothing.
		Hands.click(helper, player, POT);
		helper.assertValueEqual(pot.meal().getCount(), 2, "servings after using an empty hand");
		helper.succeed();
	}

	@GameTest
	public void onlyTakesIngredientsThatGoTogether(GameTestHelper helper) {
		StockpotBlockEntity pot = place(helper, Blocks.CAMPFIRE);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		add(helper, player, Items.BEETROOT);
		Hands.hold(player, Items.RABBIT, 1);
		Hands.click(helper, player, POT);
		helper.assertValueEqual(player.getMainHandItem().getCount(), 1, "rabbit still in hand");
		helper.assertValueEqual(pot.ingredients().size(), 1, "ingredients in the pot");
		assertStage(helper, pot, Stage.NEEDS_MORE);

		Hands.empty(player);
		player.setShiftKeyDown(true);
		Hands.click(helper, player, POT);
		helper.assertValueEqual(player.getInventory().countItem(Items.BEETROOT), 1, "beetroot taken back");
		assertStage(helper, pot, Stage.EMPTY);
		helper.succeed();
	}

	@GameTest
	public void breakingThePotDropsItsContents(GameTestHelper helper) {
		place(helper, Blocks.CAMPFIRE);
		addBorscht(helper, helper.makeMockPlayer(GameType.SURVIVAL));
		helper.getLevel().destroyBlock(helper.absolutePos(POT), true);
		for (Item item : List.of(ModBlocks.STOCKPOT.asItem(), Items.BEETROOT, ModItems.CABBAGE, Items.POTATO, Items.MUTTON)) {
			helper.assertItemEntityPresent(item, POT, 2);
		}
		helper.succeed();
	}

	private static StockpotBlockEntity place(GameTestHelper helper, Block below) {
		helper.setBlock(FIRE, below);
		helper.setBlock(POT, ModBlocks.STOCKPOT);
		return helper.getBlockEntity(POT, StockpotBlockEntity.class);
	}

	private static void addBorscht(GameTestHelper helper, Player player) {
		for (Item ingredient : List.of(Items.BEETROOT, ModItems.CABBAGE, Items.POTATO, Items.MUTTON)) {
			add(helper, player, ingredient);
		}
	}

	private static void add(GameTestHelper helper, Player player, Item ingredient) {
		Hands.hold(player, ingredient, 1);
		Hands.click(helper, player, POT);
		helper.assertTrue(player.getMainHandItem().isEmpty(), "The pot should take " + ingredient);
	}

	/** Runs the pot without waiting for real time to pass. */
	private static void cook(GameTestHelper helper, StockpotBlockEntity pot, int ticks) {
		for (int i = 0; i < ticks; i++) {
			StockpotBlockEntity.serverTick(helper.getLevel(), pot.getBlockPos(), pot.getBlockState(), pot);
		}
	}

	private static void assertStage(GameTestHelper helper, StockpotBlockEntity pot, Stage expected) {
		helper.assertValueEqual(pot.stage(), expected, "stage of the pot");
	}
}
