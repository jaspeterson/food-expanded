package io.github.jaspeterson.pasturepantry.test;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.kitchen.KitchenCounterBlockEntity;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;

public class CounterTest {
	private static final BlockPos COUNTER = new BlockPos(1, 1, 1);

	@GameTest
	public void knifeCutsOnePieceAtATime(GameTestHelper helper) {
		KitchenCounterBlockEntity counter = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.PUMPKIN, 3);
		Hands.click(helper, player, COUNTER);
		helper.assertValueEqual(counter.food().getCount(), 3, "pumpkins on the counter");
		helper.assertTrue(player.getMainHandItem().isEmpty(), "The whole stack should be put down");

		ItemStack knife = Hands.hold(player, ModItems.KITCHEN_KNIFE, 1);
		Hands.click(helper, player, COUNTER, 3);
		helper.assertValueEqual(counter.food().getCount(), 3, "pumpkins before the last cut");
		helper.assertValueEqual(knife.getDamageValue(), 0, "knife wear before the last cut");
		Hands.click(helper, player, COUNTER);
		helper.assertValueEqual(counter.food().getCount(), 2, "pumpkins after the last cut");
		helper.assertValueEqual(knife.getDamageValue(), 1, "knife wear");
		helper.assertItemEntityCountIs(ModItems.PUMPKIN_SLICE, COUNTER, 2, 4);
		helper.succeed();
	}

	@GameTest
	public void handsKneadDoughAndTakeFoodBack(GameTestHelper helper) {
		KitchenCounterBlockEntity counter = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.FLOUR, 3);
		Hands.click(helper, player, COUNTER);
		Hands.click(helper, player, COUNTER, 4);
		helper.assertItemEntityCountIs(ModItems.WHEAT_DOUGH, COUNTER, 2, 1);
		helper.assertValueEqual(counter.food().getCount(), 1, "flour left");

		// One flour isn't enough to knead, so a click picks it up.
		Hands.click(helper, player, COUNTER);
		helper.assertTrue(counter.food().isEmpty(), "The leftover flour should be picked up");
		helper.assertValueEqual(player.getInventory().countItem(ModItems.FLOUR), 1, "flour picked up");

		counter.setPile(0, new ItemStack(ModItems.FLOUR, 8));
		Hands.empty(player);
		player.setShiftKeyDown(true);
		Hands.click(helper, player, COUNTER);
		helper.assertTrue(counter.food().isEmpty(), "Sneaking should pick food up instead of kneading it");
		helper.succeed();
	}

	@GameTest
	public void otherThingsGoOnTop(GameTestHelper helper) {
		KitchenCounterBlockEntity counter = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModBlocks.PLATE, 1);
		Hands.click(helper, player, COUNTER);
		helper.assertBlockPresent(ModBlocks.PLATE, COUNTER.above());
		helper.assertTrue(counter.food().isEmpty(), "The plate should be placed, not prepared");
		helper.succeed();
	}

	private static KitchenCounterBlockEntity place(GameTestHelper helper) {
		helper.setBlock(COUNTER, ModBlocks.KITCHEN_COUNTER);
		return helper.getBlockEntity(COUNTER, KitchenCounterBlockEntity.class);
	}
}
