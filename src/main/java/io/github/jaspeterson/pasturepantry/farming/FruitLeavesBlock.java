package io.github.jaspeterson.pasturepantry.farming;

import java.util.Optional;
import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;

import io.github.jaspeterson.pasturepantry.ModSounds;

/**
 * Leaves of a fruit tree. Some of them bloom and then bear fruit, which is picked by hand. Shears take a cutting from
 * leaves in bloom.
 */
public class FruitLeavesBlock extends LeavesBlock {
	public static final IntegerProperty FRUIT = IntegerProperty.create("fruit", 0, 3);
	public static final int IN_BLOOM = 1;
	public static final int RIPE = 3;
	/** One in this many leaves bears fruit. */
	private static final int BEARING = 4;
	/** One in this many random ticks moves the fruit along, which is about seven minutes for each step. */
	private static final int GROWTH_CHANCE = 6;

	private final Supplier<Item> fruit;
	private final Supplier<Item> cutting;

	public FruitLeavesBlock(Properties properties, Supplier<Item> fruit, Supplier<Item> cutting) {
		super(Optional.empty(), properties);
		this.fruit = fruit;
		this.cutting = cutting;
		this.registerDefaultState(this.defaultBlockState().setValue(FRUIT, 0));
	}

	/** Whether leaves in this place bear fruit. It is always the same places, so a tree never fills up completely. */
	public static boolean bearsAt(BlockPos pos) {
		return Math.floorMod(Mth.getSeed(pos), BEARING) == 0;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FRUIT);
	}

	@Override
	protected boolean isRandomlyTicking(BlockState state) {
		return state.getValue(FRUIT) < RIPE || super.isRandomlyTicking(state);
	}

	@Override
	protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		super.randomTick(state, level, pos, random);
		int stage = state.getValue(FRUIT);
		if (!this.decaying(state) && stage < RIPE && (stage > 0 || bearsAt(pos)) && random.nextInt(GROWTH_CHANCE) == 0) {
			level.setBlock(pos, state.setValue(FRUIT, stage + 1), Block.UPDATE_CLIENTS);
		}
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (state.getValue(FRUIT) != IN_BLOOM || !stack.is(ConventionalItemTags.SHEAR_TOOLS)) {
			return super.useItemOn(stack, state, level, pos, player, hand, hit);
		}
		if (!level.isClientSide()) {
			popResourceFromFace(level, pos, hit.getDirection(), new ItemStack(this.cutting.get()));
			level.setBlock(pos, state.setValue(FRUIT, 0), Block.UPDATE_CLIENTS);
			stack.hurtAndBreak(1, player, hand.asEquipmentSlot());
			ModSounds.play(level, pos, ModSounds.TREE_CUT);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (state.getValue(FRUIT) != RIPE) {
			return InteractionResult.PASS;
		}
		if (!level.isClientSide()) {
			popResourceFromFace(level, pos, hit.getDirection(), new ItemStack(this.fruit.get(), 1 + level.getRandom().nextInt(2)));
			level.setBlock(pos, state.setValue(FRUIT, 0), Block.UPDATE_CLIENTS);
			ModSounds.play(level, pos, ModSounds.CROP_PICK);
		}
		return InteractionResult.SUCCESS;
	}
}
