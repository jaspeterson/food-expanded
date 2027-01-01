package io.github.jaspeterson.pasturepantry.kitchen;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Grinds grain into flour. Turn it by hand, or tie an animal to it with a lead and let it walk in circles.
 */
public class MillstoneBlock extends MachineBlock {
	public MillstoneBlock(Properties properties) {
		super(properties, PrepRecipe.Tool.MILLSTONE, Block.column(16, 0, 12), ModSounds.MILLSTONE_TURN,
				() -> ModBlocks.MILLSTONE_ENTITY);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return createTickerHelper(type, ModBlocks.MILLSTONE_ENTITY,
				level.isClientSide() ? MillstoneBlockEntity::clientTick : MillstoneBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.is(Items.LEAD)) {
			return level.isClientSide() || MillstoneTether.tie(level, pos, player) ? InteractionResult.SUCCESS : InteractionResult.PASS;
		}
		return super.useItemOn(stack, state, level, pos, player, hand, hit);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!level.isClientSide()) {
			// Ties up any animal the player is leading.
			if (MillstoneTether.tie(level, pos, player)) {
				return InteractionResult.SUCCESS;
			}
			if (player.isSecondaryUseActive() && level.getBlockEntity(pos) instanceof MillstoneBlockEntity millstone
					&& millstone.isEmpty() && millstone.untie(player)) {
				return InteractionResult.SUCCESS;
			}
		}
		return super.useWithoutItem(state, level, pos, player, hit);
	}
}
