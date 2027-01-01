package io.github.jaspeterson.pasturepantry.test;

import java.util.List;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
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
import io.github.jaspeterson.pasturepantry.farming.FruitTrunkBlock;
import io.github.jaspeterson.pasturepantry.farming.HangingFruitBlock;
import io.github.jaspeterson.pasturepantry.farming.TrellisBlock;

public class OrchardTest {
	private static final BlockPos SOIL = new BlockPos(3, 1, 3);
	private static final BlockPos PLANT = SOIL.above();
	private static final int MANY_TICKS = 2000;

	@GameTest
	public void fruitIsPickedAndGrowsBack(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		BlockPos branch = PLANT.above();
		BlockPos covered = branch.offset(2, 0, 0);
		helper.setBlock(branch, leaves(ModBlocks.LEMON_LEAVES));
		helper.setBlock(branch.east(), leaves(ModBlocks.LEMON_LEAVES));
		helper.setBlock(branch.south().west(), leaves(ModBlocks.LEMON_LEAVES));
		helper.setBlock(covered, leaves(ModBlocks.LEMON_LEAVES));
		helper.setBlock(covered.below(), Blocks.STONE);
		tick(helper, branch);
		tick(helper, branch.east());
		tick(helper, branch.south().west());
		tick(helper, covered);
		helper.assertBlockPresent(ModBlocks.HANGING_LEMON, PLANT);
		helper.assertBlockPresent(Blocks.AIR, PLANT.east());
		helper.assertBlockPresent(Blocks.AIR, PLANT.south().west());
		helper.assertBlockPresent(Blocks.STONE, covered.below());
		Hands.click(helper, player, PLANT);
		helper.assertBlockProperty(PLANT, HangingFruitBlock.AGE, HangingFruitBlock.BLOSSOM);

		ripen(helper, PLANT);
		Hands.click(helper, player, PLANT);
		helper.assertItemEntityPresent(ModItems.LEMON, PLANT, 2);
		helper.assertBlockPresent(Blocks.AIR, PLANT);
		tick(helper, branch);
		helper.assertBlockPresent(ModBlocks.HANGING_LEMON, PLANT);
		helper.succeed();
	}

	@GameTest
	public void fruitFallsWithItsLeaves(GameTestHelper helper) {
		helper.setBlock(PLANT.above(), leaves(ModBlocks.APPLE_LEAVES));
		tick(helper, PLANT.above());
		ripen(helper, PLANT);
		helper.setBlock(PLANT.above(), Blocks.AIR);
		helper.assertBlockPresent(Blocks.AIR, PLANT);
		helper.assertItemEntityPresent(Items.APPLE, PLANT, 2);
		helper.succeed();
	}

	@GameTest
	public void cuttingsTurnAnySaplingIntoAFruitTree(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		graft(helper, player, ModBlocks.OLIVE_LEAVES, ModBlocks.HANGING_OLIVES, ModItems.OLIVE_CUTTING, ModBlocks.OLIVE_SAPLING);
		graft(helper, player, ModBlocks.LEMON_LEAVES, ModBlocks.HANGING_LEMON, ModItems.LEMON_CUTTING, ModBlocks.LEMON_SAPLING);
		graft(helper, player, ModBlocks.APPLE_LEAVES, ModBlocks.HANGING_APPLE, ModItems.APPLE_CUTTING, ModBlocks.APPLE_SAPLING);
		graft(helper, player, ModBlocks.SWEET_CHERRY_LEAVES, ModBlocks.HANGING_CHERRIES, ModItems.SWEET_CHERRY_CUTTING,
				ModBlocks.SWEET_CHERRY_SAPLING);
		helper.succeed();
	}

	private static void graft(GameTestHelper helper, Player player, Block leaves, Block fruit, Item cutting, Block sapling) {
		BlockPos blossom = SOIL.offset(2, 1, 0);
		helper.setBlock(blossom.above(), leaves(leaves));
		helper.setBlock(blossom, fruit);
		Hands.hold(player, Items.SHEARS, 1);
		Hands.click(helper, player, blossom);
		helper.assertItemEntityPresent(cutting, blossom, 2);
		helper.assertBlockPresent(Blocks.AIR, blossom);
		helper.setBlock(blossom.above(), Blocks.AIR);

		helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
		helper.setBlock(PLANT, Blocks.BIRCH_SAPLING);
		Hands.hold(player, cutting, 1);
		Hands.click(helper, player, PLANT);
		helper.assertBlockPresent(sapling, PLANT);
		helper.assertTrue(player.getMainHandItem().isEmpty(), "The cutting should be used up");
	}

	@GameTest(maxTicks = 200)
	public void graftedSaplingsGrowIntoSmallTrees(GameTestHelper helper) {
		helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
		grow(helper, ModBlocks.LEMON_SAPLING, ModBlocks.LEMON_TRUNK, ModBlocks.LEMON_LEAVES);
		grow(helper, ModBlocks.OLIVE_SAPLING, ModBlocks.OLIVE_TRUNK, ModBlocks.OLIVE_LEAVES);
		grow(helper, ModBlocks.APPLE_SAPLING, ModBlocks.APPLE_TRUNK, ModBlocks.APPLE_LEAVES);
		grow(helper, ModBlocks.SWEET_CHERRY_SAPLING, ModBlocks.SWEET_CHERRY_TRUNK, ModBlocks.SWEET_CHERRY_LEAVES);
		helper.succeed();
	}

