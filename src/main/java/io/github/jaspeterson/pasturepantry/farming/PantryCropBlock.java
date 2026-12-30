package io.github.jaspeterson.pasturepantry.farming;

import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;

/** A crop that grows on farmland like wheat, and is broken to harvest it. */
public class PantryCropBlock extends CropBlock {
	private final Supplier<Item> seed;

	public PantryCropBlock(Properties properties, Supplier<Item> seed) {
		super(properties);
		this.seed = seed;
	}

	@Override
	protected ItemLike getBaseSeedId() {
		return this.seed.get();
	}

	/** Vanilla's growth speed, which depends on the farmland and neighbors, for crops that can't extend CropBlock. */
	static float growthSpeed(Block crop, BlockGetter level, BlockPos pos) {
		return getGrowthSpeed(crop, level, pos);
	}
}
