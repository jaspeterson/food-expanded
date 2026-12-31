package io.github.jaspeterson.pasturepantry.test;

import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.animals.Deer;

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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public class DeerTest {
	/** The usual size of a test, and how far the field goes on around it. */
	private static final int SIZE = 8;
	private static final int FIELD = 16;

	@GameTest(maxTicks = 200, padding = 24)
	public void runsFromPeople(GameTestHelper helper) {
		openField(helper);
		Deer deer = helper.spawn(ModEntities.DEER, new BlockPos(4, 0, 4));
		Visitor visitor = Visitor.arrive(helper, new Vec3(1.5, 0, 1.5));
		helper.succeedWhen(() -> {
			helper.assertTrue(deer.distanceTo(visitor) > 10, "The deer should run away, but it is " + deer.distanceTo(visitor) + " blocks away");
			visitor.leave();
		});
	}

	@GameTest(padding = 24)
	public void letsSneakersComeClose(GameTestHelper helper) {
		Deer deer = helper.spawn(ModEntities.DEER, new BlockPos(4, 2, 4));
		Visitor visitor = Visitor.arrive(helper, new Vec3(1.5, 2, 1.5));
		helper.assertTrue(deer.isScaredOf(visitor), "A deer should be scared of somebody who just walks up");
		visitor.setShiftKeyDown(true);
		helper.assertFalse(deer.isScaredOf(visitor), "A deer shouldn't notice somebody who sneaks");
		visitor.leave();
		helper.succeed();
	}

	@GameTest
	public void remembersItsAntlers(GameTestHelper helper) {
		BlockPos pos = helper.absolutePos(new BlockPos(1, 2, 1));
		for (int buck = 0; buck < 2; buck++) {
			helper.getLevel().getServer().getCommands().performPrefixedCommand(helper.getLevel().getServer().createCommandSourceStack().withLevel(helper.getLevel()),
					"summon pasture_pantry:deer %d %d %d {Buck:%db}".formatted(pos.getX(), pos.getY(), pos.getZ(), buck));
			Deer deer = helper.getEntities(ModEntities.DEER).getFirst();
			helper.assertValueEqual(deer.isBuck(), buck == 1, "whether it is a buck");
			deer.discard();
		}
		helper.succeed();
	}

	@GameTest
	public void givesVenison(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.IRON_SWORD, 1);
		helper.spawn(ModEntities.DEER, new BlockPos(1, 2, 1)).hurtServer(helper.getLevel(), helper.getLevel().damageSources().playerAttack(player), 100);
		int meat = dropped(helper, ModItems.RAW_VENISON);
		helper.assertTrue(meat >= 1 && meat <= 3, "A deer should give one to three pieces of venison, not " + meat);
		helper.killAllEntitiesOfClass(ItemEntity.class);

		BlockPos hook = new BlockPos(2, 2, 2);
		helper.setBlock(hook.above(), Blocks.STONE);
		helper.setBlock(hook, ModBlocks.HANGING_HOOK);
		Hands.hold(player, ModItems.DEER_CARCASS, 1);
		Hands.click(helper, player, hook);
		Hands.hold(player, ModItems.KITCHEN_KNIFE, 1);
		Hands.click(helper, player, hook, 4);
		helper.assertValueEqual(dropped(helper, ModItems.RAW_HIDE), 2, "hides");

		BlockPos block = new BlockPos(4, 2, 2);
		helper.setBlock(block, ModBlocks.BUTCHERS_BLOCK);
		Hands.hold(player, ModItems.SIDE_OF_VENISON, 1);
		Hands.click(helper, player, block);
		Hands.hold(player, ModItems.CLEAVER, 1);
		Hands.click(helper, player, block, 5);
		Map.of(ModItems.RAW_VENISON, 4, ModItems.ANIMAL_FAT, 1, Items.BONE, 2)
				.forEach((cut, count) -> helper.assertValueEqual(dropped(helper, cut), count, cut + " from a side of venison"));
		helper.succeed();
	}

	/** A test usually takes place in a small, closed box. This opens its walls and puts ground around it, to leave room to run. */
	private static void openField(GameTestHelper helper) {
		for (int x = -FIELD; x < SIZE + FIELD; x++) {
			for (int z = -FIELD; z < SIZE + FIELD; z++) {
				helper.setBlock(new BlockPos(x, -1, z), Blocks.STONE);
				if (x == -1 || x == SIZE || z == -1 || z == SIZE) {
					for (int y = 0; y < SIZE; y++) {
						helper.setBlock(new BlockPos(x, y, z), Blocks.AIR);
					}
				}
			}
		}
	}

	private static int dropped(GameTestHelper helper, Item item) {
		return helper.getEntities(EntityTypes.ITEM).stream().map(ItemEntity::getItem).filter(stack -> stack.is(item))
				.mapToInt(ItemStack::getCount).sum();
	}
}
