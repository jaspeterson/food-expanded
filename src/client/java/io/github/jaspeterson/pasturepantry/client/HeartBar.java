package io.github.jaspeterson.pasturepantry.client;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudStatusBarHeightRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

/**
 * Keeps extra hearts from taking up more of the screen. Every row of ten hearts is used twice: hearts 11 to 20 are drawn
 * over the first ten, in another color. A second row only starts at heart 21. All health here is in half hearts.
 */
public final class HeartBar {
	private static final int ROW = 20;
	private static final int SIZE = 9;
	// Vanilla's golden hearts and horse hearts stand in until Astra's are accepted (ART-134).
	private static final String EXTRA = "minecraft:hud/heart/absorbing_";
	private static final Identifier FRAME = Identifier.parse("minecraft:hud/heart/vehicle_container");
	/** Poisoned, withered, and frozen hearts keep their own look, and are only darker when they are extra. */
	private static final int DARKER = 0xFFA0A0A0;
	private static final int UNCHANGED = 0xFFFFFFFF;

	private HeartBar() {
	}

	/** Everything above the hearts, such as armor, moves down to where they end now. */
	static void init() {
		HudStatusBarHeightRegistry.replaceLeft(VanillaHudElements.HEALTH_BAR, vanilla -> player -> {
			int most = Math.max(maxHealth(player), Mth.ceil(player.getHealth()));
			int rows = Mth.positiveCeilDiv(ordinary(most) + Mth.ceil(player.getAbsorptionAmount()), ROW);
			// The same spacing as vanilla, which moves rows closer together when there are many.
			return 10 + (rows - 1) * Math.max(10 - (rows - 2), 3);
		});
	}

	/** How much of this health is drawn as ordinary hearts. */
	public static int ordinary(int health) {
		return health / (2 * ROW) * ROW + Math.min(health % (2 * ROW), ROW);
	}

	/** How much of this health is drawn on top of them. */
	private static int extra(int health) {
		return health - ordinary(health);
	}

	private static int maxHealth(Player player) {
		return Mth.ceil(player.getAttributeValue(Attributes.MAX_HEALTH));
	}

	/** Marks a place that has room for an extra heart, so that players can see when they have lost it. */
	public static void drawFrame(GuiGraphicsExtractor graphics, Player player, int slot, int x, int y) {
		if (slot * 2 < extra(maxHealth(player))) {
			graphics.blitSprite(GuiPipeline.TEXTURED, FRAME, x, y, SIZE, SIZE);
		}
	}

	/** @param before the health to show as just lost, while the bar blinks */
	public static void drawExtra(GuiGraphicsExtractor graphics, Player player, int slot, int x, int y, int before, boolean blinking) {
		if (blinking) {
			drawHeart(graphics, player, extra(before) - slot * 2, x, y, true);
		}
		drawHeart(graphics, player, extra(Mth.ceil(player.getHealth())) - slot * 2, x, y, false);
	}

	private static void drawHeart(GuiGraphicsExtractor graphics, Player player, int health, int x, int y, boolean blinking) {
		if (health <= 0) {
			return;
		}
		String ailment = ailment(player);
		String sprite = (ailment == null ? EXTRA : "minecraft:hud/heart/" + ailment)
				+ (player.level().getLevelData().isHardcore() ? "hardcore_" : "") + (health == 1 ? "half" : "full") + (blinking ? "_blinking" : "");
		graphics.blitSprite(GuiPipeline.TEXTURED, Identifier.parse(sprite), x, y, SIZE, SIZE, ailment == null ? UNCHANGED : DARKER);
	}

	private static String ailment(Player player) {
		if (player.hasEffect(MobEffects.POISON)) {
			return "poisoned_";
		}
		if (player.hasEffect(MobEffects.WITHER)) {
			return "withered_";
		}
		return player.isFullyFrozen() ? "frozen_" : null;
	}
}
