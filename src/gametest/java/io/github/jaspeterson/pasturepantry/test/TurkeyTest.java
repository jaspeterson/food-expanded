package io.github.jaspeterson.pasturepantry.test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.animals.Turkey;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;

public class TurkeyTest {
	/** Only grown toms show off. There are enough of them that one is all but sure to do it in time. */
	@GameTest(maxTicks = 800)
	public void tomsDisplay(GameTestHelper helper) {
		List<Turkey> toms = new ArrayList<>();
		for (int i = 0; i < 8; i++) {
			toms.add(spawn(helper, i % 4 * 2, i / 4 * 2, true));
		}
		Turkey hen = spawn(helper, 1, 5, false);
		Turkey poult = spawn(helper, 3, 5, true);
		poult.setBaby(true);
		helper.onEachTick(() -> helper.assertFalse(hen.isPosing() || poult.isPosing(), "Only grown toms should display"));
		helper.succeedWhen(() -> helper.assertTrue(toms.stream().anyMatch(Turkey::isPosing), "A tom should display"));
	}

	/** The padding keeps turkeys from other tests too far away to join. */
	@GameTest(maxTicks = 800, padding = 24)
	public void flocksStayTogether(GameTestHelper helper) {
		Turkey one = spawn(helper, 0, 0, false);
		Turkey other = spawn(helper, 7, 7, false);
		helper.succeedWhen(() -> helper.assertTrue(one.distanceTo(other) < 4, "The turkeys should come together"));
	}

	@GameTest
	public void remembersWhetherItIsATom(GameTestHelper helper) {
		BlockPos pos = helper.absolutePos(new BlockPos(1, 2, 1));
		for (int tom = 0; tom < 2; tom++) {
			helper.getLevel().getServer().getCommands().performPrefixedCommand(helper.getLevel().getServer().createCommandSourceStack().withLevel(helper.getLevel()),
					"summon pasture_pantry:turkey %d %d %d {Tom:%db}".formatted(pos.getX(), pos.getY(), pos.getZ(), tom));
			Turkey turkey = helper.getEntities(ModEntities.TURKEY).getFirst();
			helper.assertValueEqual(turkey.isTom(), tom == 1, "whether it is a tom");
			turkey.discard();
		}
		helper.succeed();
	}

	@GameTest
	public void breeds(GameTestHelper helper) {
		Turkey hen = spawn(helper, 1, 1, false);
		Turkey tom = spawn(helper, 2, 1, true);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		helper.assertTrue(hen.isFood(new ItemStack(Items.SWEET_BERRIES)), "Turkeys should eat berries");
		helper.assertFalse(hen.isFood(new ItemStack(Items.WHEAT)), "Turkeys shouldn't eat wheat");
		hen.setInLove(player);
		tom.setInLove(player);
		helper.assertTrue(hen.canMate(tom), "Two fed turkeys should breed");
		hen.spawnChildFromBreeding(helper.getLevel(), tom);
		helper.assertTrue(helper.getEntities(ModEntities.TURKEY).stream().anyMatch(Turkey::isBaby), "There should be a poult");
		helper.succeed();
	}

	@GameTest
	public void givesMeat(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.IRON_SWORD, 1);
		spawn(helper, 1, 1, true).hurtServer(helper.getLevel(), helper.getLevel().damageSources().playerAttack(player), 100);
		int meat = dropped(helper, ModItems.RAW_TURKEY);
		helper.assertTrue(meat == 1 || meat == 2, "A turkey should give one or two pieces of meat, not " + meat);
		helper.killAllEntitiesOfClass(ItemEntity.class);

		BlockPos block = new BlockPos(2, 2, 2);
		helper.setBlock(block, ModBlocks.BUTCHERS_BLOCK);
		Hands.hold(player, ModItems.TURKEY_CARCASS, 1);
		Hands.click(helper, player, block);
		Hands.hold(player, ModItems.CLEAVER, 1);
		Hands.click(helper, player, block, 3);
		Map.of(ModItems.RAW_TURKEY, 3, Items.FEATHER, 4, ModItems.ANIMAL_FAT, 1, Items.BONE, 1)
				.forEach((cut, count) -> helper.assertValueEqual(dropped(helper, cut), count, cut + " from a turkey carcass"));
		helper.succeed();
	}

	private static Turkey spawn(GameTestHelper helper, int x, int z, boolean tom) {
		Turkey turkey = helper.spawn(ModEntities.TURKEY, new BlockPos(x, 2, z));
		turkey.setTom(tom);
		return turkey;
	}

	private static int dropped(GameTestHelper helper, Item item) {
		return helper.getEntities(EntityTypes.ITEM).stream().map(ItemEntity::getItem).filter(stack -> stack.is(item))
				.mapToInt(ItemStack::getCount).sum();
	}
}
