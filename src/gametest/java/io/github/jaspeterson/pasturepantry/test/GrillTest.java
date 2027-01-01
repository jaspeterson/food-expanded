package io.github.jaspeterson.pasturepantry.test;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.kitchen.GrillBlockEntity;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;

public class GrillTest {
	private static final BlockPos FIRE = new BlockPos(1, 1, 1);
	private static final BlockPos GRILL = FIRE.above();
	/** Half of a campfire's 600 ticks, split between two sides. */
	private static final int SIDE = 150;

	@GameTest
	public void campfireFoodsGrill(GameTestHelper helper) {
		GrillBlockEntity grill = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Item[] raw = {Items.BEEF, Items.POTATO, ModItems.CORN, ModItems.RAW_GARDEN_SKEWER};
		Item[] cooked = {Items.COOKED_BEEF, Items.BAKED_POTATO, ModItems.ROASTED_CORN, ModItems.GARDEN_SKEWER};
		for (Item food : raw) {
			Hands.hold(player, food, 1);
			Hands.click(helper, player, GRILL);
			helper.assertTrue(player.getMainHandItem().isEmpty(), "The grill should take " + food);
		}
		// One more doesn't fit.
		Hands.hold(player, Items.BEEF, 1);
		Hands.click(helper, player, GRILL);
		helper.assertValueEqual(player.getMainHandItem().getCount(), 1, "beef left with a full grill");
		Hands.empty(player);
		cook(helper, grill, SIDE);
		Hands.clickQuarters(helper, player, GRILL);
		cook(helper, grill, SIDE);
		Hands.clickQuarters(helper, player, GRILL);
		for (Item food : cooked) {
			helper.assertValueEqual(player.getInventory().countItem(food), 1, food + " grilled");
		}
		helper.assertTrue(grill.isEmpty(), "Everything should be taken");
		helper.succeed();
	}

	@GameTest
	public void eachPieceHasItsOwnFlip(GameTestHelper helper) {
		GrillBlockEntity grill = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.BEEF, 1);
		Hands.click(helper, player, GRILL, 0.2, 0.2);
		cook(helper, grill, SIDE / 2);
		Hands.hold(player, Items.PORKCHOP, 1);
		Hands.click(helper, player, GRILL, 0.8, 0.8);
		cook(helper, grill, SIDE / 2);

		// Only a click on the steak flips it. The pork chop isn't ready, and nothing lies in the third corner.
		Hands.click(helper, player, GRILL, 0.8, 0.8);
		Hands.click(helper, player, GRILL, 0.8, 0.2);
		helper.assertTrue(grill.needsFlip(0), "The steak should still wait for its flip");
		Hands.click(helper, player, GRILL, 0.2, 0.2);
		helper.assertFalse(grill.needsFlip(0), "The steak should be flipped");
		cook(helper, grill, SIDE + GrillBlockEntity.BONUS_WINDOW);
		// By now the pork chop has waited too long.
		Hands.click(helper, player, GRILL, 0.8, 0.8);
		cook(helper, grill, SIDE);
		Hands.click(helper, player, GRILL, 0.8, 0.8);
		helper.assertTrue(grill.isDone(0), "Only the pork chop should be taken");
		Hands.click(helper, player, GRILL, 0.2, 0.2);

		int plain = new ItemStack(Items.COOKED_BEEF).get(DataComponents.FOOD).nutrition();
		helper.assertValueEqual(Hands.find(player, Items.COOKED_BEEF).get(DataComponents.FOOD).nutrition(), plain + 2, "hunger from the steak");
		helper.assertTrue(ItemStack.isSameItemSameComponents(Hands.find(player, Items.COOKED_PORKCHOP), new ItemStack(Items.COOKED_PORKCHOP)),
				"The late pork chop should be a plain one");
		helper.succeed();
	}

	@GameTest
	public void rawFoodComesBackAndNoFireMeansNoCooking(GameTestHelper helper) {
		GrillBlockEntity grill = place(helper);
		helper.setBlock(FIRE, Blocks.STONE);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.COD, 1);
		Hands.click(helper, player, GRILL);
		cook(helper, grill, SIDE * 3);
		player.setShiftKeyDown(true);
		Hands.click(helper, player, GRILL);
		helper.assertValueEqual(player.getInventory().countItem(Items.COD), 1, "cod taken back");
		helper.succeed();
	}

	private static GrillBlockEntity place(GameTestHelper helper) {
		helper.setBlock(FIRE, Blocks.CAMPFIRE);
		helper.setBlock(GRILL, ModBlocks.GRILL);
		return helper.getBlockEntity(GRILL, GrillBlockEntity.class);
	}

	/** Runs the grill without waiting for real time to pass. */
	private static void cook(GameTestHelper helper, GrillBlockEntity grill, int ticks) {
		for (int i = 0; i < ticks; i++) {
			GrillBlockEntity.serverTick(helper.getLevel(), grill.getBlockPos(), grill.getBlockState(), grill);
		}
	}
}
