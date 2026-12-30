package io.github.jaspeterson.pasturepantry.farming;

import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A crop that needs a second block of height once it is half grown. Only the lower half grows. */
public class TallCropBlock extends DoublePlantBlock implements BonemealableBlock {
	public static final IntegerProperty AGE = BlockStateProperties.AGE_7;
	public static final int MAX_AGE = 7;
	/** From this age on there is an upper half. */
	public static final int TALL_AGE = 4;
	private static final int LIGHT_TO_GROW = 9;

	private final Supplier<Item> seed;

	public TallCropBlock(Properties properties, Supplier<Item> seed) {
		super(properties);
		this.seed = seed;
		this.registerDefaultState(this.stateDefinition.any().setValue(AGE, 0).setValue(HALF, DoubleBlockHalf.LOWER));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(AGE);
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
		return state.is(BlockTags.SUPPORTS_CROPS);
	}

	protected float growthSpeed(BlockGetter level, BlockPos pos) {
		return PantryCropBlock.growthSpeed(this, level, pos);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		// Seedlings are one block tall, so unlike other double plants they don't need room above yet.
		return this.defaultBlockState();
	}

	@Override
	public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
	}

	@Override
	protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
			Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
		if (state.getValue(AGE) >= TALL_AGE) {
			return super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
		}
		return state.canSurvive(level, pos) ? state : Blocks.AIR.defaultBlockState();
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		int height = 4 * (state.getValue(AGE) + 1);
		return state.getValue(HALF) == DoubleBlockHalf.LOWER
				? Block.column(14, 0, Math.min(16, height))
				: Block.column(14, 0, Math.max(2, height - 16));
	}

	@Override
	protected boolean isRandomlyTicking(BlockState state) {
		return state.getValue(HALF) == DoubleBlockHalf.LOWER && state.getValue(AGE) < MAX_AGE;
	}

	@Override
	protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		if (level.getRawBrightness(pos.above(), 0) >= LIGHT_TO_GROW
				&& random.nextInt((int) (25.0F / this.growthSpeed(level, pos)) + 1) == 0) {
			this.grow(level, pos, state, 1);
		}
	}

	/** Grows as far as the space above allows. */
	private void grow(ServerLevel level, BlockPos pos, BlockState lower, int stages) {
		int age = Math.min(MAX_AGE, lower.getValue(AGE) + stages);
		if (age >= TALL_AGE && !this.hasRoomAbove(level, pos)) {
			age = TALL_AGE - 1;
		}
		if (age <= lower.getValue(AGE)) {
			return;
		}
		BlockState grown = lower.setValue(AGE, age);
		level.setBlock(pos, grown, Block.UPDATE_CLIENTS);
		if (age >= TALL_AGE) {
			level.setBlockAndUpdate(pos.above(), copyWaterloggedFrom(level, pos.above(), grown.setValue(HALF, DoubleBlockHalf.UPPER)));
		}
	}

	private boolean hasRoomAbove(LevelReader level, BlockPos pos) {
		BlockState above = level.getBlockState(pos.above());
		return level.isInsideBuildHeight(pos.above()) && (above.isAir() || above.is(this));
	}

	private static BlockPos lowerPos(BlockPos pos, BlockState state) {
		return state.getValue(HALF) == DoubleBlockHalf.LOWER ? pos : pos.below();
	}

	@Override
	public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
		int age = state.getValue(AGE);
		return age < MAX_AGE && (age != TALL_AGE - 1 || this.hasRoomAbove(level, pos));
	}

	@Override
	public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state,
			BonemealSource source) {
		return true;
	}

	@Override
	public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state,
			BonemealSource source) {
		BlockPos lower = lowerPos(pos, state);
		BlockState lowerState = level.getBlockState(lower);
		if (lowerState.is(this)) {
			this.grow(level, lower, lowerState, 2 + random.nextInt(2));
		}
	}

	@Override
	protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData) {
		return new ItemStack(this.seed.get());
	}

	/** Trampling and placing blocks can't replace a crop. */
	@Override
	protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
		return false;
	}
}
