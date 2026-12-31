package io.github.jaspeterson.pasturepantry.test;

import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.animals.Quail;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

public class QuailTest {
	/** One takes off because of the player, and the one that is farther away because of the first. */
	@GameTest(maxTicks = 100, padding = 16)
	public void burstsIntoTheAir(GameTestHelper helper) {
		Quail near = helper.spawn(ModEntities.QUAIL, new BlockPos(3, 2, 3));
		Quail far = helper.spawn(ModEntities.QUAIL, new BlockPos(6, 2, 6));
		Visitor player = Visitor.arrive(helper, new Vec3(1.5, 2, 1.5));
		double ground = helper.absoluteVec(new Vec3(0, 2, 0)).y;
		boolean[] flew = new boolean[2];
		helper.onEachTick(() -> {
			flew[0] |= near.getY() > ground + 1;
			flew[1] |= far.getY() > ground + 1;
		});
		helper.succeedWhen(() -> {
			helper.assertTrue(flew[0] && flew[1], "Both quail should take off");
			player.leave();
		});
	}

	@GameTest(maxTicks = 100, padding = 16)
	public void staysCalmAroundCarefulPeople(GameTestHelper helper) {
		Quail wild = helper.spawn(ModEntities.QUAIL, new BlockPos(3, 2, 3));
		Visitor player = Visitor.arrive(helper, new Vec3(1.5, 2, 1.5));
		player.setShiftKeyDown(true);
		double ground = helper.absoluteVec(new Vec3(0, 2, 0)).y;
		helper.onEachTick(() -> helper.assertTrue(wild.getY() < ground + 0.6, "It shouldn't take off"));
		helper.runAfterDelay(40, () -> {
			// Once it has been fed, sneaking isn't needed anymore.
			player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.WHEAT_SEEDS));
			wild.mobInteract(player, InteractionHand.MAIN_HAND);
			helper.assertTrue(wild.isCalm(), "Feeding a quail should calm it");
			player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
			player.setShiftKeyDown(false);
			player.snapTo(wild.position().add(1, 0, 0));
		});
		helper.runAfterDelay(80, () -> {
			player.leave();
			helper.succeed();
		});
	}

	@GameTest
	public void hatchedOnAFarm(GameTestHelper helper) {
		Quail one = helper.spawn(ModEntities.QUAIL, new BlockPos(1, 2, 1));
		Quail other = helper.spawn(ModEntities.QUAIL, new BlockPos(2, 2, 1));
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		helper.assertFalse(one.isCalm(), "Quail should start out wild");
		one.setInLove(player);
		other.setInLove(player);
		one.spawnChildFromBreeding(helper.getLevel(), other);
		helper.assertTrue(helper.getEntities(ModEntities.QUAIL).stream().filter(Quail::isBaby).findFirst().orElseThrow().isCalm(), "Its chick should be calm");
		helper.succeed();
	}

	@GameTest
	public void laysEggs(GameTestHelper helper) {
		BlockPos pos = helper.absolutePos(new BlockPos(1, 2, 1));
		helper.getLevel().getServer().getCommands().performPrefixedCommand(helper.getLevel().getServer().createCommandSourceStack().withLevel(helper.getLevel()),
				"summon pasture_pantry:quail %d %d %d {EggLayTime:5}".formatted(pos.getX(), pos.getY(), pos.getZ()));
		helper.succeedWhen(() -> helper.assertTrue(helper.getEntities(EntityTypes.ITEM).stream().anyMatch(item -> item.getItem().is(ModItems.QUAIL_EGG)), "It should lay an egg"));
	}

	/** Too small for a carcass, so a cleaver works like anything else. */
	@GameTest
	public void givesMeat(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.CLEAVER, 1);
		helper.spawn(ModEntities.QUAIL, new BlockPos(1, 2, 1)).hurtServer(helper.getLevel(), helper.getLevel().damageSources().playerAttack(player), 100);
		helper.assertTrue(helper.getEntities(EntityTypes.ITEM).stream().anyMatch(item -> item.getItem().is(ModItems.RAW_QUAIL)), "It should give meat");
		helper.succeed();
	}
}
