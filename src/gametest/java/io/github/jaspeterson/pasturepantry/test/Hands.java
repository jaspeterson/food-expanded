package io.github.jaspeterson.pasturepantry.test;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/** Does things the way a player would, by holding items and clicking blocks. */
final class Hands {
	private Hands() {
	}

	static ItemStack hold(Player player, ItemLike item, int count) {
		ItemStack stack = new ItemStack(item, count);
		player.setItemInHand(InteractionHand.MAIN_HAND, stack);
		return stack;
	}

	static void empty(Player player) {
		player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
	}

	/** Clicks the middle of a block's top. */
	static void click(GameTestHelper helper, Player player, BlockPos pos) {
		click(helper, player, pos, 0.5, 0.5);
	}

	/** Clicks somewhere on a block's top, with x and z from 0 to 1. */
	static void click(GameTestHelper helper, Player player, BlockPos pos, double x, double z) {
		BlockPos absolute = helper.absolutePos(pos);
		helper.useBlock(pos, player, new BlockHitResult(Vec3.atLowerCornerOf(absolute).add(x, 1, z), Direction.UP, absolute, false));
	}

	/** Clicks each quarter of a block's top once, where things lie in a two by two layout. */
	static void clickQuarters(GameTestHelper helper, Player player, BlockPos pos) {
		for (int quarter = 0; quarter < 4; quarter++) {
			click(helper, player, pos, quarter % 2 == 0 ? 0.2 : 0.8, quarter < 2 ? 0.2 : 0.8);
		}
	}

	/** The first stack of this item in the inventory, or empty. */
	static ItemStack find(Player player, ItemLike item) {
		for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
			if (player.getInventory().getItem(slot).is(item.asItem())) {
				return player.getInventory().getItem(slot);
			}
		}
		return ItemStack.EMPTY;
	}

	static void click(GameTestHelper helper, Player player, BlockPos pos, int times) {
		for (int i = 0; i < times; i++) {
			click(helper, player, pos);
		}
	}
}
