package io.github.jaspeterson.pasturepantry.farming;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import io.github.jaspeterson.pasturepantry.ModSounds;

/** Keeps the farmland around it wet while it touches water. A redstone signal turns it off. */
public class SprinklerBlock extends Block {
	public static final BooleanProperty SPRAYING = BooleanProperty.create("spraying");
	/** Twice as far as farmland can reach for water by itself. */
	public static final int RANGE = 8;
	private static final int DEPTH = 3;
	private static final int INTERVAL = 40;
	private static final VoxelShape SHAPE = Block.column(8, 0, 12);

	public SprinklerBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(SPRAYING, false));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(SPRAYING);
	}

	@Override
	protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
		if (!oldState.is(this)) {
			level.scheduleTick(pos, this, 1);
		}
	}

	@Override
	protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		boolean spraying = !level.hasNeighborSignal(pos) && touchesWater(level, pos);
		if (spraying != state.getValue(SPRAYING)) {
			level.setBlockAndUpdate(pos, state.setValue(SPRAYING, spraying));
		}
		if (spraying) {
			water(level, pos);
			ModSounds.play(level, pos, ModSounds.SPRINKLER_SPRAY);
		}
		level.scheduleTick(pos, this, INTERVAL);
	}

	private static boolean touchesWater(LevelReader level, BlockPos pos) {
		for (Direction direction : Direction.values()) {
			if (direction != Direction.UP && level.getFluidState(pos.relative(direction)).is(FluidTags.WATER)) {
				return true;
			}
		}
		return false;
	}

	private static void water(ServerLevel level, BlockPos pos) {
		for (BlockPos soil : BlockPos.betweenClosed(pos.offset(-RANGE, -DEPTH, -RANGE), pos.offset(RANGE, 0, RANGE))) {
			if (level.isLoaded(soil)) {
				BlockState state = level.getBlockState(soil);
				if (state.getBlock() instanceof FarmlandBlock && state.getValue(FarmlandBlock.MOISTURE) < FarmlandBlock.MAX_MOISTURE) {
					level.setBlock(soil, state.setValue(FarmlandBlock.MOISTURE, FarmlandBlock.MAX_MOISTURE), Block.UPDATE_CLIENTS);
				}
			}
		}
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
		if (!state.getValue(SPRAYING)) {
			return;
		}
		for (int i = 0; i < 12; i++) {
			double angle = random.nextDouble() * Mth.TWO_PI;
			double distance = Math.sqrt(random.nextDouble()) * RANGE * 0.6;
			level.addParticle(ParticleTypes.FALLING_WATER, pos.getX() + 0.5 + Math.cos(angle) * distance,
					pos.getY() + 1.6 - distance / RANGE, pos.getZ() + 0.5 + Math.sin(angle) * distance, 0, 0, 0);
		}
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}
}
