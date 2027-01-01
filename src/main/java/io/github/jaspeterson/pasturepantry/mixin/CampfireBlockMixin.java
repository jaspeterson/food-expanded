package io.github.jaspeterson.pasturepantry.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.github.jaspeterson.pasturepantry.ModTags;

/** Cookware right above a campfire stops its smoke, which would hide the food. The food makes its own. */
@Mixin(CampfireBlock.class)
abstract class CampfireBlockMixin {
	@Inject(method = "makeParticles", at = @At("HEAD"), cancellable = true)
	private static void pasturePantry$stopSmoke(Level level, BlockPos pos, boolean signal, boolean extra, CallbackInfo info) {
		if (level.getBlockState(pos.above()).is(ModTags.STOPS_SMOKE)) {
			info.cancel();
		}
	}
}
