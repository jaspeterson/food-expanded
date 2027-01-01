package io.github.jaspeterson.pasturepantry.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.clock.ClockTimeMarker;
import net.minecraft.world.clock.ServerClockManager;
import net.minecraft.world.clock.WorldClock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import io.github.jaspeterson.pasturepantry.kitchen.FoodClock;

/** When everybody sleeps, the clock jumps to the morning. Food ages by as much. */
@Mixin(ServerLevel.class)
abstract class ServerLevelMixin {
	@WrapOperation(method = "tick(Ljava/util/function/BooleanSupplier;)V", at = @At(value = "INVOKE",
			target = "Lnet/minecraft/world/clock/ServerClockManager;moveToTimeMarker(Lnet/minecraft/core/Holder;Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/world/clock/ServerClockManager$MoveResult;"))
	private ServerClockManager.MoveResult pasturePantry$countTheNight(ServerClockManager clocks, Holder<WorldClock> clock,
			ResourceKey<ClockTimeMarker> morning, Operation<ServerClockManager.MoveResult> original) {
		long before = clocks.getInstance(clock).totalTicks();
		ServerClockManager.MoveResult result = original.call(clocks, clock, morning);
		FoodClock.skip((ServerLevel) (Object) this, clocks.getInstance(clock).totalTicks() - before);
		return result;
	}
}
