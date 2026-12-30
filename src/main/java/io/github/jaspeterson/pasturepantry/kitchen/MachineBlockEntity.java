package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Something with a moving part that is worked by hand, one stroke at a time. What goes in waits until it is worked,
 * and what comes out stays inside until someone takes it. Hoppers fill it from the top and sides, and empty it from
 * below.
 */
public class MachineBlockEntity extends KitchenBlockEntity implements WorldlyContainer {
	private static final int INPUT = 0;
	private static final int OUTPUT = 1;
	private static final int[] FROM_BELOW = {OUTPUT};
	private static final int[] FROM_ELSEWHERE = {INPUT};
	/** The moving part takes about as long as the last stroke did, within these limits. */
	private static final int FASTEST_STROKE = 4;
	private static final int SLOWEST_STROKE = 40;

	private final NonNullList<ItemStack> items = NonNullList.withSize(2, ItemStack.EMPTY);
	/** Strokes so far on the current piece. */
	private int strokes;
	/** Every stroke ever, which says where the moving part is. */
	private int totalStrokes;

	// For the animation, on the client only.
	private float movedFrom;
	private long movedAt = Long.MIN_VALUE;
	private int moveTime = FASTEST_STROKE;

	public MachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	private PrepRecipe.Tool tool() {
		return ((MachineBlock) this.getBlockState().getBlock()).tool();
	}

	public ItemStack input() {
		return this.items.get(INPUT);
	}

	public ItemStack output() {
		return this.items.get(OUTPUT);
	}

	private Optional<PrepRecipe> recipe(ItemStack stack) {
		return PrepRecipe.find(this.level, stack, this.tool());
	}

	/** The recipe for what is inside, if there is enough of it and room for the result. */
	protected Optional<PrepRecipe> readyRecipe() {
		return this.recipe(this.input()).filter(recipe -> {
			ItemStack result = recipe.assemble(new SingleRecipeInput(this.input()));
			return this.input().getCount() >= recipe.count() && (this.output().isEmpty()
					|| ItemStack.isSameItemSameComponents(this.output(), result)
							&& this.output().getCount() + result.getCount() <= result.getMaxStackSize());
		});
	}

	public boolean canWork() {
		return this.readyRecipe().isPresent();
	}

	/** How many of this could be added. */
	public int roomFor(ItemStack stack) {
		if (this.recipe(stack).isEmpty() || !this.input().isEmpty() && !ItemStack.isSameItemSameComponents(this.input(), stack)) {
			return 0;
		}
		return Math.min(stack.getCount(), stack.getMaxStackSize() - this.input().getCount());
	}

	public void add(ItemStack stack, int count) {
		this.items.set(INPUT, stack.copyWithCount(this.input().getCount() + count));
		this.sync();
	}

	/** Takes everything that is finished or, if nothing is, everything that isn't. */
	public ItemStack takeOut() {
		return this.removeItemNoUpdate(this.output().isEmpty() ? INPUT : OUTPUT);
	}

	/** Moves the part once. Does nothing if there is nothing to work on. */
	public void work() {
		this.readyRecipe().ifPresent(recipe -> {
			this.strokes++;
			this.totalStrokes++;
			if (this.strokes >= recipe.clicks()) {
				this.finish(recipe);
			}
			this.sync();
		});
	}

	/** Moves the part once with enough strength to finish a whole piece. */
	protected void workHard() {
		this.readyRecipe().ifPresent(recipe -> {
			this.totalStrokes++;
			this.finish(recipe);
			this.sync();
		});
	}

	private void finish(PrepRecipe recipe) {
		this.strokes = 0;
		ItemStack result = recipe.assemble(new SingleRecipeInput(this.input()));
		for (int i = 0; i < recipe.count(); i++) {
			this.returnRemainder(this.input());
		}
		this.input().shrink(recipe.count());
		if (this.output().isEmpty()) {
			this.items.set(OUTPUT, result);
		} else {
			this.output().grow(result.getCount());
		}
	}

	/** How far along the current piece is, from 0 to 1. */
	public float progress() {
		return this.strokes == 0 ? 0 : this.recipe(this.input()).map(recipe -> (float) this.strokes / recipe.clicks()).orElse(0F);
	}

	/** How many strokes the moving part has made, with a fraction while it moves. For the client. */
	public float position(float partialTick) {
		if (this.level == null || this.movedAt == Long.MIN_VALUE) {
			return this.totalStrokes;
		}
		float done = (this.level.getGameTime() - this.movedAt + partialTick) / this.moveTime;
		return this.movedFrom + (this.totalStrokes - this.movedFrom) * Math.clamp(done, 0F, 1F);
	}

	@Override
	protected BlockState updatedState(BlockState state) {
		return state.setValue(MachineBlock.FULL, !this.output().isEmpty());
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		this.items.clear();
		ContainerHelper.loadAllItems(input, this.items);
		this.strokes = input.getIntOr("strokes", 0);
		int total = input.getIntOr("total_strokes", 0);
		if (total > this.totalStrokes && this.level != null && this.level.isClientSide()) {
			long now = this.level.getGameTime();
			this.movedFrom = this.position(0);
			this.moveTime = this.movedAt == Long.MIN_VALUE ? FASTEST_STROKE
					: (int) Math.clamp(now - this.movedAt, FASTEST_STROKE, SLOWEST_STROKE);
			this.movedAt = now;
		}
		this.totalStrokes = total;
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		ContainerHelper.saveAllItems(output, this.items);
		output.putInt("strokes", this.strokes);
		output.putInt("total_strokes", this.totalStrokes);
	}

	// For hoppers

	@Override
	public int[] getSlotsForFace(Direction side) {
		return side == Direction.DOWN ? FROM_BELOW : FROM_ELSEWHERE;
	}

	@Override
	public boolean canPlaceItem(int slot, ItemStack stack) {
		return slot == INPUT && this.recipe(stack).isPresent();
	}

	@Override
	public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction side) {
		return this.canPlaceItem(slot, stack);
	}

	@Override
	public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) {
		return slot == OUTPUT;
	}

	@Override
	public int getContainerSize() {
		return this.items.size();
	}

	@Override
	public boolean isEmpty() {
		return this.input().isEmpty() && this.output().isEmpty();
	}

	@Override
	public ItemStack getItem(int slot) {
		return this.items.get(slot);
	}

	@Override
	public ItemStack removeItem(int slot, int count) {
		ItemStack taken = this.items.get(slot).split(count);
		this.contentsTaken();
		return taken;
	}

	@Override
	public ItemStack removeItemNoUpdate(int slot) {
		ItemStack taken = this.items.set(slot, ItemStack.EMPTY);
		this.contentsTaken();
		return taken;
	}

	private void contentsTaken() {
		if (this.input().isEmpty()) {
			this.strokes = 0;
		}
		this.sync();
	}

	@Override
	public void setItem(int slot, ItemStack stack) {
		this.items.set(slot, stack);
		this.contentsTaken();
	}

	@Override
	public void clearContent() {
		this.items.clear();
		this.contentsTaken();
	}

	@Override
	public boolean stillValid(Player player) {
		return Container.stillValidBlockEntity(this, player);
	}
}
