package io.github.jaspeterson.pasturepantry.test;

import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.ModWorldgen;
import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.farming.TallCropBlock;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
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
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class CropTest {
	private static final BlockPos SOIL = new BlockPos(1, 1, 1);
	private static final BlockPos CROP = SOIL.above();
	private static final int PLENTY = 12;

	@GameTest
	public void cropsArePlantedGrownAndHarvested(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Map<Item, Item> crops = Map.of(ModItems.TOMATO_SEEDS, ModItems.TOMATO, ModItems.ONION, ModItems.ONION,
				ModItems.CABBAGE_SEEDS, ModItems.CABBAGE, ModItems.GARLIC, ModItems.GARLIC, ModItems.CORN_KERNELS, ModItems.CORN,
				ModItems.CHILI_PEPPER_SEEDS, ModItems.CHILI_PEPPER, ModItems.STRAWBERRY_SEEDS, ModItems.STRAWBERRY,
				ModItems.SOYBEANS, ModItems.SOYBEANS);
		crops.forEach((seed, crop) -> {
			helper.setBlock(SOIL, Blocks.FARMLAND);
			Hands.hold(player, seed, 1);
			Hands.click(helper, player, SOIL);
			helper.assertTrue(player.getMainHandItem().isEmpty(), seed + " should be planted");
			fertilize(helper, player, CROP);
			helper.getLevel().destroyBlock(helper.absolutePos(CROP), true);
			helper.assertItemEntityPresent(crop, CROP, 2);
			helper.assertItemEntityPresent(seed, CROP, 2);
		});
		helper.succeed();
	}

	@GameTest
	public void tomatoesArePickedByHand(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		helper.setBlock(SOIL, Blocks.FARMLAND);
		helper.setBlock(CROP, ModBlocks.TOMATOES.defaultBlockState().setValue(CropBlock.AGE, 7));
		Hands.click(helper, player, CROP);
		helper.assertItemEntityPresent(ModItems.TOMATO, CROP, 2);
		helper.assertBlockProperty(CROP, CropBlock.AGE, 4);
		helper.succeed();
	}

	@GameTest
	public void cornNeedsRoomToGrowTall(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		helper.setBlock(SOIL, Blocks.FARMLAND);
		helper.setBlock(CROP, ModBlocks.CORN);
		helper.setBlock(CROP.above(), Blocks.GLASS);
		fertilize(helper, player, CROP);
		helper.assertBlockProperty(CROP, TallCropBlock.AGE, TallCropBlock.TALL_AGE - 1);

		helper.setBlock(CROP.above(), Blocks.AIR);
		fertilize(helper, player, CROP);
		helper.assertBlockProperty(CROP, TallCropBlock.AGE, TallCropBlock.MAX_AGE);
		helper.assertBlockProperty(CROP.above(), TallCropBlock.HALF, DoubleBlockHalf.UPPER);

		// Either half takes down the whole plant.
		helper.getLevel().destroyBlock(helper.absolutePos(CROP.above()), true);
		helper.assertBlockPresent(Blocks.AIR, CROP);
		helper.assertItemEntityPresent(ModItems.CORN, CROP, 2);
		helper.succeed();
	}

	@GameTest
	public void riceGrowsInShallowWater(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		pond(helper);
		Hands.hold(player, ModItems.RICE, 1);
		Hands.click(helper, player, SOIL);
		helper.assertBlockPresent(ModBlocks.RICE, CROP);
		fertilize(helper, player, CROP);
		helper.assertBlockPresent(ModBlocks.RICE, CROP.above());

		helper.getLevel().destroyBlock(helper.absolutePos(CROP), true);
		helper.assertItemEntityPresent(ModItems.RICE, CROP, 2);
		helper.assertBlockPresent(Blocks.WATER, CROP);

		helper.setBlock(CROP, Blocks.AIR);
		Hands.hold(player, ModItems.RICE, 1);
		Hands.click(helper, player, SOIL);
		helper.assertBlockPresent(Blocks.AIR, CROP);
		helper.succeed();
	}

	/** Checks that each wild crop is in a biome it should be in, and can be placed there. */
	@GameTest
	public void wildCropsGenerate(GameTestHelper helper) {
		Map<String, ResourceKey<Biome>> homes = Map.of("tomato", Biomes.SAVANNA, "onion", Biomes.PLAINS,
				"cabbage", Biomes.TAIGA, "garlic", Biomes.FOREST, "corn", Biomes.SUNFLOWER_PLAINS, "rice", Biomes.SWAMP,
				"chili_pepper", Biomes.JUNGLE, "strawberry", Biomes.FOREST, "soybean", Biomes.PLAINS, "grape", Biomes.BIRCH_FOREST);
		Map<String, Block> blocks = Map.of("tomato", ModBlocks.WILD_TOMATOES, "onion", ModBlocks.WILD_ONIONS,
				"cabbage", ModBlocks.WILD_CABBAGES, "garlic", ModBlocks.WILD_GARLIC, "corn", ModBlocks.WILD_CORN,
				"rice", ModBlocks.RICE, "chili_pepper", ModBlocks.WILD_CHILI_PEPPERS, "strawberry", ModBlocks.WILD_STRAWBERRIES,
				"soybean", ModBlocks.WILD_SOYBEANS, "grape", ModBlocks.WILD_GRAPES);
		var level = helper.getLevel();
		var features = level.registryAccess().lookupOrThrow(Registries.PLACED_FEATURE);
		var biomes = level.registryAccess().lookupOrThrow(Registries.BIOME);
		for (String crop : ModWorldgen.WILD_CROPS) {
			PlacedFeature patch = features.getOrThrow(
					ResourceKey.create(Registries.PLACED_FEATURE, PasturePantry.id("patch_wild_" + crop))).value();
			helper.assertTrue(biomes.getOrThrow(homes.get(crop)).value().getGenerationSettings().hasFeature(patch),
					"Wild " + crop + " should be in " + homes.get(crop));

			if (crop.equals("rice")) {
				pond(helper);
			} else {
				helper.setBlock(SOIL, Blocks.GRASS_BLOCK);
				helper.setBlock(CROP, Blocks.AIR);
			}
			patch.feature().value().place(level, level.getChunkSource().getGenerator(), level.getRandom(), helper.absolutePos(CROP));
			helper.assertBlockPresent(blocks.get(crop), CROP);
		}
		helper.succeed();
	}

	private static void fertilize(GameTestHelper helper, Player player, BlockPos pos) {
		Hands.hold(player, Items.BONE_MEAL, PLENTY);
		Hands.click(helper, player, pos, PLENTY);
		Hands.empty(player);
	}

	/** One block of water in the middle, with mud below and walls around it. */
	private static void pond(GameTestHelper helper) {
		for (int x = 0; x < 3; x++) {
			for (int z = 0; z < 3; z++) {
				helper.setBlock(new BlockPos(x, 2, z), Blocks.STONE);
			}
		}
		helper.setBlock(SOIL, Blocks.MUD);
		helper.setBlock(CROP, Blocks.WATER);
	}
}
