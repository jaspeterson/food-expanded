package io.github.jaspeterson.pasturepantry.test;

import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.animals.Duck;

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

public class DuckTest {
	private static final int POOL = 4;
	/** The top of the water in a pool, which is a little lower than the top of its block. */
	private static final double SURFACE = 3 + 8 / 9.0;

	@GameTest(maxTicks = 100)
	public void floatsAtTheSurface(GameTestHelper helper) {
		digPool(helper);
		Duck duck = helper.spawn(ModEntities.DUCK, new BlockPos(2, 2, 2));
		helper.runAfterDelay(60, () -> {
			// Nothing should bob up and down like an animal that is only trying not to drown.
			double[] lowest = {Double.MAX_VALUE};
			double[] highest = {-Double.MAX_VALUE};
			for (int tick = 0; tick < 20; tick++) {
				helper.runAfterDelay(tick, () -> {
					double y = helper.relativeVec(duck.position()).y;
					lowest[0] = Math.min(lowest[0], y);
					highest[0] = Math.max(highest[0], y);
				});
			}
			helper.runAfterDelay(20, () -> {
				helper.assertTrue(lowest[0] > SURFACE - 0.45 && highest[0] < SURFACE - 0.1, "The duck should sit on the water, but it is between " + lowest[0] + " and " + highest[0]);
				helper.assertTrue(highest[0] - lowest[0] < 0.05, "The duck should float calmly, but it moves by " + (highest[0] - lowest[0]));
				helper.succeed();
			});
		});
	}

	@GameTest(maxTicks = 200)
	public void climbsOutOfTheWater(GameTestHelper helper) {
		digPool(helper);
		Duck duck = helper.spawn(ModEntities.DUCK, new BlockPos(1, 3, 1));
		Vec3 shore = helper.absoluteVec(new Vec3(6.5, 4, 2.5));
		helper.onEachTick(() -> {
			if (duck.getNavigation().isDone()) {
				duck.getNavigation().moveTo(shore.x, shore.y, shore.z, 1);
			}
		});
		helper.succeedWhen(() -> helper.assertTrue(duck.onGround() && !duck.isInWater(), "The duck should reach the shore"));
	}

	@GameTest
	public void laysEggs(GameTestHelper helper) {
		BlockPos pos = helper.absolutePos(new BlockPos(1, 2, 1));
		helper.getLevel().getServer().getCommands().performPrefixedCommand(helper.getLevel().getServer().createCommandSourceStack().withLevel(helper.getLevel()),
				"summon pasture_pantry:duck %d %d %d {EggLayTime:5}".formatted(pos.getX(), pos.getY(), pos.getZ()));
		helper.succeedWhen(() -> helper.assertValueEqual(dropped(helper, ModItems.DUCK_EGG), 1, "duck eggs"));
	}

	@GameTest
	public void breeds(GameTestHelper helper) {
		Duck[] ducks = {helper.spawn(ModEntities.DUCK, new BlockPos(1, 2, 1)), helper.spawn(ModEntities.DUCK, new BlockPos(2, 2, 1))};
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		for (Item notFood : new Item[] {Items.WHEAT, ModItems.TOMATO}) {
			helper.assertFalse(ducks[0].isFood(new ItemStack(notFood)), "Ducks shouldn't eat " + notFood);
		}
		Item[] food = {ModItems.CORN, Items.WHEAT_SEEDS};
		for (int i = 0; i < 2; i++) {
			helper.assertTrue(ducks[i].isFood(new ItemStack(food[i])), "Ducks should eat " + food[i]);
			ducks[i].setInLove(player);
		}
		helper.assertTrue(ducks[0].canMate(ducks[1]), "Two fed ducks should breed");
		ducks[0].spawnChildFromBreeding(helper.getLevel(), ducks[1]);
		Duck duckling = helper.getEntities(ModEntities.DUCK).stream().filter(Duck::isBaby).findFirst().orElseThrow();
		helper.assertTrue(duckling.getBbHeight() < ducks[0].getBbHeight(), "A duckling should be smaller");
		helper.succeed();
	}

	@GameTest
	public void givesMeat(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.IRON_SWORD, 1);
		helper.spawn(ModEntities.DUCK, new BlockPos(1, 2, 1)).hurtServer(helper.getLevel(), helper.getLevel().damageSources().playerAttack(player), 100);
		helper.assertValueEqual(dropped(helper, ModItems.RAW_DUCK), 1, "raw duck from a sword");
		helper.killAllEntitiesOfClass(ItemEntity.class);

		BlockPos block = new BlockPos(2, 2, 2);
		helper.setBlock(block, ModBlocks.BUTCHERS_BLOCK);
		Hands.hold(player, ModItems.DUCK_CARCASS, 1);
		Hands.click(helper, player, block);
		Hands.hold(player, ModItems.CLEAVER, 1);
		Hands.click(helper, player, block, 2);
		Map.of(ModItems.RAW_DUCK, 2, Items.FEATHER, 3, ModItems.ANIMAL_FAT, 2, Items.BONE, 1)
				.forEach((cut, count) -> helper.assertValueEqual(dropped(helper, cut), count, cut + " from a duck carcass"));
		helper.succeed();
	}

	/** Water two blocks deep with stone all around it. */
	private static void digPool(GameTestHelper helper) {
		for (int x = 0; x < 8; x++) {
			for (int z = 0; z < 8; z++) {
				for (int y = 1; y <= 3; y++) {
					boolean water = y > 1 && x > 0 && x <= POOL && z > 0 && z <= POOL;
					helper.setBlock(new BlockPos(x, y, z), water ? Blocks.WATER : Blocks.STONE);
				}
			}
		}
	}

	private static int dropped(GameTestHelper helper, Item item) {
		return helper.getEntities(EntityTypes.ITEM).stream().map(ItemEntity::getItem).filter(stack -> stack.is(item))
				.mapToInt(ItemStack::getCount).sum();
	}
}
