package io.github.jaspeterson.pasturepantry.farming;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import io.github.jaspeterson.pasturepantry.ModSounds;

/** A wooden lattice that a vine climbs. The vine is planted at the bottom, and spreads to every trellis it touches. */
public class TrellisBlock extends Block implements BonemealableBlock {
	/** The direction that the lattice runs in. */
	public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.HORIZONTAL_AXIS;
	/** 0 is a bare trellis. */
	public static final IntegerProperty GROWTH = IntegerProperty.create("growth", 0, 4);
	public static final int PLANTED = 1;
	/** From here on it spreads. It is also what is left after picking. */
	public static final int LEAFY = 2;
	public static final int RIPE = 4;
	private static final int LIGHT_TO_GROW = 9;
	/** One in this many random ticks grows it, which is about eleven minutes for each step. */
	private static final int GROWTH_CHANCE = 10;
	private static final int SPREAD_CHANCE = 6;
	private static final VoxelShape ALONG_X = Block.box(0, 0, 6, 16, 16, 10);
	private static final VoxelShape ALONG_Z = Block.box(6, 0, 0, 10, 16, 16);

	private final Supplier<Item> seed;
	private final Supplier<Item> fruit;

	public TrellisBlock(Properties properties, Supplier<Item> seed, Supplier<Item> fruit) {
		super(properties);
		this.seed = seed;
		this.fruit = fruit;
		this.registerDefaultState(this.stateDefinition.any().setValue(AXIS, Direction.Axis.X).setValue(GROWTH, 0));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(AXIS, GROWTH);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState().setValue(AXIS, context.getHorizontalDirection().getClockWise().getAxis());
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation) {
		return rotation == Rotation.NONE || rotation == Rotation.CLOCKWISE_180 ? state
				: state.setValue(AXIS, state.getValue(AXIS) == Direction.Axis.X ? Direction.Axis.Z : Direction.Axis.X);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return state.getValue(AXIS) == Direction.Axis.X ? ALONG_X : ALONG_Z;
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (state.getValue(GROWTH) > 0 || !stack.is(this.seed.get())
				|| !level.getBlockState(pos.below()).is(BlockTags.SUPPORTS_VEGETATION)) {
			return super.useItemOn(stack, state, level, pos, player, hand, hit);
		}
		if (!level.isClientSide()) {
			level.setBlockAndUpdate(pos, state.setValue(GROWTH, PLANTED));
			stack.consume(1, player);
			ModSounds.play(level, pos, ModSounds.TRELLIS_PLANT);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (state.getValue(GROWTH) != RIPE) {
			return InteractionResult.PASS;
		}
		if (!level.isClientSide()) {
			popResourceFromFace(level, pos, hit.getDirection(), new ItemStack(this.fruit.get(), 1 + level.getRandom().nextInt(3)));
			level.setBlock(pos, state.setValue(GROWTH, LEAFY), Block.UPDATE_CLIENTS);
			ModSounds.play(level, pos, ModSounds.CROP_PICK);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected boolean isRandomlyTicking(BlockState state) {
		return state.getValue(GROWTH) > 0;
	}

	@Override
	protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		if (level.getRawBrightness(pos, 0) < LIGHT_TO_GROW) {
			return;
		}
		if (random.nextInt(GROWTH_CHANCE) == 0) {
			this.grow(state, level, pos);
		}
		if (random.nextInt(SPREAD_CHANCE) == 0) {
			this.spread(state, level, pos, random);
		}
	}

	private void grow(BlockState state, ServerLevel level, BlockPos pos) {
		if (state.getValue(GROWTH) < RIPE) {
			level.setBlock(pos, state.setValue(GROWTH, state.getValue(GROWTH) + 1), Block.UPDATE_CLIENTS);
		}
	}

	/** Climbs onto one bare trellis above or beside it. */
	private void spread(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		List<BlockPos> bare = this.bareNeighbors(state, level, pos);
		if (!bare.isEmpty()) {
			BlockPos next = bare.get(random.nextInt(bare.size()));
			level.setBlock(next, level.getBlockState(next).setValue(GROWTH, PLANTED), Block.UPDATE_CLIENTS);
		}
	}

	private List<BlockPos> bareNeighbors(BlockState state, LevelReader level, BlockPos pos) {
		List<BlockPos> bare = new ArrayList<>();
		if (state.getValue(GROWTH) >= LEAFY) {
			for (Direction direction : Direction.values()) {
				BlockState neighbor = level.getBlockState(pos.relative(direction));
				if (direction != Direction.DOWN && neighbor.is(this) && neighbor.getValue(GROWTH) == 0) {
					bare.add(pos.relative(direction));
				}
			}
		}
		return bare;
	}

	@Override
	public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
		int growth = state.getValue(GROWTH);
		return growth > 0 && (growth < RIPE || !this.bareNeighbors(state, level, pos).isEmpty());
	}

	@Override
	public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state,
			BonemealSource source) {
		return true;
	}

	@Override
	public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state,
			BonemealSource source) {
		this.spread(state, level, pos, random);
		this.grow(state, level, pos);
	}
}
