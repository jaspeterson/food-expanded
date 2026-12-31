package io.github.jaspeterson.pasturepantry.test;

import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.animals.Crab;
import io.github.jaspeterson.pasturepantry.fishing.CrabTrapBlock;
import io.github.jaspeterson.pasturepantry.fishing.CrabTrapBlockEntity;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

public class CrabTest {
	private static final BlockPos TRAP = new BlockPos(2, 2, 2);
	private static final long LONG_TIME = 1_000_000;

	@GameTest
	public void trapFillsUpWhileYouAreAway(GameTestHelper helper) {
		CrabTrapBlockEntity trap = trap(helper, true, "beach");
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		ItemStack bait = Hands.hold(player, Items.ROTTEN_FLESH, 6);
		Hands.click(helper, player, TRAP, 6);
		helper.assertValueEqual(bait.getCount(), 2, "bait left, since only four fit");
		showsContents(helper, CrabTrapBlock.Contents.BAIT);

		long now = helper.getLevel().getGameTime();
		trap.catchUp(helper.getLevel(), now + 3000);
		helper.assertValueEqual(trap.catches(), 0, "catches after two and a half minutes");
		trap.catchUp(helper.getLevel(), now + 7200);
		helper.assertTrue(trap.catches() >= 1, "Something should be caught after six minutes");
		trap.catchUp(helper.getLevel(), now + LONG_TIME);
		helper.assertValueEqual(trap.catches(), 4, "catches in the end");
		helper.assertTrue(trap.bait().isEmpty(), "Every catch should use up bait");
		showsContents(helper, CrabTrapBlock.Contents.CATCH);

		Hands.empty(player);
		Hands.click(helper, player, TRAP);
		int seafood = 0;
		for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
			ItemStack stack = player.getInventory().getItem(slot);
			seafood += stack.is(ModItems.RAW_CRAB) || stack.is(ModItems.RAW_SHRIMP) ? stack.getCount() : 0;
		}
		helper.assertTrue(seafood >= 4, "Four catches should give at least four crabs and shrimp, not " + seafood);
		showsContents(helper, CrabTrapBlock.Contents.EMPTY);
		helper.succeed();
	}

	@GameTest
	public void trapNeedsTheRightWater(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		for (CrabTrapBlockEntity trap : List.of(trap(helper, false, "beach"), trap(helper, true, "desert"))) {
			Hands.hold(player, Items.ROTTEN_FLESH, 1);
			Hands.click(helper, player, TRAP);
			helper.assertTrue(trap.bait().isEmpty(), "It shouldn't take bait where nothing lives");
		}
		helper.succeed();
	}

	@GameTest(maxTicks = 400, padding = 16)
	public void snapsAtPeople(GameTestHelper helper) {
		Crab crab = helper.spawn(ModEntities.CRAB, new BlockPos(4, 2, 4));
		Visitor visitor = Visitor.arrive(helper, new Vec3(1.5, 2, 4.5));
		helper.onEachTick(() -> visitor.snapTo(crab.position().add(-3.5, 0, 0)));
		helper.succeedWhen(() -> {
			helper.assertTrue(crab.isPosing(), "It should snap its claws");
			visitor.leave();
		});
	}

	@GameTest
	public void livesUnderWaterToo(GameTestHelper helper) {
		Crab crab = helper.spawn(ModEntities.CRAB, new BlockPos(1, 2, 1));
		helper.assertTrue(crab.canBreatheUnderwater(), "A crab shouldn't drown");
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		crab.hurtServer(helper.getLevel(), helper.getLevel().damageSources().playerAttack(player), 100);
		helper.assertTrue(helper.getEntities(EntityTypes.ITEM).stream().anyMatch(item -> item.getItem().is(ModItems.RAW_CRAB)), "It should give crab meat");
		helper.succeed();
	}

	private static void showsContents(GameTestHelper helper, CrabTrapBlock.Contents contents) {
		helper.assertValueEqual(helper.getBlockState(TRAP).getValue(CrabTrapBlock.CONTENTS), contents, "what the trap shows");
	}

	private static CrabTrapBlockEntity trap(GameTestHelper helper, boolean wet, String biome) {
		BlockPos pos = helper.absolutePos(TRAP);
		String here = pos.getX() + " " + pos.getY() + " " + pos.getZ();
		helper.getLevel().getServer().getCommands().performPrefixedCommand(helper.getLevel().getServer().createCommandSourceStack().withLevel(helper.getLevel()),
				"fillbiome " + here + " " + here + " minecraft:" + biome);
		helper.setBlock(TRAP, ModBlocks.CRAB_TRAP.defaultBlockState().setValue(CrabTrapBlock.WATERLOGGED, wet));
		return helper.getBlockEntity(TRAP, CrabTrapBlockEntity.class);
	}
}
