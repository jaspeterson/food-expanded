package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.Arrays;
import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Where food is prepared by hand, such as a kitchen counter. Put a stack down, then use the right tool on it. Only food
 * with a {@link PrepRecipe} goes on it, so other blocks and tableware can be placed on top as usual.
 */
public class PrepBlock extends ServingBlock {
	/** A full block with one stack on top. */
	private static final Layout SURFACE = new Layout(1, 64, 16, 0.6F, Use.GRAB);

	private final String name;
	private final PrepRecipe.Tool[] tools;

	/** @param name used in its message keys, as in {@code message.pasture_pantry.<name>.put} */
	public PrepBlock(Properties properties, String name, PrepRecipe.Tool... tools) {
		this(properties, SURFACE, Block.column(16, 0, 16), name, tools);
	}

	protected PrepBlock(Properties properties, Layout layout, VoxelShape shape, String name, PrepRecipe.Tool... tools) {
		super(properties, layout, shape);
		this.name = name;
		this.tools = tools;
	}

	/** Says what to do next above the hotbar. Only butchery needs it, since it takes more than one block. */
	private void hint(Level level, Player player, String message) {
		if (!level.isClientSide() && (this.uses(PrepRecipe.Tool.CLEAVER) || this.uses(PrepRecipe.Tool.HOOK))) {
			player.sendOverlayMessage(Component.translatable("message.pasture_pantry." + this.name + "." + message));
		}
	}

	private boolean uses(PrepRecipe.Tool tool) {
		return Arrays.asList(this.tools).contains(tool);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new PrepBlockEntity(pos, state);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.isEmpty()) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		if (!(level.getBlockEntity(pos) instanceof PrepBlockEntity counter)) {
			return InteractionResult.PASS;
		}

		ItemStack food = counter.food();
		for (PrepRecipe.Tool tool : this.tools) {
			if (tool.isHeldAs(stack)) {
				Optional<PrepRecipe> recipe = readyRecipe(level, food, tool);
				if (recipe.isEmpty()) {
					return InteractionResult.PASS;
				}
				if (this.work(level, pos, counter, recipe.get(), player)) {
					stack.hurtAndBreak(1, player, hand);
					this.hint(level, player, "done");
				}
				return InteractionResult.SUCCESS;
			}
		}

		boolean sameFood = ItemStack.isSameItemSameComponents(food, stack);
		if (food.isEmpty() ? PrepRecipe.find(level, stack, this.tools).isEmpty() : !sameFood) {
			if (this.uses(PrepRecipe.Tool.CLEAVER) && PrepRecipe.find(level, stack, PrepRecipe.Tool.HOOK).isPresent()) {
				this.hint(level, player, "skin_first");
				return InteractionResult.CONSUME;
			}
			return InteractionResult.PASS;
		}
		int most = Math.min(this.layout().pileSize(), stack.getMaxStackSize());
		int moved = Math.min(stack.getCount(), most - food.getCount());
		if (moved > 0 && !level.isClientSide()) {
			counter.setPile(0, stack.copyWithCount(food.getCount() + moved));
			stack.consume(moved, player);
			ModSounds.play(level, pos, this.uses(PrepRecipe.Tool.HOOK) ? ModSounds.HOOK_HANG : ModSounds.PUT);
			this.hint(level, player, "put");
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof PrepBlockEntity counter) || counter.food().isEmpty()) {
			return InteractionResult.PASS;
		}
		Optional<PrepRecipe> recipe = readyRecipe(level, counter.food(), PrepRecipe.Tool.HANDS);
		if (recipe.isPresent() && !player.isSecondaryUseActive()) {
			this.work(level, pos, counter, recipe.get(), player);
		} else if (!level.isClientSide()) {
			giveTo(player, counter.take(0, counter.food().getCount()));
			ModSounds.play(level, pos, ModSounds.TAKE);
		}
		return InteractionResult.SUCCESS;
	}

	private static Optional<PrepRecipe> readyRecipe(Level level, ItemStack food, PrepRecipe.Tool tool) {
		return PrepRecipe.find(level, food, tool).filter(recipe -> food.getCount() >= recipe.count());
	}

	/** One chop or knead. Returns whether it finished a piece. */
	private boolean work(Level level, BlockPos pos, PrepBlockEntity counter, PrepRecipe recipe, Player player) {
		if (!(level instanceof ServerLevel server)) {
			return false;
		}
		ItemStack food = counter.food();
		server.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromStack(food)),
				pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 6, 0.15, 0.05, 0.15, 0.05);
		ModSounds.play(level, pos, switch (recipe.tool()) {
			case HOOK -> ModSounds.HOOK_SKIN;
			case CLEAVER -> ModSounds.BUTCHER_CHOP;
			case HANDS -> ModSounds.COUNTER_KNEAD;
			default -> ModSounds.COUNTER_CUT;
		});

		if (!counter.work(recipe.clicks())) {
			return false;
		}
		this.finish(level, pos, counter, recipe);
		Discoveries.made(player, recipe.result().create());
		return true;
	}

	/** Swaps a finished piece for what it makes. */
	protected void finish(Level level, BlockPos pos, PrepBlockEntity counter, PrepRecipe recipe) {
		counter.take(0, recipe.count());
		popResourceFromFace(level, pos, Direction.UP, recipe.result().create());
		recipe.createExtras().forEach(extra -> popResourceFromFace(level, pos, Direction.UP, extra));
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return true;
	}
}
