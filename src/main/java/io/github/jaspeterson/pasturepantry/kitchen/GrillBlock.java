package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** A grate over a fire. Four pieces of food cook on it at their own pace, and each is flipped by clicking it. */
public class GrillBlock extends CookwareBlock {
	public GrillBlock(Properties properties) {
		super(properties, "grill", Block.column(16, 0, 2));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new GrillBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null : createTickerHelper(type, ModBlocks.GRILL_ENTITY, GrillBlockEntity::serverTick);
	}

	private static int spotAt(BlockHitResult hit, BlockPos pos) {
		return (hit.getLocation().x - pos.getX() >= 0.5 ? 1 : 0) + (hit.getLocation().z - pos.getZ() >= 0.5 ? 2 : 0);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.isEmpty() || !(level.getBlockEntity(pos) instanceof GrillBlockEntity grill)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		// Food that is waiting comes first, whatever is in hand.
		int aimed = spotAt(hit, pos);
		if (grill.findUnflipped(aimed) >= 0 || grill.findDone(aimed) == aimed) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}

		Optional<CampfireCookingRecipe> recipe = GrillBlockEntity.recipe(level, stack);
		int room = grill.findRoom(aimed);
		if (recipe.isEmpty() || room < 0) {
			return grill.findDone(aimed) >= 0 ? InteractionResult.TRY_WITH_EMPTY_HAND
					: recipe.isEmpty() ? InteractionResult.PASS : InteractionResult.CONSUME;
		}
		if (!level.isClientSide()) {
			grill.put(room, stack, recipe.get());
			stack.consume(1, player);
			playSound(level, pos, SoundEvents.ITEM_FRAME_ADD_ITEM);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof GrillBlockEntity grill)) {
			return InteractionResult.PASS;
		}
		if (!(level instanceof ServerLevel server)) {
			return InteractionResult.SUCCESS;
		}

		int aimed = spotAt(hit, pos);
		if (player.isSecondaryUseActive()) {
			ItemStack taken = grill.takeRaw(aimed);
			if (!taken.isEmpty()) {
				ServingBlock.giveTo(player, taken);
				playSound(level, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM);
				return InteractionResult.SUCCESS;
			}
		}

		int done = grill.findDone(aimed);
		int unflipped = grill.findUnflipped(aimed);
		if (unflipped >= 0 && done != aimed) {
			boolean inTime = grill.flip(unflipped);
			playSound(level, pos, SoundEvents.ITEM_FRAME_ROTATE_ITEM);
			if (inTime) {
				grill.celebrate(server);
			}
			tell(level, player, inTime ? "in_time" : "flipped");
		} else if (done >= 0) {
			ServingBlock.giveTo(player, grill.take(done));
			playSound(level, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM);
		} else {
			tell(level, player, grill.isEmpty() ? "empty" : grill.isOverFire() ? "cooking" : "no_heat");
		}
		return InteractionResult.SUCCESS;
	}

	/** Half strength when something needs a flip, and full when something is ready. */
	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		if (!(level.getBlockEntity(pos) instanceof GrillBlockEntity grill)) {
			return 0;
		}
		return grill.findDone(0) >= 0 ? 15 : grill.findUnflipped(0) >= 0 ? 7 : 0;
	}
}
