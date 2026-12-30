package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Cooks over a fire, with no menu. Ingredients go in by hand, an empty hand stirs, and a bowl serves. Using it with
 * an empty hand at any other time says what it needs.
 */
public class StockpotBlock extends BaseEntityBlock {
	public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
	/** Whether there is anything in it, for the model. */
	public static final BooleanProperty FILLED = BooleanProperty.create("filled");
	private static final VoxelShape SHAPE = Block.column(14, 0, 10);

	public StockpotBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(FILLED, false));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new StockpotBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null
				: createTickerHelper(type, ModBlocks.STOCKPOT_ENTITY, StockpotBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.isEmpty() || !(level.getBlockEntity(pos) instanceof StockpotBlockEntity pot)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}

		if (!pot.meal().isEmpty()) {
			if (pot.container().isEmpty() || !stack.is(pot.container().typeHolder())) {
				return InteractionResult.TRY_WITH_EMPTY_HAND;
			}
			if (!level.isClientSide()) {
				player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, pot.serve()));
				playSound(level, pos, SoundEvents.BOTTLE_FILL);
			}
			return InteractionResult.SUCCESS;
		}

		if (pot.accepts(stack)) {
			if (!level.isClientSide()) {
				pot.add(stack);
				stack.consume(1, player);
				playSound(level, pos, SoundEvents.GENERIC_SPLASH);
			}
			return InteractionResult.SUCCESS;
		}
		if (StockpotRecipe.leadsSomewhere(level, List.of(stack))) {
			// It is food for some other dish. Saying so is more useful than placing or eating it.
			tell(level, player, "wrong_ingredient");
			return InteractionResult.CONSUME;
		}
		return InteractionResult.PASS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof StockpotBlockEntity pot)) {
			return InteractionResult.PASS;
		}
		if (!(level instanceof ServerLevel server)) {
			return InteractionResult.SUCCESS;
		}

		if (player.isSecondaryUseActive()) {
			ItemStack taken = pot.takeBack();
			if (!taken.isEmpty()) {
				ServingBlock.giveTo(player, taken);
				playSound(level, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM);
				return InteractionResult.SUCCESS;
			}
		}

		switch (pot.stage()) {
			case EMPTY -> tell(level, player, "empty");
			case NEEDS_MORE -> tell(level, player, "needs_more");
			case NO_HEAT -> tell(level, player, "no_heat");
			case SIMMERING -> tell(level, player, "simmering");
			case NEEDS_STIR -> {
				boolean inTime = pot.stir();
				playSound(level, pos, SoundEvents.GENERIC_SPLASH);
				if (inTime) {
					pot.particles(server, ParticleTypes.HAPPY_VILLAGER, 6);
				}
				tell(level, player, inTime ? "stirred_in_time" : "stirred");
			}
			case READY -> {
				if (pot.container().isEmpty()) {
					ServingBlock.giveTo(player, pot.serve());
					playSound(level, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM);
				} else {
					player.sendOverlayMessage(Component.translatable("message.pasture_pantry.stockpot.ready",
							pot.meal().getHoverName(), pot.meal().getCount(), pot.container().getHoverName()));
				}
			}
		}
		return InteractionResult.SUCCESS;
	}

	private static void tell(Level level, Player player, String message) {
		if (!level.isClientSide()) {
			player.sendOverlayMessage(Component.translatable("message.pasture_pantry.stockpot." + message));
		}
	}

	private static void playSound(Level level, BlockPos pos, SoundEvent sound) {
		level.playSound(null, pos, sound, SoundSource.BLOCKS, 0.5F, 1.1F);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, FILLED);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	protected boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	/** One for each serving left. */
	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return level.getBlockEntity(pos) instanceof StockpotBlockEntity pot ? Math.min(15, pot.meal().getCount()) : 0;
	}
}
