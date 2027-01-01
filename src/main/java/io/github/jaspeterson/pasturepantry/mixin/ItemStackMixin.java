package io.github.jaspeterson.pasturepantry.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;

/** Food taken from a crafting table, furnace, or smoker goes into the cookbook. */
@Mixin(ItemStack.class)
abstract class ItemStackMixin {
	@Inject(method = "onCraftedBy", at = @At("HEAD"))
	private void pasturePantry$discover(Player player, int count, CallbackInfo info) {
		Discoveries.made(player, (ItemStack) (Object) this);
	}
}
