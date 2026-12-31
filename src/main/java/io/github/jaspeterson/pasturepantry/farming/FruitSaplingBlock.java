package io.github.jaspeterson.pasturepantry.farming;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.Feature;

import io.github.jaspeterson.pasturepantry.PasturePantry;

/** A sapling that a cutting was grafted onto. */
public class FruitSaplingBlock extends SaplingBlock {
	/** @param tree the feature that it grows into */
	public FruitSaplingBlock(Properties properties, String tree) {
		super(grower(ResourceKey.create(Registries.FEATURE, PasturePantry.id(tree))), properties);
	}

	private static TreeGrower grower(ResourceKey<Feature> tree) {
		return new TreeGrower(WeightedList.of(tree), WeightedList.of(), WeightedList.of(), tree);
	}
}
