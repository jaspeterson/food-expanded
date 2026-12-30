package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Where food is prepared by hand. Put a stack down, then cut it with a knife or knead it with empty hands. Only food
 * with a {@link PrepRecipe} goes on it, so other blocks and tableware can be placed on top as usual.
 */
public class KitchenCounterBlock extends ServingBlock {
	private static final PrepRecipe.Tool[] COUNTER_TOOLS = {PrepRecipe.Tool.KNIFE, PrepRecipe.Tool.HANDS};
	private static final Layout LAYOUT = new Layout(1, 64, 16, 0.6F, Use.GRAB);

	public KitchenCounterBlock(Properties properties) {
		super(properties, LAYOUT, Block.column(16, 0, 16));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new KitchenCounterBlockEntity(pos, state);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.isEmpty()) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		if (!(level.getBlockEntity(pos) instanceof KitchenCounterBlockEntity counter)) {
			return InteractionResult.PASS;
		}

		ItemStack food = counter.food();
		if (stack.is(ModTags.KNIVES)) {
			Optional<PrepRecipe> recipe = readyRecipe(level, food, PrepRecipe.Tool.KNIFE);
			if (recipe.isEmpty()) {
				return InteractionResult.PASS;
			}
			if (this.work(level, pos, counter, recipe.get())) {
				stack.hurtAndBreak(1, player, hand);
			}
			return InteractionResult.SUCCESS;
		}

		boolean sameFood = ItemStack.isSameItemSameComponents(food, stack);
		if (food.isEmpty() ? PrepRecipe.find(level, stack, COUNTER_TOOLS).isEmpty() : !sameFood) {
			return InteractionResult.PASS;
		}
		int moved = Math.min(stack.getCount(), food.isEmpty() ? stack.getMaxStackSize() : food.getMaxStackSize() - food.getCount());
		if (moved > 0 && !level.isClientSide()) {
			counter.setPile(0, stack.copyWithCount(food.getCount() + moved));
			stack.consume(moved, player);
			level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 0.7F, 1.0F);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof KitchenCounterBlockEntity counter) || counter.food().isEmpty()) {
			return InteractionResult.PASS;
		}
		Optional<PrepRecipe> recipe = readyRecipe(level, counter.food(), PrepRecipe.Tool.HANDS);
		if (recipe.isPresent() && !player.isSecondaryUseActive()) {
			this.work(level, pos, counter, recipe.get());
		} else if (!level.isClientSide()) {
			giveTo(player, counter.take(0, counter.food().getCount()));
			level.playSound(null, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 0.7F, 1.0F);
		}
		return InteractionResult.SUCCESS;
	}

	private static Optional<PrepRecipe> readyRecipe(Level level, ItemStack food, PrepRecipe.Tool tool) {
		return PrepRecipe.find(level, food, tool).filter(recipe -> food.getCount() >= recipe.count());
	}

	/** One chop or knead. Returns whether it finished a piece. */
	private boolean work(Level level, BlockPos pos, KitchenCounterBlockEntity counter, PrepRecipe recipe) {
		if (!(level instanceof ServerLevel server)) {
			return false;
		}
		ItemStack food = counter.food();
		server.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromStack(food)),
				pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 6, 0.15, 0.05, 0.15, 0.05);
		float pitch = 0.9F + level.getRandom().nextFloat() * 0.3F;
		if (recipe.tool() == PrepRecipe.Tool.KNIFE) {
			level.playSound(null, pos, SoundEvents.PUMPKIN_CARVE, SoundSource.BLOCKS, 0.7F, pitch + 0.3F);
		} else {
			level.playSound(null, pos, SoundEvents.HONEY_BLOCK_SLIDE, SoundSource.BLOCKS, 0.7F, pitch);
		}

		if (!counter.work(recipe.clicks())) {
			return false;
		}
		ItemStack result = recipe.assemble(new SingleRecipeInput(food));
		counter.take(0, recipe.count());
		popResourceFromFace(level, pos, Direction.UP, result);
		return true;
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return true;
	}
}
