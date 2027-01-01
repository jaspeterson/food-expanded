package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/** Slides in when a player makes something for the first time. */
class DiscoveryToast implements Toast {
	private static final Identifier BACKGROUND = Identifier.withDefaultNamespace("toast/tutorial");
	private static final Component TITLE = Component.translatable("cookbook.pasture_pantry.discovered");
	private static final int TITLE_COLOR = 0xFF500050;
	private static final int NAME_COLOR = 0xFF000000;
	private static final int TEXT_LEFT = 30;
	private static final int SHOWN_FOR = 4000;

	private final ItemStack food;
	private final int width;
	private Visibility visibility = Visibility.SHOW;

	DiscoveryToast(ItemStack food, Font font) {
		this.food = food;
		this.width = Math.max(DEFAULT_WIDTH, TEXT_LEFT + 8 + Math.max(font.width(TITLE), font.width(food.getHoverName())));
	}

	@Override
	public Visibility getWantedVisibility() {
		return this.visibility;
	}

	@Override
	public void update(ToastManager toasts, long visibleFor) {
		this.visibility = visibleFor >= SHOWN_FOR * toasts.getNotificationDisplayTimeMultiplier() ? Visibility.HIDE : Visibility.SHOW;
	}

	@Override
	public int width() {
		return this.width;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, Font font, long visibleFor) {
		graphics.blitSprite(GuiPipeline.TEXTURED, BACKGROUND, 0, 0, this.width(), this.height());
		graphics.text(font, TITLE, TEXT_LEFT, 7, TITLE_COLOR, false);
		graphics.text(font, this.food.getHoverName(), TEXT_LEFT, 18, NAME_COLOR, false);
		graphics.fakeItem(this.food, 8, 8);
	}
}
