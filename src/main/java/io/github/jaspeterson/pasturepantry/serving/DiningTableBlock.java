package io.github.jaspeterson.pasturepantry.serving;

import java.util.Map;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Tables next to each other become one big table, with legs only at its corners. */
public class DiningTableBlock extends Block {
	/** Whether the table goes on in each direction. */
	public static final Map<Direction, BooleanProperty> CONNECTED = Map.of(Direction.NORTH, PipeBlock.NORTH, Direction.EAST, PipeBlock.EAST,
			Direction.SOUTH, PipeBlock.SOUTH, Direction.WEST, PipeBlock.WEST);
	private static final VoxelShape TOP = Block.box(0, 13, 0, 16, 16, 16);
	/** The leg between each direction and the next one clockwise. */
	private static final Map<Direction, VoxelShape> LEGS = Map.of(Direction.NORTH, Block.box(12, 0, 1, 15, 13, 4),
			Direction.EAST, Block.box(12, 0, 12, 15, 13, 15), Direction.SOUTH, Block.box(1, 0, 12, 4, 13, 15),
			Direction.WEST, Block.box(1, 0, 1, 4, 13, 4));

	private final Map<BlockState, VoxelShape> shapes;

	public DiningTableBlock(Properties properties) {
		super(properties);
		BlockState alone = this.stateDefinition.any();
		for (BooleanProperty side : CONNECTED.values()) {
			alone = alone.setValue(side, false);
		}
		this.registerDefaultState(alone);
		this.shapes = this.stateDefinition.getPossibleStates().stream()
				.collect(java.util.stream.Collectors.toUnmodifiableMap(state -> state, DiningTableBlock::shape));
	}

	private static VoxelShape shape(BlockState state) {
		VoxelShape shape = TOP;
		for (Direction side : LEGS.keySet()) {
			if (!state.getValue(CONNECTED.get(side)) && !state.getValue(CONNECTED.get(side.getClockWise()))) {
				shape = Shapes.or(shape, LEGS.get(side));
			}
		}
		return shape;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		CONNECTED.values().forEach(builder::add);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = this.defaultBlockState();
		for (Direction side : CONNECTED.keySet()) {
			state = state.setValue(CONNECTED.get(side), context.getLevel().getBlockState(context.getClickedPos().relative(side)).is(this));
		}
		return state;
	}

	@Override
	protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
			Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
		return direction.getAxis().isHorizontal() ? state.setValue(CONNECTED.get(direction), neighborState.is(this)) : state;
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation) {
		BlockState rotated = state;
		for (Direction side : CONNECTED.keySet()) {
			rotated = rotated.setValue(CONNECTED.get(rotation.rotate(side)), state.getValue(CONNECTED.get(side)));
		}
		return rotated;
	}

	@Override
	protected BlockState mirror(BlockState state, Mirror mirror) {
		BlockState mirrored = state;
		for (Direction side : CONNECTED.keySet()) {
			mirrored = mirrored.setValue(CONNECTED.get(mirror.mirror(side)), state.getValue(CONNECTED.get(side)));
		}
		return mirrored;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return this.shapes.get(state);
	}
}
