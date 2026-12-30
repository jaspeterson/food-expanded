package io.github.jaspeterson.pasturepantry.test;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.kitchen.AgingShelfBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.MachineBlockEntity;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;

public class CheeseTest {
	private static final BlockPos BLOCK = new BlockPos(1, 1, 1);
	private static final int DAY = 24000;

	@GameTest
	public void pressNeedsFourCurds(GameTestHelper helper) {
		helper.setBlock(BLOCK, ModBlocks.CHEESE_PRESS);
		MachineBlockEntity press = helper.getBlockEntity(BLOCK, MachineBlockEntity.class);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.CHEESE_CURDS, 3);
		Hands.click(helper, player, BLOCK);
		Hands.click(helper, player, BLOCK, 4);
		helper.assertTrue(press.output().isEmpty(), "Three curds shouldn't make a wheel");
		Hands.hold(player, ModItems.CHEESE_CURDS, 1);
		Hands.click(helper, player, BLOCK);
		Hands.click(helper, player, BLOCK, 5);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.FRESH_CHEESE_WHEEL), 1, "cheese wheels");
		helper.succeed();
	}

	@GameTest
	public void cheeseAgesOnAShelf(GameTestHelper helper) {
		helper.setBlock(BLOCK, ModBlocks.AGING_SHELF);
		AgingShelfBlockEntity shelf = helper.getBlockEntity(BLOCK, AgingShelfBlockEntity.class);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.TOMATO, 1);
		Hands.click(helper, player, BLOCK);
		helper.assertValueEqual(shelf.fullness(), 0, "fullness, since tomatoes don't age");
		Hands.hold(player, ModItems.FRESH_CHEESE_WHEEL, 5);
		Hands.click(helper, player, BLOCK, 4);
		helper.assertValueEqual(player.getMainHandItem().getCount(), 1, "wheels that don't fit");

		long now = helper.getLevel().getGameTime();
		shelf.age(helper.getLevel(), now + DAY - 1);
		helper.assertTrue(shelf.getPile(0).is(ModItems.FRESH_CHEESE_WHEEL), "Cheese shouldn't age in less than a day");
		shelf.age(helper.getLevel(), now + DAY);
		Hands.empty(player);
		Hands.click(helper, player, BLOCK, 4);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.AGED_CHEESE_WHEEL), 4, "aged wheels");
		helper.succeed();
	}
}
