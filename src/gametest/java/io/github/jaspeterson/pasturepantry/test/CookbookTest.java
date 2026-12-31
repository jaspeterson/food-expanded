package io.github.jaspeterson.pasturepantry.test;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;

import io.github.jaspeterson.pasturepantry.DishItem;
import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.cookbook.Cookbook;
import io.github.jaspeterson.pasturepantry.cookbook.Page;
import io.github.jaspeterson.pasturepantry.cookbook.Place;

public class CookbookTest {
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
}
