package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.ItemTags;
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
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

/** Bakes over a wood fire. Stack logs in it, light them, and slide food onto the shelf above. */
public class BrickOvenBlock extends CookwareBlock {
	public static final int MAX_WOOD = 3;
	public static final BooleanProperty LIT = BlockStateProperties.LIT;
	public static final IntegerProperty WOOD = IntegerProperty.create("wood", 0, MAX_WOOD);

	public BrickOvenBlock(Properties properties) {
		super(properties, "brick_oven", Block.column(16, 0, 16));
		this.registerDefaultState(this.defaultBlockState().setValue(LIT, false).setValue(WOOD, 0));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new BrickOvenBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null
				: createTickerHelper(type, ModBlocks.BRICK_OVEN_ENTITY, BrickOvenBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		// Food that is done comes first, whatever is in hand.
		if (stack.isEmpty() || !(level.getBlockEntity(pos) instanceof BrickOvenBlockEntity oven) || oven.hasDone()) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}

		if (stack.is(ItemTags.LOGS_THAT_BURN)) {
			if (oven.wood() >= MAX_WOOD) {
				tell(level, player, "wood_full");
				return InteractionResult.CONSUME;
			}
			if (!level.isClientSide()) {
				oven.addWood(stack);
				stack.consume(1, player);
				ModSounds.play(level, pos, ModSounds.OVEN_ADD_WOOD);
			}
			return InteractionResult.SUCCESS;
		}

		if (stack.is(ItemTags.CREEPER_IGNITERS)) {
			if (oven.isLit() || oven.wood() == 0) {
				tell(level, player, oven.isLit() ? "lit" : "no_wood");
				return InteractionResult.CONSUME;
			}
			if (!level.isClientSide()) {
				oven.light();
				ModSounds.play(level, pos, ModSounds.OVEN_LIGHT);
				if (stack.isDamageableItem()) {
					stack.hurtAndBreak(1, player, hand);
				} else {
					stack.consume(1, player);
				}
			}
			return InteractionResult.SUCCESS;
		}

		Optional<TimedRecipe> recipe = TimedRecipe.Kind.BAKING.find(level, stack);
		if (recipe.isEmpty()) {
			return InteractionResult.PASS;
		}
		int room = oven.findRoom(0);
		if (room < 0) {
			tell(level, player, "full");
			return InteractionResult.CONSUME;
		}
		if (!level.isClientSide()) {
			oven.put(room, stack, recipe.get());
			stack.consume(1, player);
			ModSounds.play(level, pos, ModSounds.PUT);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof BrickOvenBlockEntity oven)) {
			return InteractionResult.PASS;
		}
		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}

		if (oven.hasDone()) {
			if (oven.hasGolden()) {
				tell(level, player, "golden");
				ModSounds.play(level, pos, ModSounds.PERFECT);
			}
			oven.takeDone().forEach(food -> {
				Discoveries.made(player, food);
				ServingBlock.giveTo(player, food);
			});
			ModSounds.play(level, pos, ModSounds.TAKE);
			return InteractionResult.SUCCESS;
		}
		if (player.isSecondaryUseActive()) {
			ItemStack taken = oven.takeRaw();
			if (!taken.isEmpty()) {
				ServingBlock.giveTo(player, taken);
				ModSounds.play(level, pos, ModSounds.TAKE);
				return InteractionResult.SUCCESS;
			}
		}
		tell(level, player, oven.wood() == 0 ? "no_wood" : !oven.isLit() ? "unlit" : oven.isEmpty() ? "empty" : "baking");
		return InteractionResult.SUCCESS;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(LIT, WOOD);
	}

	/** Full strength when something is done, and otherwise how much wood is left. */
	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return level.getBlockEntity(pos) instanceof BrickOvenBlockEntity oven && oven.hasDone() ? 15 : state.getValue(WOOD);
	}
}
