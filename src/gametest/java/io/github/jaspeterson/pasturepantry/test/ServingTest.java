package io.github.jaspeterson.pasturepantry.test;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class ServingTest {
	private static final BlockPos TABLE = new BlockPos(1, 1, 1);
	private static final BlockPos DISH = TABLE.above();

	@GameTest
	public void plateIsEatenFromAndKeepsTheBowl(GameTestHelper helper) {
		ServingBlockEntity plate = place(helper, ModBlocks.PLATE);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		player.getFoodData().setFoodLevel(4);

		hold(player, Items.MUSHROOM_STEW, 1);
		click(helper, player, 0.5, 0.5);
		helper.assertTrue(plate.getPile(0).is(Items.MUSHROOM_STEW), "The stew should be on the plate");
		helper.assertTrue(player.getMainHandItem().isEmpty(), "Serving the stew should use it up");

		click(helper, player, 0.5, 0.5);
		helper.assertTrue(player.getFoodData().getFoodLevel() > 4, "Using the plate should eat the stew");
		helper.assertTrue(plate.getPile(0).is(Items.BOWL), "The bowl should stay, got " + plate.getPile(0));

		click(helper, player, 0.5, 0.5);
		helper.assertTrue(plate.getPile(0).isEmpty(), "An item that can't be eaten should be picked up");
		helper.assertValueEqual(count(player, Items.BOWL), 1, "bowls picked up");
		helper.succeed();
	}

	@GameTest
	public void plateIsNotWastedWhenFull(GameTestHelper helper) {
		ServingBlockEntity plate = place(helper, ModBlocks.PLATE);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		player.getFoodData().setFoodLevel(20);
		plate.setPile(0, new ItemStack(Items.BREAD));

		click(helper, player, 0.5, 0.5);
		helper.assertTrue(plate.getPile(0).is(Items.BREAD), "A full player should not eat the bread");

		player.setShiftKeyDown(true);
		click(helper, player, 0.5, 0.5);
		helper.assertValueEqual(count(player, Items.BREAD), 1, "bread picked up while sneaking");
		helper.succeed();
	}

	@GameTest
	public void platterHoldsPilesToGrabFrom(GameTestHelper helper) {
		ServingBlockEntity platter = place(helper, ModBlocks.SERVING_PLATTER);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);

		hold(player, Items.COOKIE, 10);
		for (int i = 0; i < 8; i++) {
			click(helper, player, 0.2, 0.2);
		}
		helper.assertValueEqual(platter.getPile(0).getCount(), 8, "cookies in the first pile");
		click(helper, player, 0.2, 0.2);
		helper.assertTrue(platter.getPile(1).is(Items.COOKIE), "A full pile should spill into an empty one");

		// Any item is allowed, not only food.
		hold(player, Items.DIAMOND, 1);
		click(helper, player, 0.8, 0.8);
		helper.assertTrue(platter.getPile(3).is(Items.DIAMOND), "The pile nearest the click should be used");

		// Clicking with an empty hand keeps taking servings instead of putting them back.
		player.getInventory().clearContent();
		click(helper, player, 0.2, 0.2);
		click(helper, player, 0.2, 0.2);
		helper.assertValueEqual(count(player, Items.COOKIE), 2, "cookies grabbed");
		helper.assertValueEqual(platter.getPile(0).getCount(), 6, "cookies left");
		helper.assertTrue(player.getMainHandItem().isEmpty(), "Grabbing should leave the hand free");

		player.setShiftKeyDown(true);
		click(helper, player, 0.2, 0.2);
		helper.assertValueEqual(count(player, Items.COOKIE), 8, "cookies after taking the whole pile");
		helper.succeed();
	}

	@GameTest
	public void tablewareCannotHoldTableware(GameTestHelper helper) {
		ServingBlockEntity platter = place(helper, ModBlocks.SERVING_PLATTER);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		hold(player, ModBlocks.PLATE.asItem(), 1);
		click(helper, player, 0.2, 0.2);
		helper.assertTrue(platter.getPile(0).isEmpty(), "A plate should not go on a platter");
		helper.succeed();
	}

	@GameTest
	public void losingTheTableDropsEverything(GameTestHelper helper) {
		ServingBlockEntity platter = place(helper, ModBlocks.SERVING_PLATTER);
		platter.setPile(2, new ItemStack(Items.APPLE, 5));
		helper.setBlock(TABLE, Blocks.AIR);
		helper.succeedWhen(() -> {
			helper.assertBlockPresent(Blocks.AIR, DISH);
			helper.assertItemEntityPresent(Items.APPLE, DISH, 2);
			helper.assertItemEntityPresent(ModBlocks.SERVING_PLATTER.asItem(), DISH, 2);
		});
	}

	private static ServingBlockEntity place(GameTestHelper helper, ServingBlock block) {
		helper.setBlock(TABLE, Blocks.OAK_PLANKS);
		helper.setBlock(DISH, block);
		return helper.getBlockEntity(DISH, ServingBlockEntity.class);
	}

	private static void hold(Player player, Item item, int count) {
		player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(item, count));
	}

	private static void click(GameTestHelper helper, Player player, double x, double z) {
		BlockPos pos = helper.absolutePos(DISH);
		helper.useBlock(DISH, player, new BlockHitResult(Vec3.atLowerCornerOf(pos).add(x, 0.1, z), Direction.UP, pos, false));
	}

	private static int count(Player player, Item item) {
		return player.getInventory().countItem(item);
	}
}
