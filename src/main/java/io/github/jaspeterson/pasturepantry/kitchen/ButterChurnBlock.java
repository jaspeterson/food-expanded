package io.github.jaspeterson.pasturepantry.kitchen;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

/** Turns milk into butter. It holds a few buckets, and shows whether there is milk or butter in it. */
public class ButterChurnBlock extends MachineBlock {
	/** Whether there is milk left to churn. {@link #FULL} says whether there is butter. */
	public static final BooleanProperty MILK = BooleanProperty.create("milk");

	public ButterChurnBlock(Properties properties) {
		super(properties, PrepRecipe.Tool.CHURN, Block.column(10, 0, 14), ModSounds.CHURN_STROKE, () -> ModBlocks.MACHINE_ENTITY);
		this.registerDefaultState(this.defaultBlockState().setValue(MILK, false));
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		InteractionResult result = super.useItemOn(stack, state, level, pos, player, hand, hit);
		if (result == InteractionResult.SUCCESS && level.getBlockEntity(pos) instanceof MachineBlockEntity churn) {
			tell(level, player, "holds", churn.inputCount(), MachineBlockEntity.CHURN_SIZE);
		}
		return result;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(MILK);
	}
}
