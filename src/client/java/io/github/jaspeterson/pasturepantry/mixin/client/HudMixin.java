package io.github.jaspeterson.pasturepantry.mixin.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import io.github.jaspeterson.pasturepantry.client.HeartBar;

/** Lets vanilla draw only the hearts that fit in the folded bar, and adds the others on top of them. */
@Mixin(Hud.class)
abstract class HudMixin {
	private static final String HEART = "Lnet/minecraft/client/gui/Hud;extractHeart(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Hud$HeartType;IIZZZ)V";

	@Shadow
	private int displayHealth;

	/** The most health there is to show. The number of rows follows from it. */
	@ModifyExpressionValue(method = "extractPlayerHealth", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(FF)F"))
	private float pasturePantry$foldMaxHealth(float health) {
		return HeartBar.ordinary(Mth.ceil(health));
	}

	@ModifyVariable(method = "extractHearts", at = @At("HEAD"), argsOnly = true, index = 8)
	private int pasturePantry$foldHealth(int health) {
		return HeartBar.ordinary(health);
	}

	@ModifyVariable(method = "extractHearts", at = @At("HEAD"), argsOnly = true, index = 9)
	private int pasturePantry$foldHealthBefore(int health) {
		return HeartBar.ordinary(health);
	}

	/** Right after the empty heart. While the bar blinks, vanilla's white outline stays visible. */
	@Inject(method = "extractHearts", at = @At(value = "INVOKE", target = HEART, ordinal = 0, shift = At.Shift.AFTER))
	private void pasturePantry$drawFrame(GuiGraphicsExtractor graphics, Player player, int left, int top, int rowHeight, int bouncing, float maxHealth,
			int health, int before, int absorption, boolean blinking, CallbackInfo info,
			@Local(index = 17) int slot, @Local(index = 20) int x, @Local(index = 21) int y) {
		if (!blinking) {
			HeartBar.drawFrame(graphics, player, slot, x, y);
		}
	}

	/** Right after the ordinary heart, which is always there when there are extra ones. */
	@Inject(method = "extractHearts", at = @At(value = "INVOKE", target = HEART, ordinal = 3, shift = At.Shift.AFTER))
	private void pasturePantry$drawExtra(GuiGraphicsExtractor graphics, Player player, int left, int top, int rowHeight, int bouncing, float maxHealth,
			int health, int before, int absorption, boolean blinking, CallbackInfo info,
			@Local(index = 17) int slot, @Local(index = 20) int x, @Local(index = 21) int y) {
		HeartBar.drawExtra(graphics, player, slot, x, y, this.displayHealth, blinking);
	}
}
