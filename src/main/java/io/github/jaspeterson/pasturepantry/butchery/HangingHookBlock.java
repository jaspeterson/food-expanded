package io.github.jaspeterson.pasturepantry.butchery;

import io.github.jaspeterson.pasturepantry.ModComponents;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.kitchen.PrepBlock;
import io.github.jaspeterson.pasturepantry.kitchen.PrepBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.PrepRecipe;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Hangs from a ceiling and holds one carcass, which is skinned with a knife. What is left stays on the hook. */
public class HangingHookBlock extends PrepBlock {
	private static final Layout LAYOUT = new Layout(1, 1, 0, 1, Use.GRAB);
	private static final int WOOL_FROM_FLEECE = 2;
	private static final VoxelShape HOOK = Block.column(6, 6, 16);
	/** Big enough to click whatever hangs on it. */
	private static final VoxelShape WITH_CARCASS = Block.column(12, 0, 16);

	public HangingHookBlock(Properties properties) {
		super(properties, LAYOUT, HOOK, "hanging_hook", PrepRecipe.Tool.HOOK);
	}

	@Override
	protected void finish(Level level, BlockPos pos, PrepBlockEntity hook, PrepRecipe recipe) {
		Holder<Item> fleece = hook.food().get(ModComponents.FLEECE);
		hook.setPile(0, recipe.result().create());
		for (ItemStack extra : recipe.createExtras()) {
			boolean wool = fleece != null && extra.is(ModItems.RAW_HIDE);
			popResourceFromFace(level, pos, Direction.DOWN, wool ? new ItemStack(fleece, WOOL_FROM_FLEECE) : extra);
		}
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return level.getBlockEntity(pos) instanceof PrepBlockEntity hook && !hook.food().isEmpty() ? WITH_CARCASS : HOOK;
	}

	@Override
	protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return HOOK;
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return canSupportCenter(level, pos.above(), Direction.DOWN);
	}

	@Override
	protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
			Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
		return direction == Direction.UP && !state.canSurvive(level, pos)
				? Blocks.AIR.defaultBlockState()
				: super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
	}
}
