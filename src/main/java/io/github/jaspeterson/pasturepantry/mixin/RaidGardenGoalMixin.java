package io.github.jaspeterson.pasturepantry.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import io.github.jaspeterson.pasturepantry.farming.ScarecrowBlock;

/** Rabbits leave carrots near a scarecrow alone. */
@Mixin(targets = "net.minecraft.world.entity.animal.rabbit.Rabbit$RaidGardenGoal")
abstract class RaidGardenGoalMixin {
	@Inject(method = "isValidTarget", at = @At("RETURN"), cancellable = true)
	private void pasturePantry$guard(LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> valid) {
		if (valid.getReturnValueZ() && ScarecrowBlock.guards(level, pos)) {
			valid.setReturnValue(false);
		}
	}
}
