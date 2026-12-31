package io.github.jaspeterson.pasturepantry.care;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.kitchen.CookwareBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

/** Filled with feed, which the animals around it come to eat. */
public class TroughBlock extends CookwareBlock {
	/** How full it looks. */
	public static final IntegerProperty FILL = IntegerProperty.create("fill", 0, 3);

	public TroughBlock(Properties properties) {
		super(properties, "trough", Block.column(16, 10, 0, 9));
		registerDefaultState(defaultBlockState().setValue(FILL, 0));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new TroughBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null : createTickerHelper(type, ModBlocks.TROUGH_ENTITY, TroughBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (!stack.is(ModTags.TROUGH_FEED) || !(level.getBlockEntity(pos) instanceof TroughBlockEntity trough)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		int added = trough.roomFor(stack);
		if (added == 0) {
			tell(level, player, "full");
			return InteractionResult.CONSUME;
		}
		if (!level.isClientSide()) {
			trough.add(stack, added);
			stack.consume(added, player);
			ModSounds.play(level, pos, ModSounds.TROUGH_FILL);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof TroughBlockEntity trough)) {
			return InteractionResult.PASS;
		}
		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}
		if (trough.feed().isEmpty()) {
			tell(level, player, "empty");
		} else if (player.isSecondaryUseActive()) {
			ServingBlock.giveTo(player, trough.takeAll());
			ModSounds.play(level, pos, ModSounds.TAKE);
		} else {
			tell(level, player, "holds", trough.feed().getCount(), trough.feed().getHoverName());
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return level.getBlockEntity(pos) instanceof TroughBlockEntity trough && !trough.feed().isEmpty()
				? 1 + trough.feed().getCount() * 14 / TroughBlockEntity.SIZE : 0;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FILL);
	}
}
