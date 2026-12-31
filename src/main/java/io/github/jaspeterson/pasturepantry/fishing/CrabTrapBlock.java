package io.github.jaspeterson.pasturepantry.fishing;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.kitchen.CookwareBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;

/** Sits in the water with bait inside. Come back later to see what crawled in. */
public class CrabTrapBlock extends CookwareBlock implements SimpleWaterloggedBlock {
	public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	public static final EnumProperty<Contents> CONTENTS = EnumProperty.create("contents", Contents.class);

	/** What can be seen inside. */
	public enum Contents implements StringRepresentable {
		EMPTY("empty"), BAIT("bait"), CATCH("catch");

		private final String name;

		Contents(String name) {
			this.name = name;
		}

		@Override
		public String getSerializedName() {
			return name;
		}
	}

	public CrabTrapBlock(Properties properties) {
		super(properties, "crab_trap", Block.column(14, 0, 10));
		registerDefaultState(defaultBlockState().setValue(WATERLOGGED, false).setValue(CONTENTS, Contents.EMPTY));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new CrabTrapBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null : createTickerHelper(type, ModBlocks.CRAB_TRAP_ENTITY, CrabTrapBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (!stack.is(ModTags.CRAB_TRAP_BAIT) || !(level.getBlockEntity(pos) instanceof CrabTrapBlockEntity trap)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		String problem = !trap.isInWater() ? "dry" : !trap.isInGoodWater() ? "wrong_water" : !trap.hasRoomFor(stack) ? "full" : null;
		if (problem != null) {
			tell(level, player, problem);
			return InteractionResult.CONSUME;
		}
		if (!level.isClientSide()) {
			trap.addBait(stack);
			stack.consume(1, player);
			ModSounds.play(level, pos, ModSounds.CRAB_TRAP_BAIT);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof CrabTrapBlockEntity trap)) {
			return InteractionResult.PASS;
		}
		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}
		if (trap.hasCatch()) {
			trap.takeCatch().forEach(caught -> ServingBlock.giveTo(player, caught));
			ModSounds.play(level, pos, ModSounds.CRAB_TRAP_TAKE);
		} else if (!trap.bait().isEmpty() && player.isSecondaryUseActive()) {
			ServingBlock.giveTo(player, trap.takeBait());
			ModSounds.play(level, pos, ModSounds.TAKE);
		} else {
			tell(level, player, !trap.isInWater() ? "dry" : !trap.isInGoodWater() ? "wrong_water" : trap.bait().isEmpty() ? "empty" : "waiting");
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return level.getBlockEntity(pos) instanceof CrabTrapBlockEntity trap ? trap.catches() * 15 / CrabTrapBlockEntity.SIZE : 0;
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return super.getStateForPlacement(context).setValue(WATERLOGGED, context.getLevel().getFluidState(context.getClickedPos()).is(Fluids.WATER));
	}

	@Override
	protected FluidState getFluidState(BlockState state) {
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource() : super.getFluidState(state);
	}

	@Override
	protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
			Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
		if (state.getValue(WATERLOGGED)) {
			ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		}
		return super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(WATERLOGGED, CONTENTS);
	}
}
