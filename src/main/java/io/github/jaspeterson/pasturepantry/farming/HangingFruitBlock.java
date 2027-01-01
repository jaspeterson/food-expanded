package io.github.jaspeterson.pasturepantry.farming;

import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;

import io.github.jaspeterson.pasturepantry.ModSounds;

/**
 * Hangs from the leaves of a fruit tree, first as a blossom and then as fruit, which is picked by hand. Shears take a
 * cutting from a blossom.
 */
public class HangingFruitBlock extends Block {
	public static final IntegerProperty AGE = IntegerProperty.create("age", 0, 2);
	public static final int BLOSSOM = 0;
	public static final int RIPE = 2;
	/** One in this many random ticks moves the fruit along, which is about a quarter of an hour for each step. */
	private static final int GROWTH_CHANCE = 12;
	private static final VoxelShape SHAPE = Block.column(8, 6, 16);

	private final Supplier<Block> leaves;
	private final Supplier<Item> fruit;
	private final Supplier<Item> cutting;

	public HangingFruitBlock(Properties properties, Supplier<Block> leaves, Supplier<Item> fruit, Supplier<Item> cutting) {
		super(properties);
		this.leaves = leaves;
		this.fruit = fruit;
		this.cutting = cutting;
		this.registerDefaultState(this.stateDefinition.any().setValue(AGE, BLOSSOM));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(AGE);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return level.getBlockState(pos.above()).is(this.leaves.get());
	}

	@Override
	protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
			Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
		return direction == Direction.UP && !state.canSurvive(level, pos) ? Blocks.AIR.defaultBlockState()
				: super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
	}

	@Override
	protected boolean isRandomlyTicking(BlockState state) {
		return state.getValue(AGE) < RIPE;
	}

	@Override
	protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		if (state.getValue(AGE) < RIPE && random.nextInt(GROWTH_CHANCE) == 0) {
			level.setBlock(pos, state.setValue(AGE, state.getValue(AGE) + 1), Block.UPDATE_CLIENTS);
		}
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (state.getValue(AGE) != BLOSSOM || !stack.is(ConventionalItemTags.SHEAR_TOOLS)) {
			return super.useItemOn(stack, state, level, pos, player, hand, hit);
		}
		if (!level.isClientSide()) {
			level.removeBlock(pos, false);
			popResource(level, pos, new ItemStack(this.cutting.get()));
			stack.hurtAndBreak(1, player, hand.asEquipmentSlot());
			ModSounds.play(level, pos, ModSounds.TREE_CUT);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (state.getValue(AGE) != RIPE) {
			return InteractionResult.PASS;
		}
		if (!level.isClientSide()) {
			level.removeBlock(pos, false);
			popResource(level, pos, new ItemStack(this.fruit.get(), 1 + level.getRandom().nextInt(2)));
			ModSounds.play(level, pos, ModSounds.CROP_PICK);
		}
		return InteractionResult.SUCCESS;
	}
}
