package io.github.jaspeterson.pasturepantry.farming;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import io.github.jaspeterson.pasturepantry.ModSounds;

/**
 * Keeps the farmland around it wet while it touches water. A redstone signal turns it off. Placing or clicking one marks
 * the edge of the square that it waters, and so does holding one and looking at where it could go.
 */
public class SprinklerBlock extends Block {
	public static final BooleanProperty SPRAYING = BooleanProperty.create("spraying");
	/** Twice as far as farmland can reach for water by itself. */
	public static final int RANGE = 8;
	private static final int DEPTH = 3;
	private static final int INTERVAL = 40;
	private static final ParticleOptions EDGE = new DustParticleOptions(0x4FA8E0, 1.6F);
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
		for (int i = 0; i < 24; i++) {
			double angle = random.nextDouble() * Mth.TWO_PI;
			double distance = Math.sqrt(random.nextDouble()) * RANGE;
			level.addParticle(ParticleTypes.FALLING_WATER, pos.getX() + 0.5 + Math.cos(angle) * distance,
					pos.getY() + 1.6 - 0.8 * distance / RANGE, pos.getZ() + 0.5 + Math.sin(angle) * distance, 0, 0, 0);
		}
	}

	@Override
	public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
		super.setPlacedBy(level, pos, state, placer, stack);
		if (level.isClientSide()) {
			markEdge(level, pos);
		}
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (level.isClientSide()) {
			markEdge(level, pos);
		}
		return InteractionResult.SUCCESS;
	}

	/** Marks the edge of what a sprinkler here waters, with one dot on the ground for each block. For the client. */
	public static void markEdge(Level level, BlockPos pos) {
		for (int along = -RANGE; along <= RANGE; along++) {
			mark(level, pos.offset(along, 0, -RANGE), 0.5, 0.05);
			mark(level, pos.offset(along, 0, RANGE), 0.5, 0.95);
			mark(level, pos.offset(-RANGE, 0, along), 0.05, 0.5);
			mark(level, pos.offset(RANGE, 0, along), 0.95, 0.5);
		}
	}

	private static void mark(Level level, BlockPos edge, double x, double z) {
		double height = edge.getY();
		for (int depth = -1; depth <= DEPTH; depth++) {
			BlockPos ground = edge.below(depth);
			VoxelShape shape = level.getBlockState(ground).getCollisionShape(level, ground);
			if (!shape.isEmpty()) {
				height = ground.getY() + shape.max(Direction.Axis.Y);
				break;
			}
		}
		level.addParticle(EDGE, edge.getX() + x, height + 0.15, edge.getZ() + z, 0, 0, 0);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}
}