	@GameTest
	public void cuttingTheBottomFellsTheTrunk(GameTestHelper helper) {
		helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
		for (int y = 0; y < 4; y++) {
			helper.setBlock(PLANT.above(y), ModBlocks.APPLE_TRUNK);
		}
		helper.setBlock(PLANT, Blocks.AIR);
		helper.succeedWhen(() -> {
			for (int y = 0; y < 4; y++) {
				helper.assertBlockPresent(Blocks.AIR, PLANT.above(y));
			}
			helper.assertItemEntityPresent(Items.STICK, PLANT, 3);
		});
	}

	@GameTest
	public void silkTouchOnAnAxeTakesTheTrunk(GameTestHelper helper) {
		helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
		helper.setBlock(PLANT, ModBlocks.OLIVE_TRUNK);
		ItemStack axe = new ItemStack(Items.IRON_AXE);
		helper.assertTrue(trunkDrops(helper, axe).stream().allMatch(stack -> stack.is(Items.STICK)), "A plain axe should only give sticks");
		var silkTouch = helper.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH);
		axe.enchant(silkTouch, 1);
		List<ItemStack> drops = trunkDrops(helper, axe);
		helper.assertTrue(drops.size() == 1 && drops.getFirst().is(ModBlocks.OLIVE_TRUNK.asItem()), "Silk touch should give the trunk, got " + drops);
		ItemStack pickaxe = new ItemStack(Items.IRON_PICKAXE);
		pickaxe.enchant(silkTouch, 1);
		helper.assertTrue(trunkDrops(helper, pickaxe).stream().allMatch(stack -> stack.is(Items.STICK)), "Only an axe should give the trunk");

		// Placed again, it grows roots on soil but not on more trunk.
		helper.setBlock(PLANT, Blocks.AIR);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModBlocks.OLIVE_TRUNK, 2);
		Hands.click(helper, player, SOIL);
		Hands.click(helper, player, PLANT);
		helper.assertBlockProperty(PLANT, FruitTrunkBlock.ROOTED, true);
		helper.assertBlockProperty(PLANT.above(), FruitTrunkBlock.ROOTED, false);
		helper.succeed();
	}

	private static List<ItemStack> trunkDrops(GameTestHelper helper, ItemStack tool) {
		return Block.getDrops(helper.getBlockState(PLANT), helper.getLevel(), helper.absolutePos(PLANT), null, null, tool);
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
		helper.assertBlockProperty(PLANT, FruitTrunkBlock.ROOTED, true);
		helper.assertBlockProperty(PLANT.above(), FruitTrunkBlock.ROOTED, false);
		// Everybody can walk under it, and reach the lowest leaves.
		helper.assertTrue(BlockPos.betweenClosedStream(0, 2, 0, 7, 3, 7).noneMatch(pos -> helper.getBlockState(pos).is(leaves)), "The leaves hang too low");
		helper.assertBlockPresent(leaves, PLANT.above(2).east());
		helper.assertBlockPresent(Blocks.AIR, PLANT.above(5));
		long leafCount = BlockPos.betweenClosedStream(0, 1, 0, 7, 7, 7).filter(pos -> helper.getBlockState(pos).is(leaves)).count();
		helper.assertTrue(leafCount > 15, "The tree should have leaves, but has " + leafCount);
		clear(helper);
	}

	@GameTest
	public void wildFruitTreesGenerate(GameTestHelper helper) {
		wildTree(helper, "olive_tree", Biomes.SAVANNA, ModBlocks.OLIVE_TRUNK, ModBlocks.HANGING_OLIVES);
		wildTree(helper, "lemon_tree", Biomes.JUNGLE, ModBlocks.LEMON_TRUNK, ModBlocks.HANGING_LEMON);
		wildTree(helper, "apple_tree", Biomes.FOREST, ModBlocks.APPLE_TRUNK, ModBlocks.HANGING_APPLE);
		wildTree(helper, "sweet_cherry_tree", Biomes.CHERRY_GROVE, ModBlocks.SWEET_CHERRY_TRUNK, ModBlocks.HANGING_CHERRIES);
		helper.succeed();
	}

	private static void wildTree(GameTestHelper helper, String tree, ResourceKey<Biome> home, Block trunk, Block fruit) {
		var level = helper.getLevel();
		var placed = level.registryAccess().lookupOrThrow(Registries.PLACED_FEATURE)
				.getOrThrow(ResourceKey.create(Registries.PLACED_FEATURE, PasturePantry.id("patch_wild_" + tree))).value();
		helper.assertTrue(level.registryAccess().lookupOrThrow(Registries.BIOME).getOrThrow(home).value().getGenerationSettings()
				.hasFeature(placed), tree + " should be in " + home);
		clear(helper);
		helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
		helper.assertTrue(placed.feature().value().place(level, level.getChunkSource().getGenerator(), level.getRandom(),
				helper.absolutePos(PLANT)), tree + " should fit");
		helper.assertBlockPresent(trunk, PLANT);
		long fruits = BlockPos.betweenClosedStream(0, 3, 0, 7, 3, 7).filter(pos -> helper.getBlockState(pos).is(fruit)).count();
		helper.assertTrue(fruits > 0, tree + " should have fruit within reach");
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

	private static BlockState leaves(Block leaves) {
		return leaves.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
	}

	private static void ripen(GameTestHelper helper, BlockPos fruit) {
		tick(helper, fruit);
		helper.assertBlockProperty(fruit, HangingFruitBlock.AGE, HangingFruitBlock.RIPE);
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
