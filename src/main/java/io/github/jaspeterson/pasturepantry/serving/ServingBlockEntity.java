package io.github.jaspeterson.pasturepantry.serving;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.SyncedBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class ServingBlockEntity extends SyncedBlockEntity {
	private final ServingBlock.Layout layout;
	private final NonNullList<ItemStack> piles;

	public ServingBlockEntity(BlockPos pos, BlockState state) {
		this(ModBlocks.SERVING_ENTITY, pos, state);
	}

	protected ServingBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
		this.layout = ((ServingBlock) state.getBlock()).layout();
		this.piles = NonNullList.withSize(this.layout.piles(), ItemStack.EMPTY);
	}

	public ServingBlock.Layout layout() {
		return this.layout;
	}

	public ItemStack getPile(int pile) {
		return this.piles.get(pile);
	}

	public void setPile(int pile, ItemStack stack) {
		this.piles.set(pile, stack);
		this.sync();
	}

	/** The pile that should take one of this item, or -1. Prefers the preferred pile, then a matching one. */
	public int findRoomFor(ItemStack stack, int preferred) {
		if (this.hasRoomFor(preferred, stack)) {
			return preferred;
		}
		int empty = -1;
		for (int pile = 0; pile < this.piles.size(); pile++) {
			if (this.hasRoomFor(pile, stack)) {
				if (!this.piles.get(pile).isEmpty()) {
					return pile;
				}
				empty = empty < 0 ? pile : empty;
			}
		}
		return empty;
	}

	private boolean hasRoomFor(int pile, ItemStack stack) {
		ItemStack current = this.piles.get(pile);
		return current.isEmpty() || ItemStack.isSameItemSameComponents(current, stack)
				&& current.getCount() < Math.min(this.layout.pileSize(), current.getMaxStackSize());
	}

	/** The preferred pile if it has something in it, otherwise the first that does, or -1. */
	public int findFilled(int preferred) {
		if (!this.piles.get(preferred).isEmpty()) {
			return preferred;
		}
		for (int pile = 0; pile < this.piles.size(); pile++) {
			if (!this.piles.get(pile).isEmpty()) {
				return pile;
			}
		}
		return -1;
	}

	public void addOne(int pile, ItemStack stack) {
		this.setPile(pile, stack.copyWithCount(this.piles.get(pile).getCount() + 1));
	}

	public ItemStack take(int pile, int count) {
		ItemStack taken = this.piles.get(pile).split(count);
		this.sync();
		return taken;
	}

	/** Comparator strength from 0 (empty) to 15 (full). */
	public int fullness() {
		int count = 0;
		for (ItemStack pile : this.piles) {
			count += pile.getCount();
		}
		int capacity = this.layout.piles() * this.layout.pileSize();
		return count == 0 ? 0 : Math.min(15, 1 + count * 14 / capacity);
	}

	@Override
	protected BlockState updatedState(BlockState state) {
		return state.trySetValue(MugBlock.FILLED, !this.piles.getFirst().isEmpty());
	}

	@Override
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		super.preRemoveSideEffects(pos, state);
		if (this.level != null) {
			Containers.dropContents(this.level, pos, this.piles);
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		this.piles.clear();
		ContainerHelper.loadAllItems(input, this.piles);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		ContainerHelper.saveAllItems(output, this.piles);
	}
}
