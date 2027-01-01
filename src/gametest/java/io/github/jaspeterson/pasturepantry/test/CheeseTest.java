package io.github.jaspeterson.pasturepantry.test;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.kitchen.AgingShelfBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.FoodClock;
import io.github.jaspeterson.pasturepantry.kitchen.MachineBlockEntity;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.phys.Vec3;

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

	/** Food gets as much older as the clock moves ahead. */
	@GameTest
	public void sleptNightsCount(GameTestHelper helper) {
		ServerLevel level = helper.getLevel();
		GameRules rules = level.getGameRules();
		int percentage = rules.get(GameRules.PLAYERS_SLEEPING_PERCENTAGE);
		boolean advances = rules.get(GameRules.ADVANCE_TIME);
		rules.set(GameRules.PLAYERS_SLEEPING_PERCENTAGE, 1, level.getServer());
		rules.set(GameRules.ADVANCE_TIME, true, level.getServer());
		var clock = level.getServer().clockManager().getInstance(level.dimensionType().defaultClock().orElseThrow());
		long slept = FoodClock.now(level) - level.getGameTime();
		long time = clock.totalTicks();
		Visitor sleeper = Visitor.arrive(helper, new Vec3(1, 1, 1));
		helper.setBlock(BLOCK, BuiltInRegistries.BLOCK.getValue(Identifier.withDefaultNamespace("red_bed")));
		sleeper.fallAsleep(helper.absolutePos(BLOCK));
		helper.runAfterDelay(5, () -> {
			sleeper.leave();
			rules.set(GameRules.PLAYERS_SLEEPING_PERCENTAGE, percentage, level.getServer());
			rules.set(GameRules.ADVANCE_TIME, advances, level.getServer());
			long counted = FoodClock.now(level) - level.getGameTime() - slept;
			long skipped = clock.totalTicks() - time;
			helper.assertTrue(skipped > 100, "The night should be over, but only " + skipped + " ticks passed");
			helper.assertTrue(Math.abs(skipped - counted) <= 10, "Food should age by " + skipped + " ticks, not " + counted);
			helper.succeed();
		});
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

		// What isn't done yet stays, unless the player sneaks.
		Hands.empty(player);
		Hands.click(helper, player, BLOCK);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.FRESH_CHEESE_WHEEL), 0, "wheels taken with a plain click");
		player.setShiftKeyDown(true);
		Hands.click(helper, player, BLOCK);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.FRESH_CHEESE_WHEEL), 1, "wheels taken while sneaking");
		player.setShiftKeyDown(false);
		Hands.hold(player, ModItems.FRESH_CHEESE_WHEEL, 1);
		Hands.click(helper, player, BLOCK);

		long now = FoodClock.now(helper.getLevel());
		shelf.age(helper.getLevel(), now + DAY - 1);
		helper.assertTrue(shelf.getPile(0).is(ModItems.FRESH_CHEESE_WHEEL), "Cheese shouldn't age in less than a day");
		shelf.age(helper.getLevel(), now + DAY);
		Hands.empty(player);
		Hands.click(helper, player, BLOCK, 4);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.AGED_CHEESE_WHEEL), 4, "aged wheels");
		helper.succeed();
	}
}
