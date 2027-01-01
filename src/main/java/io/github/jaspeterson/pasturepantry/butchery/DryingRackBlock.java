package io.github.jaspeterson.pasturepantry.butchery;

import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.kitchen.CookwareBlock;
import io.github.jaspeterson.pasturepantry.kitchen.FoodClock;
import io.github.jaspeterson.pasturepantry.kitchen.SpotCookingBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.TimedRecipe;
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
import net.minecraft.world.phys.BlockHitResult;

/** Four things hang here to dry. Above a campfire, it also smokes meat. */
public class DryingRackBlock extends CookwareBlock {
	public DryingRackBlock(Properties properties) {
		super(properties, "drying_rack", Block.column(16, 0, 16));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new DryingRackBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null
				: createTickerHelper(type, ModBlocks.DRYING_RACK_ENTITY, DryingRackBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.isEmpty() || !(level.getBlockEntity(pos) instanceof DryingRackBlockEntity rack)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		int aimed = SpotCookingBlockEntity.spotAt(hit, pos);
		if (rack.isDone(aimed)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		Optional<TimedRecipe> recipe = DryingRackBlockEntity.recipe(level, stack);
		if (recipe.isEmpty()) {
			return InteractionResult.PASS;
		}
		int room = rack.findRoom(aimed);
		if (room < 0) {
			tell(level, player, "full");
			return InteractionResult.CONSUME;
		}
		if (!level.isClientSide()) {
			rack.put(room, stack, recipe.get());
			stack.consume(1, player);
			ModSounds.play(level, pos, ModSounds.PUT);
			this.report(level, player, rack, room);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof DryingRackBlockEntity rack)) {
			return InteractionResult.PASS;
		}
		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}
		int aimed = SpotCookingBlockEntity.spotAt(hit, pos);
		boolean done = rack.isDone(aimed);
		ItemStack taken = done ? rack.take(aimed) : player.isSecondaryUseActive() ? rack.takeRaw(aimed) : ItemStack.EMPTY;
		if (taken.isEmpty()) {
			this.report(level, player, rack, aimed);
		} else {
			if (done) {
				Discoveries.made(player, taken);
			}
			ServingBlock.giveTo(player, taken);
			ModSounds.play(level, pos, ModSounds.TAKE);
		}
		return InteractionResult.SUCCESS;
	}

	/** Says what is going on in a spot, and how long it will be. */
	private void report(Level level, Player player, DryingRackBlockEntity rack, int spot) {
		if (rack.isEmpty()) {
			tell(level, player, "empty");
		} else if (!rack.hasFood(spot)) {
			tell(level, player, "nothing_here");
		} else if (rack.isWaitingForSmoke(spot)) {
			tell(level, player, "no_smoke");
		} else {
			tell(level, player, "drying", FoodClock.describe(rack.timeLeft(spot)));
		}
	}

	/** Full strength when something is done. */
	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return level.getBlockEntity(pos) instanceof DryingRackBlockEntity rack && rack.hasDone() ? 15 : 0;
	}
}
