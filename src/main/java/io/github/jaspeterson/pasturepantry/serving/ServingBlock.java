package io.github.jaspeterson.pasturepantry.serving;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Tableware that holds nearly any item in one or more piles.
 *
 * <p>Using an item on it adds one. Using it with nothing to add either eats from it (a {@link Use#EAT} plate)
 * or takes one serving into the inventory (a {@link Use#GRAB} dish). Sneaking with empty hands takes a whole pile.
 */
public class ServingBlock extends BaseEntityBlock {
	public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;

	public enum Use {
		EAT, GRAB
	}

	/**
	 * @param piles      how many different things it holds: 1, or 4 in a two by two layout
	 * @param pileSize   the most of one thing in a pile
	 * @param surface    height in pixels that food rests on
	 * @param foodScale  size of the food compared to a full block
	 */
	public record Layout(int piles, int pileSize, float surface, float foodScale, Use use) {
		public Layout {
			if (piles != 1 && piles != 4) {
				throw new IllegalArgumentException("Tableware holds 1 or 4 piles, not " + piles);
			}
		}

		/** The pile nearest to a point on the block, with x and z from 0 to 1. */
		public int pileAt(double x, double z) {
			return this.piles == 1 ? 0 : (x >= 0.5 ? 1 : 0) + (z >= 0.5 ? 2 : 0);
		}
	}

	private final Layout layout;
	private final VoxelShape shape;

	public ServingBlock(Properties properties, Layout layout, VoxelShape shape) {
		super(properties);
		this.layout = layout;
		this.shape = shape;
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	public Layout layout() {
		return this.layout;
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new ServingBlockEntity(pos, state);
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
			InteractionHand hand, BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof ServingBlockEntity serving) || !canServe(stack)) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		int pile = serving.findRoomFor(stack, this.pileAt(hit, pos));
		if (pile < 0) {
			return InteractionResult.TRY_WITH_EMPTY_HAND;
		}
		if (!level.isClientSide()) {
			serving.addOne(pile, stack);
			stack.consume(1, player);
			playSound(level, pos, SoundEvents.ITEM_FRAME_ADD_ITEM);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!(level.getBlockEntity(pos) instanceof ServingBlockEntity serving)) {
			return InteractionResult.PASS;
		}
		int pile = serving.findFilled(this.pileAt(hit, pos));
		if (pile < 0) {
			return InteractionResult.PASS;
		}

		ItemStack food = serving.getPile(pile);
		boolean takeAll = player.isSecondaryUseActive();
		Consumable consumable = food.get(DataComponents.CONSUMABLE);
		if (this.layout.use() == Use.EAT && consumable != null && !takeAll) {
			if (!consumable.canConsume(player, food)) {
				return InteractionResult.PASS;
			}
			if (!level.isClientSide()) {
				// Whatever is left over, such as a bowl, stays on the plate.
				ItemStack leftover = food.copy().finishUsingItem(level, player);
				if (!player.hasInfiniteMaterials()) {
					serving.setPile(pile, leftover);
				}
			}
			return InteractionResult.SUCCESS;
		}

		if (!level.isClientSide()) {
			ItemStack taken = serving.take(pile, takeAll ? food.getCount() : 1);
			giveTo(player, taken);
			playSound(level, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM);
		}
		return InteractionResult.SUCCESS;
	}

	private int pileAt(BlockHitResult hit, BlockPos pos) {
		Vec3 point = hit.getLocation().subtract(Vec3.atLowerCornerOf(pos));
		return this.layout.pileAt(point.x, point.z);
	}

	private static boolean canServe(ItemStack stack) {
		boolean tableware = stack.getItem() instanceof BlockItem item && item.getBlock() instanceof ServingBlock;
		return !stack.isEmpty() && !tableware && stack.getItem().canFitInsideContainerItems();
	}

	/**
	 * Gives the item to the player without putting it in an empty selected slot. If it went there, the next click
	 * would put it straight back instead of taking another.
	 */
	private static void giveTo(Player player, ItemStack stack) {
		int selected = player.getInventory().getSelectedSlot();
		for (int slot = 0; slot < 36 && !stack.isEmpty(); slot++) {
			ItemStack held = player.getInventory().getItem(slot);
			if (!held.isEmpty() && ItemStack.isSameItemSameComponents(held, stack)) {
				int moved = Math.min(stack.getCount(), held.getMaxStackSize() - held.getCount());
				held.grow(moved);
				stack.shrink(moved);
			}
		}
		for (int slot = 0; slot < 36 && !stack.isEmpty(); slot++) {
			if (slot != selected && player.getInventory().getItem(slot).isEmpty()) {
				player.getInventory().setItem(slot, stack.split(stack.getCount()));
			}
		}
		if (!stack.isEmpty() && !player.addItem(stack)) {
			popResource(player.level(), player.blockPosition(), stack);
		}
	}

	private static void playSound(Level level, BlockPos pos, SoundEvent sound) {
		level.playSound(null, pos, sound, SoundSource.BLOCKS, 0.7F, 1.0F);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return this.shape;
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return canSupportCenter(level, pos.below(), Direction.UP);
	}

	@Override
	protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
			Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
		return direction == Direction.DOWN && !state.canSurvive(level, pos)
				? Blocks.AIR.defaultBlockState()
				: super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
	}

	@Override
	protected boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
		return level.getBlockEntity(pos) instanceof ServingBlockEntity serving ? serving.fullness() : 0;
	}
}
