package io.github.jaspeterson.pasturepantry.kitchen;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

/** The food on a counter, butcher's block, or hook, and how far along the current piece is. */
public class PrepBlockEntity extends ServingBlockEntity {
	/** Not saved: leaving halfway through costs a click or two. */
	private int clicks;

	public PrepBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.PREP_ENTITY, pos, state);
	}

	public ItemStack food() {
		return this.getPile(0);
	}

	/** Counts one click, and returns whether that finishes the piece. */
	public boolean work(int clicksNeeded) {
		this.clicks++;
		if (this.clicks < clicksNeeded) {
			return false;
		}
		this.clicks = 0;
		return true;
	}

	@Override
	public void setPile(int pile, ItemStack stack) {
		if (!ItemStack.isSameItemSameComponents(stack, this.getPile(pile))) {
			this.clicks = 0;
		}
		super.setPile(pile, stack);
	}
}
