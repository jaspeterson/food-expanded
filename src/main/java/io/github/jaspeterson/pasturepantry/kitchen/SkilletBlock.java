package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModRecipes;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Fries food over a fire. Food goes in by hand, and a click flips it once it is sizzling hard. Grease is optional, but
 * food only browns in a greased pan.
 */
public class SkilletBlock extends CookwareBlock {
	private static final int ROUNDS_WITH_FAT = 4;
	private static final int ROUNDS_WITH_RICH_FAT = 8;
	/** Whether the pan shines with fat, for the model. */
	public static final BooleanProperty GREASED = BooleanProperty.create("greased");

	public SkilletBlock(Properties properties) {
		super(properties, "skillet", Block.column(14, 0, 3));
		this.registerDefaultState(this.defaultBlockState().setValue(GREASED, false));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new SkilletBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null
				: createTickerHelper(type, ModBlocks.SKILLET_ENTITY, SkilletBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.isEmpty() || !(level.getBlockEntity(pos) instanceof SkilletBlockEntity pan)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}

		if (stack.is(ModTags.COOKING_FATS)) {
			if (!level.isClientSide()) {
				if (!pan.grease(stack, stack.is(ModTags.RICH_COOKING_FATS) ? ROUNDS_WITH_RICH_FAT : ROUNDS_WITH_FAT)) {
					tell(level, player, "already_greased");
					return InteractionResult.CONSUME;
				}
				ItemStackTemplate remainder = stack.getItem().getCraftingRemainder();
				stack.consume(1, player);
				if (remainder != null && !player.hasInfiniteMaterials()) {
					ServingBlock.giveTo(player, remainder.create());
				}
				ModSounds.play(level, pos, remainder == null ? ModSounds.SKILLET_BUTTER : ModSounds.SKILLET_POUR_OIL);
			}
			return InteractionResult.SUCCESS;
		}

		// Flipping and taking food work with anything in hand, since there is no time to put it away.
		SkilletBlockEntity.Stage stage = pan.stage();
		if (stage == SkilletBlockEntity.Stage.READY || stage == SkilletBlockEntity.Stage.NEEDS_FLIP) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}

		if (pan.accepts(stack)) {
			if (!level.isClientSide()) {
				pan.add(stack);
				stack.consume(1, player);
				ModSounds.play(level, pos, ModSounds.PUT);
			}
			return InteractionResult.SUCCESS;
		}
		if (CookwareRecipe.leadsSomewhere(level, ModRecipes.SKILLET, List.of(stack))) {
			tell(level, player, "no_room");
			return InteractionResult.CONSUME;
		}
		return InteractionResult.PASS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof SkilletBlockEntity pan)) {
			return InteractionResult.PASS;
		}
		if (!(level instanceof ServerLevel server)) {
			return InteractionResult.SUCCESS;
		}

		if (player.isSecondaryUseActive()) {
			ItemStack taken = pan.takeBack();
			if (!taken.isEmpty()) {
				ServingBlock.giveTo(player, taken);
				ModSounds.play(level, pos, ModSounds.TAKE);
				return InteractionResult.SUCCESS;
			}
		}

		switch (pan.stage()) {
			case EMPTY -> tell(level, player, "empty");
			case NEEDS_MORE -> tell(level, player, "needs_more");
			case NO_HEAT -> tell(level, player, "no_heat");
			case SIZZLING -> tell(level, player, "sizzling");
			case NEEDS_FLIP -> {
				boolean golden = pan.flip();
				ModSounds.play(level, pos, ModSounds.SKILLET_FLIP);
				if (golden) {
					pan.celebrate(server);
				}
				tell(level, player, golden ? "golden" : pan.isGreased() ? "flipped" : "flipped_dry");
			}
			case READY -> {
				Discoveries.made(player, pan.meal());
				ServingBlock.giveTo(player, pan.serve(pan.meal().getCount()));
				ModSounds.play(level, pos, ModSounds.TAKE);
			}
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(GREASED);
	}

	/** Half strength when the food needs a flip, and full when it is ready. */
	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		if (!(level.getBlockEntity(pos) instanceof SkilletBlockEntity pan)) {
			return 0;
		}
		return switch (pan.stage()) {
			case NEEDS_FLIP -> 7;
			case READY -> 15;
			default -> 0;
		};
	}
}
