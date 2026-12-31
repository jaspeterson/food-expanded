package io.github.jaspeterson.pasturepantry.care;

import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.kitchen.CookwareBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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

/** Birds come here to lay their eggs, instead of leaving them all over the farm. */
public class NestBoxBlock extends CookwareBlock {
	/** How many eggs can be seen. */
	public static final IntegerProperty EGGS = IntegerProperty.create("eggs", 0, 3);

	public NestBoxBlock(Properties properties) {
		super(properties, "nest_box", Block.column(14, 0, 6));
		registerDefaultState(defaultBlockState().setValue(EGGS, 0));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new NestBoxBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null : createTickerHelper(type, ModBlocks.NEST_BOX_ENTITY, NestBoxBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof NestBoxBlockEntity nest)) {
			return InteractionResult.PASS;
		}
		if (!level.isClientSide()) {
			List<ItemStack> eggs = nest.takeEggs();
			if (eggs.isEmpty()) {
				tell(level, player, "empty");
			} else {
				eggs.forEach(egg -> ServingBlock.giveTo(player, egg));
				ModSounds.play(level, pos, ModSounds.NEST_BOX_TAKE);
			}
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return level.getBlockEntity(pos) instanceof NestBoxBlockEntity nest ? nest.count() * 15 / NestBoxBlockEntity.SIZE : 0;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(EGGS);
	}
}
