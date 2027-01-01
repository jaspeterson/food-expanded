package io.github.jaspeterson.pasturepantry.kitchen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;

/** Pack it with vegetables by hand, and come back the next day. It closes by itself once a recipe is complete. */
public class FermentingCrockBlock extends CookwareBlock {
	public static final EnumProperty<Stage> STAGE = EnumProperty.create("stage", Stage.class);

	public enum Stage implements StringRepresentable {
		/** Empty, or waiting for more ingredients. */
		OPEN("open"),
		CLOSED("closed"),
		READY("ready");

		private final String name;

		Stage(String name) {
			this.name = name;
		}

		@Override
		public String getSerializedName() {
			return this.name;
		}
	}

	public FermentingCrockBlock(Properties properties) {
		super(properties, "fermenting_crock", Block.column(12, 0, 14));
		this.registerDefaultState(this.defaultBlockState().setValue(STAGE, Stage.OPEN));
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new FermentingCrockBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return level.isClientSide() ? null
				: createTickerHelper(type, ModBlocks.FERMENTING_CROCK_ENTITY, FermentingCrockBlockEntity::serverTick);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (stack.isEmpty() || !(level.getBlockEntity(pos) instanceof FermentingCrockBlockEntity crock)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		if (!crock.meal().isEmpty()) {
			if (crock.container().isEmpty() || !stack.is(crock.container().typeHolder())) {
				return InteractionResult.TRY_WITH_EMPTY_HAND;
			}
			if (!level.isClientSide()) {
				ItemStack serving = crock.serve(1);
				Discoveries.made(player, serving);
				player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, serving));
				ModSounds.play(level, pos, ModSounds.CROCK_TAKE);
			}
			return InteractionResult.SUCCESS;
		}
		if (!crock.accepts(stack)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		if (!level.isClientSide()) {
			crock.add(stack);
			stack.consume(1, player);
			ModSounds.play(level, pos, crock.isFermenting() ? ModSounds.CROCK_CLOSE : ModSounds.CROCK_PACK);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof FermentingCrockBlockEntity crock)) {
			return InteractionResult.PASS;
		}
		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}
		if (!crock.meal().isEmpty()) {
			if (crock.container().isEmpty()) {
				ItemStack serving = crock.serve(1);
				Discoveries.made(player, serving);
				ServingBlock.giveTo(player, serving);
				ModSounds.play(level, pos, ModSounds.CROCK_TAKE);
			} else {
				tell(level, player, "ready", crock.meal().getHoverName(), crock.meal().getCount(), crock.container().getHoverName());
			}
			return InteractionResult.SUCCESS;
		}
		ItemStack taken = player.isSecondaryUseActive() ? crock.takeBack() : ItemStack.EMPTY;
		if (!taken.isEmpty()) {
			ServingBlock.giveTo(player, taken);
			ModSounds.play(level, pos, ModSounds.CROCK_TAKE);
		} else if (crock.isFermenting()) {
			tell(level, player, "fermenting", FoodClock.describe(crock.timeLeft()));
		} else {
			tell(level, player, crock.ingredients().isEmpty() ? "empty" : "needs_more");
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(STAGE);
	}

	/** One for each serving left. */
	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return level.getBlockEntity(pos) instanceof FermentingCrockBlockEntity crock ? Math.min(15, crock.meal().getCount()) : 0;
	}
}
