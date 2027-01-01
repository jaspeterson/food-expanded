package io.github.jaspeterson.pasturepantry.test;

import io.github.jaspeterson.pasturepantry.kitchen.MillstoneTether;
import io.github.jaspeterson.pasturepantry.kitchen.MachineBlock;
import io.github.jaspeterson.pasturepantry.kitchen.ButterChurnBlock;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.kitchen.MachineBlockEntity;

import net.minecraft.world.InteractionHand;
import net.minecraft.tags.BlockTags;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.HopperBlockEntity;

public class MachineTest {
	private static final BlockPos MACHINE = new BlockPos(1, 2, 1);
	private static final BlockPos MIDDLE = new BlockPos(4, 2, 4);

	@GameTest
	public void millstoneGrindsByHand(GameTestHelper helper) {
		MachineBlockEntity millstone = place(helper, MACHINE, ModBlocks.MILLSTONE);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.WHEAT, 3);
		Hands.click(helper, player, MACHINE);
		helper.assertTrue(player.getMainHandItem().isEmpty(), "All the wheat should go in");
		Hands.click(helper, player, MACHINE, 11);
		helper.assertValueEqual(millstone.output().getCount(), 2, "flour before the last turn");
		Hands.click(helper, player, MACHINE);
		helper.assertTrue(millstone.input().isEmpty(), "All the wheat should be ground");
		// With nothing left to grind, the next click takes the flour.
		Hands.click(helper, player, MACHINE);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.FLOUR), 3, "flour");
		helper.assertTrue(millstone.isEmpty(), "The millstone should be empty");
		helper.succeed();
	}

	@GameTest
	public void sneakingTakesThingsOut(GameTestHelper helper) {
		MachineBlockEntity millstone = place(helper, MACHINE, ModBlocks.MILLSTONE);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.SUGAR_CANE, 2);
		Hands.click(helper, player, MACHINE);
		Hands.click(helper, player, MACHINE, 4);
		player.setShiftKeyDown(true);
		Hands.click(helper, player, MACHINE);
		helper.assertValueEqual(player.getInventory().countItem(Items.SUGAR), 2, "sugar");
		Hands.click(helper, player, MACHINE);
		helper.assertValueEqual(player.getInventory().countItem(Items.SUGAR_CANE), 1, "sugar cane taken back");
		helper.assertTrue(millstone.isEmpty(), "The millstone should be empty");
		helper.succeed();
	}

	@GameTest
	public void churnMakesButter(GameTestHelper helper) {
		MachineBlockEntity churn = place(helper, MACHINE, ModBlocks.BUTTER_CHURN);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.MILK_BUCKET, 1);
		Hands.click(helper, player, MACHINE);
		Hands.click(helper, player, MACHINE, 16);
		helper.assertItemEntityCountIs(Items.BUCKET, MACHINE, 2, 1);
		helper.assertTrue(churn.output().is(ModItems.BUTTER), "The churn should hold butter");
		Hands.click(helper, player, MACHINE);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.BUTTER), 2, "butter");
		helper.succeed();
	}

	@GameTest(maxTicks = 200)
	public void churnHoldsFourBuckets(GameTestHelper helper) {
		MachineBlockEntity churn = place(helper, MACHINE, ModBlocks.BUTTER_CHURN);
		helper.assertBlockProperty(MACHINE, ButterChurnBlock.MILK, false);
		helper.setBlock(MACHINE.above(), Blocks.HOPPER);
		HopperBlockEntity hopper = helper.getBlockEntity(MACHINE.above(), HopperBlockEntity.class);
		for (int slot = 0; slot < 5; slot++) {
			hopper.setItem(slot, new ItemStack(Items.MILK_BUCKET));
		}
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		helper.runAfterDelay(60, () -> {
			helper.assertValueEqual(churn.inputCount(), 4, "buckets in the churn");
			helper.assertValueEqual(hopper.countItem(Items.MILK_BUCKET), 1, "buckets that don't fit");
			hopper.clearContent();
			helper.assertBlockProperty(MACHINE, ButterChurnBlock.MILK, true);
			Hands.click(helper, player, MACHINE, 16);
			helper.assertBlockProperty(MACHINE, MachineBlock.FULL, true);
			// Two pieces of butter take up the room of one bucket.
			Hands.hold(player, Items.MILK_BUCKET, 1);
			Hands.click(helper, player, MACHINE);
			helper.assertFalse(player.getMainHandItem().isEmpty(), "A fifth bucket shouldn't fit");
			Hands.empty(player);
			Hands.click(helper, player, MACHINE, 48);
			helper.assertBlockProperty(MACHINE, ButterChurnBlock.MILK, false);
			Hands.click(helper, player, MACHINE);
			helper.assertValueEqual(player.getInventory().countItem(ModItems.BUTTER), 8, "butter");
			helper.assertTrue(churn.isEmpty(), "The churn should be empty");
			helper.assertBlockProperty(MACHINE, MachineBlock.FULL, false);
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 100)
	public void hoppersFillAndEmptyIt(GameTestHelper helper) {
		MachineBlockEntity millstone = place(helper, MACHINE, ModBlocks.MILLSTONE);
		helper.setBlock(MACHINE.above(), Blocks.HOPPER);
		helper.setBlock(MACHINE.below(), Blocks.HOPPER);
		var above = helper.getBlockEntity(MACHINE.above(), HopperBlockEntity.class);
		var below = helper.getBlockEntity(MACHINE.below(), HopperBlockEntity.class);
		above.setItem(0, new ItemStack(Items.DIRT));
		above.setItem(1, new ItemStack(Items.WHEAT));
		helper.onEachTick(millstone::work);
		helper.succeedWhen(() -> {
			helper.assertValueEqual(below.countItem(ModItems.FLOUR), 1, "flour in the hopper below");
			helper.assertValueEqual(below.countItem(Items.WHEAT), 0, "wheat in the hopper below");
			helper.assertValueEqual(above.countItem(Items.DIRT), 1, "dirt left in the hopper above");
		});
	}

	@GameTest
	public void breakingItDropsEverything(GameTestHelper helper) {
		MachineBlockEntity millstone = place(helper, MACHINE, ModBlocks.MILLSTONE);
		millstone.add(new ItemStack(Items.WHEAT), 5);
		for (int i = 0; i < 4; i++) {
			millstone.work();
		}
		helper.destroyBlock(MACHINE);
		helper.assertItemEntityCountIs(Items.WHEAT, MACHINE, 2, 4);
		helper.assertItemEntityCountIs(ModItems.FLOUR, MACHINE, 2, 1);
		helper.succeed();
	}

	@GameTest(maxTicks = 400)
	public void cowTurnsTheMillstone(GameTestHelper helper) {
		for (int x = 0; x < 8; x++) {
			for (int z = 0; z < 8; z++) {
				helper.setBlock(new BlockPos(x, 1, z), Blocks.STONE);
			}
		}
		MachineBlockEntity millstone = place(helper, MIDDLE, ModBlocks.MILLSTONE);
		millstone.add(new ItemStack(Items.WHEAT), 5);
		Animal cow = helper.spawn(EntityTypes.COW, new BlockPos(6, 2, 4));
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		player.setPos(cow.position());
		cow.setLeashedTo(player, true);
		Hands.empty(player);
		Hands.click(helper, player, MIDDLE);
		helper.assertTrue(cow.getLeashHolder() instanceof MillstoneTether, "The cow should be tied to the millstone");
		// The game brings leads back on a plain knot.
		cow.setLeashedTo(LeashFenceKnotEntity.createKnot(helper.getLevel(), helper.absolutePos(MIDDLE)), true);

		helper.succeedWhen(() -> {
			// More than a full turn, so it has to walk all the way around.
			helper.assertValueEqual(millstone.output().getCount(), 5, "flour ground by the cow");
			player.setShiftKeyDown(true);
			Hands.click(helper, player, MIDDLE);
			helper.assertTrue(cow.getLeashHolder() instanceof MillstoneTether, "Taking the flour should leave the cow tied");
			Hands.click(helper, player, MIDDLE);
			helper.assertTrue(cow.getLeashHolder() == player, "Sneaking at an empty millstone should hand back the lead");

			player.setShiftKeyDown(false);
			Hands.click(helper, player, MIDDLE);
			helper.assertTrue(cow.getLeashHolder() instanceof MillstoneTether, "The cow should be tied again");
			UseEntityCallback.EVENT.invoker().interact(player, helper.getLevel(), InteractionHand.MAIN_HAND, cow, null);
			helper.assertTrue(cow.getLeashHolder() == player, "A click on the cow should hand back its lead");
			helper.assertEntityNotPresent(ModEntities.MILLSTONE_TETHER);
			helper.assertFalse(helper.getBlockState(MIDDLE).is(BlockTags.FENCES), "Fences shouldn't connect to a millstone");
		});
	}

	private static MachineBlockEntity place(GameTestHelper helper, BlockPos pos, Block block) {
		helper.setBlock(pos, block);
		return helper.getBlockEntity(pos, MachineBlockEntity.class);
	}
}
