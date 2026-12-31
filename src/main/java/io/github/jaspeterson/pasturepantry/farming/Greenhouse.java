package io.github.jaspeterson.pasturepantry.farming;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;

/** Any roof of glass makes a greenhouse. It needs no walls. */
public final class Greenhouse {
	public static final float GROWTH_BONUS = 1.5F;
	/** The highest the roof can be above a crop. */
	private static final int HEIGHT = 12;

	private Greenhouse() {
	}

	/** Whether the first thing above that would block the sky is glass. */
	public static boolean covers(BlockGetter level, BlockPos crop) {
		BlockPos.MutableBlockPos pos = crop.mutable();
		for (int i = 0; i < HEIGHT; i++) {
			BlockState above = level.getBlockState(pos.move(0, 1, 0));
			if (above.is(ConventionalBlockTags.GLASS_BLOCKS)) {
				return true;
			}
			if (above.canOcclude()) {
				return false;
			}
		}
		return false;
	}
}
