package io.github.jaspeterson.pasturepantry.test;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.farming.Greenhouse;
import io.github.jaspeterson.pasturepantry.farming.ScarecrowBlock;
import io.github.jaspeterson.pasturepantry.farming.SprinklerBlock;

public class FieldTest {
	private static final BlockPos SOIL = new BlockPos(1, 1, 1);
	private static final BlockPos CROP = SOIL.above();

	@GameTest
	public void aDifferentCropGivesOneExtra(GameTestHelper helper) {
		Visitor farmer = Visitor.arrive(helper, new Vec3(3, 1, 3));
		helper.setBlock(SOIL, Blocks.FARMLAND);
		BlockState wheat = Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 7);
		// Wheat always gives exactly one, so anything more is the bonus.
		helper.assertValueEqual(harvest(helper, farmer, wheat, Items.WHEAT), 1, "wheat from new soil");
		helper.assertValueEqual(harvest(helper, farmer, wheat, Items.WHEAT), 1, "wheat after wheat");
		harvest(helper, farmer, ModBlocks.ONIONS.defaultBlockState().setValue(CropBlock.AGE, 7), ModItems.ONION);
		helper.assertValueEqual(harvest(helper, farmer, wheat, Items.WHEAT), 2, "wheat after onions");
		// An unripe crop doesn't count as a harvest.
		harvest(helper, farmer, ModBlocks.ONIONS.defaultBlockState(), ModItems.ONION);
		helper.assertValueEqual(harvest(helper, farmer, wheat, Items.WHEAT), 1, "wheat after unripe onions");

		// Picking counts too.
		helper.setBlock(CROP, ModBlocks.TOMATOES.defaultBlockState().setValue(CropBlock.AGE, 7));
		Hands.click(helper, farmer, CROP);
		int tomatoes = collect(helper, ModItems.TOMATO);
		helper.assertTrue(tomatoes >= 2, "Tomatoes after wheat should give one extra, but gave " + tomatoes);
		farmer.leave();
		helper.succeed();
	}

	private static int harvest(GameTestHelper helper, Visitor farmer, BlockState crop, Item item) {
		helper.setBlock(CROP, crop);
		farmer.gameMode.destroyBlock(helper.absolutePos(CROP));
		return collect(helper, item);
	}

	private static int collect(GameTestHelper helper, Item item) {
		var drops = helper.getEntities(EntityTypes.ITEM);
		int count = drops.stream().filter(drop -> drop.getItem().is(item)).mapToInt(drop -> drop.getItem().getCount()).sum();
		drops.forEach(net.minecraft.world.entity.Entity::discard);
		return count;
	}

	@GameTest
	public void glassRoofsMakeAGreenhouse(GameTestHelper helper) {
		helper.setBlock(SOIL, Blocks.FARMLAND);
		helper.setBlock(CROP, Blocks.WHEAT);
		assertGreenhouse(helper, false);
		helper.setBlock(CROP.above(3), Blocks.GLASS);
		assertGreenhouse(helper, true);
		helper.setBlock(CROP.above(2), Blocks.OAK_PLANKS);
		assertGreenhouse(helper, false);
		helper.setBlock(CROP.above(2), Blocks.AIR);

		// The same number of random ticks grows more under glass.
		int covered = growth(helper);
		helper.setBlock(CROP.above(3), Blocks.AIR);
		int open = growth(helper);
		helper.assertTrue(covered > open * 1.2, "Wheat should grow faster under glass: " + covered + " and " + open);
		helper.succeed();
	}

	private static void assertGreenhouse(GameTestHelper helper, boolean expected) {
		helper.assertTrue(Greenhouse.covers(helper.getLevel(), helper.absolutePos(CROP)) == expected, "Greenhouse should be " + expected);
	}

	/** How often wheat grew in many tries, starting over every time it does. */
	private static int growth(GameTestHelper helper) {
		helper.setBlock(CROP.north(), Blocks.GLOWSTONE);
		int grown = 0;
		for (int i = 0; i < 6000; i++) {
			helper.setBlock(CROP, Blocks.WHEAT);
			helper.randomTick(CROP);
			grown += helper.getBlockState(CROP).getValue(CropBlock.AGE);
		}
		helper.setBlock(CROP.north(), Blocks.AIR);
		return grown;
	}

	@GameTest(maxTicks = 200)
	public void sprinklersKeepFarmlandWet(GameTestHelper helper) {
		BlockPos water = new BlockPos(3, 1, 3);
		BlockPos farmland = new BlockPos(6, 1, 6);
		helper.setBlock(farmland, Blocks.FARMLAND);
		helper.setBlock(water.above(), ModBlocks.SPRINKLER);
		helper.startSequence().thenIdle(50)
				.thenExecute(() -> {
					helper.assertBlockProperty(water.above(), SprinklerBlock.SPRAYING, false);
					helper.assertBlockProperty(farmland, FarmlandBlock.MOISTURE, 0);
					helper.setBlock(water, Blocks.WATER);
				})
				.thenIdle(50)
				.thenExecute(() -> {
					helper.assertBlockProperty(water.above(), SprinklerBlock.SPRAYING, true);
					helper.assertBlockProperty(farmland, FarmlandBlock.MOISTURE, FarmlandBlock.MAX_MOISTURE);
					helper.setBlock(water.above().east(), Blocks.REDSTONE_BLOCK);
				})
				.thenIdle(50)
				.thenExecute(() -> helper.assertBlockProperty(water.above(), SprinklerBlock.SPRAYING, false))
				.thenSucceed();
	}

	@GameTest(padding = 20)
	public void scarecrowsGuardTheField(GameTestHelper helper) {
		helper.setBlock(SOIL, Blocks.FARMLAND);
		Rabbit rabbit = helper.spawnWithNoFreeWill((EntityType<Rabbit>) EntityTypes.RABBIT, CROP);
		BlockPos stand = new BlockPos(5, 1, 5);
		helper.setBlock(stand, ModBlocks.SCARECROW);
		helper.setBlock(stand.above(), ModBlocks.SCARECROW.defaultBlockState().setValue(ScarecrowBlock.HALF,
				net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER));
		trample(helper, rabbit);
		helper.assertBlockPresent(Blocks.FARMLAND, SOIL);

		// Breaking one half takes the other with it.
		helper.getLevel().destroyBlock(helper.absolutePos(stand.above()), true);
		helper.assertBlockPresent(Blocks.AIR, stand);
		helper.assertItemEntityPresent(ModBlocks.SCARECROW.asItem(), stand, 2);
		trample(helper, rabbit);
		helper.assertBlockPresent(Blocks.DIRT, SOIL);
		helper.succeed();
	}

	private static void trample(GameTestHelper helper, Rabbit rabbit) {
		BlockPos soil = helper.absolutePos(SOIL);
		BlockState state = helper.getLevel().getBlockState(soil);
		((FarmlandBlock) Blocks.FARMLAND).turnToBaseBlock(rabbit, state, helper.getLevel(), soil);
	}
}
