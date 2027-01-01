package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModRecipes;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Cooks over a fire, with no menu. Ingredients go in by hand, an empty hand stirs, and a bowl serves. Using it with
 * an empty hand at any other time says what it needs.
 */
public class StockpotBlock extends CookwareBlock {
	/** Whether there is anything in it, for the model. */
	public static final BooleanProperty FILLED = BooleanProperty.create("filled");

	public StockpotBlock(Properties properties) {
		super(properties, "stockpot", Block.column(14, 0, 10));
		this.registerDefaultState(this.defaultBlockState().setValue(FILLED, false));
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
				ItemStack serving = pot.serve(1);
				Discoveries.made(player, serving);
				player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, serving));
				ModSounds.play(level, pos, ModSounds.STOCKPOT_SERVE);
			}
			return InteractionResult.SUCCESS;
		}

		if (pot.accepts(stack)) {
			if (!level.isClientSide()) {
				pot.add(stack);
				stack.consume(1, player);
				ModSounds.play(level, pos, ModSounds.STOCKPOT_ADD);
			}
			return InteractionResult.SUCCESS;
		}
		if (CookwareRecipe.leadsSomewhere(level, ModRecipes.STOCKPOT, List.of(stack))) {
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
				ModSounds.play(level, pos, ModSounds.TAKE);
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
				ModSounds.play(level, pos, ModSounds.STOCKPOT_STIR);
				if (inTime) {
					pot.celebrate(server);
				}
				tell(level, player, inTime ? "stirred_in_time" : "stirred");
			}
			case READY -> {
				if (pot.container().isEmpty()) {
					ItemStack serving = pot.serve(1);
					Discoveries.made(player, serving);
					ServingBlock.giveTo(player, serving);
					ModSounds.play(level, pos, ModSounds.TAKE);
				} else {
					tell(level, player, "ready", pot.meal().getHoverName(), pot.meal().getCount(), pot.container().getHoverName());
				}
			}
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FILLED);
	}

	/** One for each serving left. */
	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return level.getBlockEntity(pos) instanceof StockpotBlockEntity pot ? Math.min(15, pot.meal().getCount()) : 0;
	}
}
