package io.github.jaspeterson.pasturepantry.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.jaspeterson.pasturepantry.farming.Greenhouse;

/** Crops grow faster in a greenhouse. Every crop asks this method for its speed, including stems and other mods' crops. */
@Mixin(CropBlock.class)
abstract class CropBlockMixin {
	@Inject(method = "getGrowthSpeed", at = @At("RETURN"), cancellable = true)
	private static void pasturePantry$growFasterUnderGlass(Block crop, BlockGetter level, BlockPos pos, CallbackInfoReturnable<Float> speed) {
		if (Greenhouse.covers(level, pos)) {
			speed.setReturnValue(speed.getReturnValueF() * Greenhouse.GROWTH_BONUS);
		}
	}
}
