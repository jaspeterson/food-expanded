package io.github.jaspeterson.pasturepantry.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.github.jaspeterson.pasturepantry.farming.ScarecrowBlock;

/** Nobody tramples farmland near a scarecrow. Without an entity, the farmland is only drying out. */
@Mixin(FarmlandBlock.class)
abstract class FarmlandBlockMixin {
	@Inject(method = "turnToBaseBlock", at = @At("HEAD"), cancellable = true)
	private void pasturePantry$guard(Entity entity, BlockState state, Level level, BlockPos pos, CallbackInfo info) {
		if (entity != null && ScarecrowBlock.guards(level, pos)) {
			info.cancel();
		}
	}
}
