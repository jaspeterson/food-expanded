package io.github.jaspeterson.pasturepantry.serving;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

/** Holds one drink of any kind. It is drunk straight from the mug, and the bottle it came in goes to whoever drinks it. */
public class MugBlock extends ServingBlock {
	public static final BooleanProperty FILLED = BooleanProperty.create("filled");
	private static final Layout LAYOUT = new Layout(1, 1, 1, 0.3F, Use.EAT);

	public MugBlock(Properties properties) {
		super(properties, LAYOUT, Block.column(6, 0, 7));
		this.registerDefaultState(this.defaultBlockState().setValue(FILLED, false));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FILLED);
	}

	private static boolean isDrink(ItemStack stack) {
		Consumable consumable = stack.get(DataComponents.CONSUMABLE);
		return consumable != null && consumable.animation() == ItemUseAnimation.DRINK;
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		return isDrink(stack) ? super.useItemOn(stack, state, level, pos, player, hand, hit) : InteractionResult.TRY_WITH_EMPTY_HAND;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		InteractionResult result = super.useWithoutItem(state, level, pos, player, hit);
		if (!level.isClientSide() && level.getBlockEntity(pos) instanceof ServingBlockEntity mug) {
			ItemStack left = mug.getPile(0);
			if (!left.isEmpty() && !isDrink(left)) {
				giveTo(player, mug.take(0, left.getCount()));
			}
		}
		return result;
	}
}
