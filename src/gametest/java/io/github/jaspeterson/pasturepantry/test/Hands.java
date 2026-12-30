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
		BlockPos absolute = helper.absolutePos(pos);
		helper.useBlock(pos, player, new BlockHitResult(Vec3.atLowerCornerOf(absolute).add(0.5, 1, 0.5), Direction.UP, absolute, false));
	}

	static void click(GameTestHelper helper, Player player, BlockPos pos, int times) {
		for (int i = 0; i < times; i++) {
			click(helper, player, pos);
		}
	}
}
