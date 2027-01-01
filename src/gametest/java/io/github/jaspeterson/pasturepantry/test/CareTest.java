package io.github.jaspeterson.pasturepantry.test;

import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.animals.Deer;
import io.github.jaspeterson.pasturepantry.animals.Duck;
import io.github.jaspeterson.pasturepantry.care.NestBoxBlockEntity;
import io.github.jaspeterson.pasturepantry.care.TroughBlockEntity;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.HopperBlockEntity;

public class CareTest {
	private static final BlockPos MIDDLE = new BlockPos(4, 0, 4);

	@GameTest(maxTicks = 600, padding = 16)
	public void troughFeedsAPair(GameTestHelper helper) {
		TroughBlockEntity trough = trough(helper, 8);
		Cow hurt = helper.spawn(EntityTypes.COW, new BlockPos(1, 0, 1));
		helper.spawn(EntityTypes.COW, new BlockPos(6, 0, 6));
		hurt.setHealth(hurt.getMaxHealth() - 3);
		helper.succeedWhen(() -> {
			helper.assertValueEqual(count(helper), 3, "cows once a calf is born");
			helper.assertValueEqual(hurt.getHealth(), hurt.getMaxHealth(), "health of the hurt cow");
			helper.assertValueEqual(trough.feed().getCount(), 5, "wheat left after one to heal and two for the calf");
		});
	}

	@GameTest(maxTicks = 200, padding = 16)
	public void troughStopsAtALargeHerd(GameTestHelper helper) {
		TroughBlockEntity trough = trough(helper, 8);
		for (int i = 0; i < TroughBlockEntity.HERD; i++) {
			helper.spawn(EntityTypes.COW, new BlockPos(1 + i % 5, 0, i < 5 ? 1 : 6));
		}
		helper.runAfterDelay(150, () -> {
			helper.assertValueEqual(trough.feed().getCount(), 8, "wheat left with a full herd");
			helper.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void hoppersFillTroughs(GameTestHelper helper) {
		TroughBlockEntity trough = trough(helper, 1);
		helper.setBlock(MIDDLE.above(), Blocks.HOPPER);
		HopperBlockEntity hopper = helper.getBlockEntity(MIDDLE.above(), HopperBlockEntity.class);
		hopper.setItem(0, new ItemStack(Items.DIRT));
		hopper.setItem(1, new ItemStack(Items.CARROT));
		hopper.setItem(2, new ItemStack(Items.WHEAT, 3));
		helper.succeedWhen(() -> {
			helper.assertValueEqual(trough.feed().getCount(), 4, "wheat in the trough");
			helper.assertValueEqual(hopper.countItem(Items.DIRT) + hopper.countItem(Items.CARROT), 2, "other things left in the hopper");
		});
	}

	@GameTest(maxTicks = 400, padding = 16)
	public void birdsLayInTheNest(GameTestHelper helper) {
		helper.setBlock(MIDDLE, ModBlocks.NEST_BOX);
		NestBoxBlockEntity nest = helper.getBlockEntity(MIDDLE, NestBoxBlockEntity.class);
		Chicken chicken = helper.spawn(EntityTypes.CHICKEN, new BlockPos(1, 0, 1));
		Duck duck = helper.spawn(ModEntities.DUCK, new BlockPos(6, 0, 6));
		chicken.eggTime = 500;
		duck.setEggTime(450);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		helper.succeedWhen(() -> {
			helper.assertValueEqual(nest.count(), 2, "eggs in the nest");
			Hands.click(helper, player, MIDDLE);
			helper.assertFalse(Hands.find(player, ModItems.DUCK_EGG).isEmpty(), "The duck egg should be in the player's hands");
			helper.assertValueEqual(nest.count(), 0, "eggs left");
		});
	}

	@GameTest
	public void brushHalvesTheWaitOnceADay(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		ItemStack brush = Hands.hold(player, ModItems.GROOMING_BRUSH, 1);
		Cow calf = helper.spawn(EntityTypes.COW, new BlockPos(1, 0, 1));
		Duck duck = helper.spawn(ModEntities.DUCK, new BlockPos(4, 0, 1));
		Deer deer = helper.spawn(ModEntities.DEER, new BlockPos(1, 0, 4));
		calf.setAge(-20000);
		duck.setEggTime(4000);
		for (Animal animal : List.of(calf, duck, deer, calf)) {
			brush.interactLivingEntity(player, animal, InteractionHand.MAIN_HAND);
		}
		helper.assertValueEqual(calf.getAge(), -10000, "time until the calf is grown, brushed twice on one day");
		helper.assertValueEqual(duck.eggTime(), 2000, "time until the next egg");
		helper.assertValueEqual(brush.getDamageValue(), 2, "wear on the brush, since a deer can't be brushed");
		helper.succeed();
	}

	private static int count(GameTestHelper helper) {
		return helper.getEntities(EntityTypes.COW).size();
	}

	private static TroughBlockEntity trough(GameTestHelper helper, int wheat) {
		helper.setBlock(MIDDLE, ModBlocks.TROUGH);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.WHEAT, wheat);
		Hands.click(helper, player, MIDDLE);
		return helper.getBlockEntity(MIDDLE, TroughBlockEntity.class);
	}
}
