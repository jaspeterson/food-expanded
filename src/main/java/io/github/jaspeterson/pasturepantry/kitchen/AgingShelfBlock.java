package io.github.jaspeterson.pasturepantry.kitchen;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** An open rack where cheese ages. Shelves can be stacked, and only take food that ages. */
public class AgingShelfBlock extends ServingBlock {
	private static final Layout LAYOUT = new Layout(4, 1, 2, 0.42F, Use.GRAB);
	/** A board, and four posts that hold up whatever is above. */
	private static final VoxelShape SHAPE = Shapes.or(Block.box(0, 0, 0, 16, 2, 16), Block.box(0, 2, 0, 2, 16, 2),
			Block.box(14, 2, 0, 16, 16, 2), Block.box(0, 2, 14, 2, 16, 16), Block.box(14, 2, 14, 16, 16, 16));

	public AgingShelfBlock(Properties properties) {
		super(properties, LAYOUT, SHAPE);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new AgingShelfBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null
				: createTickerHelper(type, ModBlocks.AGING_SHELF_ENTITY, AgingShelfBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.isEmpty() || TimedRecipe.Kind.AGING.find(level, stack).isPresent()) {
			return super.useItemOn(stack, state, level, pos, player, hand, hit);
		}
		if (!stack.has(DataComponents.FOOD) && !stack.is(ModTags.CHEESE)) {
			return InteractionResult.PASS;
		}
		tell(level, player, Component.translatable("message.pasture_pantry.aging_shelf.does_not_age"));
		return InteractionResult.CONSUME;
	}

	/** Takes food that is done. What is still aging only comes off while sneaking, and otherwise says how long it takes. */
	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (level.getBlockEntity(pos) instanceof AgingShelfBlockEntity shelf) {
			int pile = shelf.findFilled(this.pileAt(hit, pos));
			if (pile >= 0 && shelf.timeLeft(pile).isEmpty()) {
				Discoveries.made(player, shelf.getPile(pile));
			} else if (pile >= 0 && !player.isSecondaryUseActive()) {
				tell(level, player, Component.translatable("message.pasture_pantry.aging_shelf.aging",
						FoodClock.describe(shelf.timeLeft(pile).getAsLong())));
				return InteractionResult.SUCCESS;
			}
		}
		return super.useWithoutItem(state, level, pos, player, hit);
	}

	private static void tell(Level level, Player player, Component message) {
		if (!level.isClientSide()) {
			player.sendOverlayMessage(message);
		}
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return true;
	}
}
