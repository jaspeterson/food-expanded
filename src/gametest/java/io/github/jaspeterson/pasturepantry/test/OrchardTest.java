package io.github.jaspeterson.pasturepantry.test;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.farming.FruitLeavesBlock;
import io.github.jaspeterson.pasturepantry.farming.TrellisBlock;

public class OrchardTest {
	private static final BlockPos SOIL = new BlockPos(3, 1, 3);
	private static final BlockPos PLANT = SOIL.above();
	private static final int MANY_TICKS = 2000;

	@GameTest
	public void fruitIsPickedAndGrowsBack(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		BlockPos bearing = findLeaves(helper, true);
		BlockPos barren = findLeaves(helper, false);
		BlockState leaves = ModBlocks.LEMON_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
		helper.setBlock(bearing, leaves);
		helper.setBlock(barren, leaves);
		tick(helper, bearing);
		tick(helper, barren);
		helper.assertBlockProperty(bearing, FruitLeavesBlock.FRUIT, FruitLeavesBlock.RIPE);
		helper.assertBlockProperty(barren, FruitLeavesBlock.FRUIT, 0);

		Hands.click(helper, player, bearing);
		helper.assertItemEntityPresent(ModItems.LEMON, bearing, 2);
		helper.assertBlockProperty(bearing, FruitLeavesBlock.FRUIT, 0);
		helper.succeed();
	}

	@GameTest
	public void cuttingsTurnAnySaplingIntoAFruitTree(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		graft(helper, player, ModBlocks.OLIVE_LEAVES, ModItems.OLIVE_CUTTING, ModBlocks.OLIVE_SAPLING);
		graft(helper, player, ModBlocks.LEMON_LEAVES, ModItems.LEMON_CUTTING, ModBlocks.LEMON_SAPLING);
		helper.succeed();
	}

	private static void graft(GameTestHelper helper, Player player, Block leaves, Item cutting, Block sapling) {
		BlockPos branch = SOIL.offset(2, 1, 0);
		helper.setBlock(branch, leaves.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true)
				.setValue(FruitLeavesBlock.FRUIT, FruitLeavesBlock.IN_BLOOM));
		Hands.hold(player, Items.SHEARS, 1);
		Hands.click(helper, player, branch);
		helper.assertItemEntityPresent(cutting, branch, 2);
		helper.assertBlockProperty(branch, FruitLeavesBlock.FRUIT, 0);
		helper.setBlock(branch, Blocks.AIR);

		helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
		helper.setBlock(PLANT, Blocks.BIRCH_SAPLING);
		Hands.hold(player, cutting, 1);
		Hands.click(helper, player, PLANT);
		helper.assertBlockPresent(sapling, PLANT);
		helper.assertTrue(player.getMainHandItem().isEmpty(), "The cutting should be used up");
	}

	@GameTest(maxTicks = 200)
	public void graftedSaplingsGrow(GameTestHelper helper) {
		helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
		grow(helper, ModBlocks.LEMON_SAPLING, Blocks.OAK_LOG, ModBlocks.LEMON_LEAVES);
		grow(helper, ModBlocks.OLIVE_SAPLING, Blocks.ACACIA_LOG, ModBlocks.OLIVE_LEAVES);
		helper.succeed();
	}

	private static void grow(GameTestHelper helper, Block sapling, Block log, Block leaves) {
		clear(helper);
		helper.setBlock(PLANT, sapling);
		for (int i = 0; i < 50 && helper.getBlockState(PLANT).is(sapling); i++) {
			BlockState state = helper.getBlockState(PLANT);
			((net.minecraft.world.level.block.SaplingBlock) sapling).advanceTree(helper.getLevel(), helper.absolutePos(PLANT), state,
					helper.getLevel().getRandom());
		}
		helper.assertBlockPresent(log, PLANT);
		long leafCount = BlockPos.betweenClosedStream(0, 1, 0, 7, 7, 7).filter(pos -> helper.getBlockState(pos).is(leaves)).count();
		helper.assertTrue(leafCount > 15, "The tree should have leaves, but has " + leafCount);
		clear(helper);
	}

	@GameTest
	public void wildFruitTreesGenerate(GameTestHelper helper) {
		wildTree(helper, "olive_tree", Biomes.SAVANNA, Blocks.ACACIA_LOG);
		wildTree(helper, "lemon_tree", Biomes.JUNGLE, Blocks.OAK_LOG);
		helper.succeed();
	}

	private static void wildTree(GameTestHelper helper, String tree, ResourceKey<Biome> home, Block log) {
		var level = helper.getLevel();
		var placed = level.registryAccess().lookupOrThrow(Registries.PLACED_FEATURE)
				.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE, PasturePantry.id("patch_wild_" + tree))).value();
		helper.assertTrue(level.registryAccess().lookupOrThrow(Registries.BIOME).getOrThrow(home).value().getGenerationSettings()
				.hasFeature(placed), tree + " should be in " + home);
		clear(helper);
		helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
		helper.assertTrue(placed.feature().value().place(level, level.getChunkSource().getGenerator(), level.getRandom(),
				helper.absolutePos(PLANT)), tree + " should fit");
		helper.assertBlockPresent(log, PLANT);
		clear(helper);
	}

	@GameTest
	public void grapesClimbATrellis(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
		BlockState bare = ModBlocks.TRELLIS.defaultBlockState();
		BlockPos[] frame = {PLANT, PLANT.above(), PLANT.above().relative(Direction.EAST)};
		for (BlockPos pos : frame) {
			helper.setBlock(pos, bare);
		}
		// The vine needs soil to start in.
		Hands.hold(player, ModItems.GRAPE_SEEDS, 1);
		Hands.click(helper, player, frame[1]);
		helper.assertBlockProperty(frame[1], TrellisBlock.GROWTH, 0);
		Hands.click(helper, player, PLANT);
		helper.assertBlockProperty(PLANT, TrellisBlock.GROWTH, TrellisBlock.PLANTED);
		helper.assertTrue(player.getMainHandItem().isEmpty(), "The seeds should be planted");

		helper.setBlock(frame[2].above(), Blocks.GLOWSTONE);
		for (BlockPos pos : frame) {
			tick(helper, pos);
			helper.assertBlockProperty(pos, TrellisBlock.GROWTH, TrellisBlock.RIPE);
		}
		Hands.click(helper, player, frame[2]);
		helper.assertItemEntityPresent(ModItems.GRAPES, frame[2], 2);
		helper.assertBlockProperty(frame[2], TrellisBlock.GROWTH, TrellisBlock.LEAFY);
		helper.succeed();
	}

	private static BlockPos findLeaves(GameTestHelper helper, boolean bearing) {
		return BlockPos.betweenClosedStream(1, 2, 1, 6, 4, 6).map(BlockPos::immutable)
				.filter(pos -> FruitLeavesBlock.bearsAt(helper.absolutePos(pos)) == bearing).findFirst().orElseThrow();
	}

	private static void tick(GameTestHelper helper, BlockPos pos) {
		for (int i = 0; i < MANY_TICKS; i++) {
			helper.randomTick(pos);
		}
	}

	private static void clear(GameTestHelper helper) {
		BlockPos.betweenClosedStream(0, 2, 0, 7, 7, 7).map(BlockPos::immutable).forEach(pos -> helper.setBlock(pos, Blocks.AIR));
	}
}
