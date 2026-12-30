package io.github.jaspeterson.pasturepantry.kitchen;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.LeadItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Grinds grain into flour. Turn it by hand, or tie an animal to it with a lead and let it walk in circles.
 *
 * <p>It is in the {@code minecraft:fences} block tag, which is what lets a lead be tied to it.
 */
public class MillstoneBlock extends MachineBlock {
	public MillstoneBlock(Properties properties) {
		super(properties, PrepRecipe.Tool.MILLSTONE, Block.column(16, 0, 12), ModSounds.MILLSTONE_TURN,
				() -> ModBlocks.MILLSTONE_ENTITY);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null
				: createTickerHelper(type, ModBlocks.MILLSTONE_ENTITY, MillstoneBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!level.isClientSide()) {
			// Ties up any animal the player is leading.
			InteractionResult tied = LeadItem.bindPlayerMobs(player, level, pos);
			if (tied.consumesAction()) {
				return tied;
			}
			if (player.isSecondaryUseActive() && level.getBlockEntity(pos) instanceof MillstoneBlockEntity millstone
					&& millstone.isEmpty() && millstone.untie(player)) {
				return InteractionResult.SUCCESS;
			}
		}
		return super.useWithoutItem(state, level, pos, player, hit);
	}
}
