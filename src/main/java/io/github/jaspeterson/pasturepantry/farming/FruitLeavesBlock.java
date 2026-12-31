package io.github.jaspeterson.pasturepantry.farming;

import java.util.Optional;
import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

/** Leaves of a fruit tree. Where there is open air below them, blossoms appear that turn into fruit. */
public class FruitLeavesBlock extends LeavesBlock {
	/** One in this many random ticks makes a blossom, which takes about seven minutes. */
	private static final int BLOSSOM_CHANCE = 6;

	private final Supplier<Block> fruit;

	/** @param fruit the {@link HangingFruitBlock} that grows below */
	public FruitLeavesBlock(Properties properties, Supplier<Block> fruit) {
		super(Optional.empty(), properties);
		this.fruit = fruit;
	}

	@Override
	protected boolean isRandomlyTicking(BlockState state) {
		return true;
	}

	@Override
	protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		super.randomTick(state, level, pos, random);
		if (!this.decaying(state) && hasRoom(level, pos.below()) && random.nextInt(BLOSSOM_CHANCE) == 0) {
			level.setBlockAndUpdate(pos.below(), this.fruit.get().defaultBlockState());
		}
	}

	/** Fruit never hangs side by side, so that a tree doesn't fill up completely. */
	private static boolean hasRoom(ServerLevel level, BlockPos pos) {
		return level.isEmptyBlock(pos) && Direction.Plane.HORIZONTAL.stream()
				.noneMatch(side -> level.getBlockState(pos.relative(side)).getBlock() instanceof HangingFruitBlock);
	}
}
