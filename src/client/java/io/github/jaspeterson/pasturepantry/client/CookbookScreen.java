package io.github.jaspeterson.pasturepantry.client;

import java.util.List;
import java.util.Set;

import io.github.jaspeterson.pasturepantry.DishItem;
import io.github.jaspeterson.pasturepantry.cookbook.Page;
import io.github.jaspeterson.pasturepantry.feast.TastedDishes;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.PageButton;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** The cookbook, open on two pages: every food on the left, and how to make the chosen one on the right. */
public class CookbookScreen extends Screen {
	private static final int WIDTH = 292;
	private static final int HEIGHT = 180;
	private static final int MARGIN = 14;
	private static final int HALF = WIDTH / 2;
	private static final int TEXT_WIDTH = HALF - 2 * MARGIN;
	private static final int CELL = 19;
	private static final int COLUMNS = 6;
	private static final int ROWS = 6;
	private static final int GRID_TOP = 28;
	private static final int BUTTONS_TOP = HEIGHT - 24;
	private static final int TICKS_PER_CHOICE = 25;

	private static final int COVER = 0xFF6B3F24;
	private static final int PAPER = 0xFFF3E6C8;
	private static final int FOLD = 0xFFD9C59B;
	private static final int INK = 0xFF46301F;
	private static final int FAINT_INK = 0xFF8E7656;
	private static final int CHOSEN = 0x60C9562F;
	private static final int HOVERED = 0x30C9562F;
	private static final int TASTED = 0xFF5E8C3A;

	private final List<Page> pages;
	private int leaf;
	private int chosen;
	private int way;
	private int ticks;
	private int left;
	private int top;
	private PageButton back;
	private PageButton forward;
	private Button otherWay;

	public CookbookScreen(List<Page> pages) {
		super(Component.translatable("item.pasture_pantry.cookbook"));
		this.pages = pages;
	}

	@Override
	protected void init() {
		this.left = (this.width - WIDTH) / 2;
		this.top = (this.height - HEIGHT) / 2;
		this.back = this.addRenderableWidget(new PageButton(this.left + MARGIN, this.top + BUTTONS_TOP, false, button -> this.turn(-1), true));
		this.forward = this.addRenderableWidget(new PageButton(this.left + HALF - MARGIN - 23, this.top + BUTTONS_TOP, true, button -> this.turn(1), true));
		this.otherWay = this.addRenderableWidget(Button.builder(Component.empty(), button -> this.nextWay())
				.bounds(this.left + HALF + MARGIN, this.top + BUTTONS_TOP - 2, TEXT_WIDTH, 16).build());
		this.updateButtons();
	}

	private void turn(int leaves) {
		this.leaf = Math.clamp(this.leaf + leaves, 0, this.lastLeaf());
		this.updateButtons();
	}

	/** Turns to this food. */
	public void show(Item food) {
		for (int index = 0; index < this.pages.size(); index++) {
			if (this.pages.get(index).food().value() == food) {
				this.chosen = index;
				this.way = 0;
				this.turn(index / (COLUMNS * ROWS) - this.leaf);
			}
		}
	}

	private void nextWay() {
		this.way = (this.way + 1) % this.pages.get(this.chosen).ways().size();
		this.updateButtons();
	}

	private int lastLeaf() {
		return Math.max(0, (this.pages.size() - 1) / (COLUMNS * ROWS));
	}

	private void updateButtons() {
		this.back.setVisible(this.leaf > 0);
		this.forward.setVisible(this.leaf < this.lastLeaf());
		int ways = this.pages.isEmpty() ? 0 : this.pages.get(this.chosen).ways().size();
		this.otherWay.setVisible(ways > 1);
		this.otherWay.setMessage(Component.translatable("cookbook.pasture_pantry.way", this.way + 1, ways));
	}

	@Override
	public void tick() {
		this.ticks++;
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
		int clicked = this.pageAt(event.x(), event.y());
		if (clicked >= 0) {
			this.chosen = clicked;
			this.way = 0;
			this.updateButtons();
			return true;
		}
		return super.mouseClicked(event, doubleClick);
	}

	@Override
	public boolean mouseScrolled(double x, double y, double scrollX, double scrollY) {
		this.turn(scrollY > 0 ? -1 : 1);
		return true;
	}

	/** The food under this point on the left page, or -1. */
	private int pageAt(double x, double y) {
		int column = (int) Math.floor((x - this.left - MARGIN) / CELL);
		int row = (int) Math.floor((y - this.top - GRID_TOP) / CELL);
		int index = this.leaf * COLUMNS * ROWS + row * COLUMNS + column;
		return column >= 0 && column < COLUMNS && row >= 0 && row < ROWS && index < this.pages.size() ? index : -1;
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		super.extractBackground(graphics);
		int right = this.left + WIDTH;
		int bottom = this.top + HEIGHT;
		graphics.fill(this.left - 4, this.top - 4, right + 4, bottom + 4, COVER);
		graphics.fill(this.left, this.top, right, bottom, PAPER);
		graphics.fill(this.left + HALF - 1, this.top, this.left + HALF + 1, bottom, FOLD);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);
		Set<Identifier> tasted = TastedDishes.of(this.minecraft.player);
		this.drawFoods(graphics, tasted);
		if (!this.pages.isEmpty()) {
			this.drawRecipe(graphics, this.pages.get(this.chosen), tasted);
		}
	}

	private void drawFoods(GuiGraphicsExtractor graphics, Set<Identifier> tasted) {
		int x = this.left + MARGIN;
		graphics.text(this.font, this.title, x, this.top + MARGIN - 4, INK, false);
		long dishes = this.pages.stream().filter(page -> page.food().value() instanceof DishItem).count();
		Component count = Component.translatable("cookbook.pasture_pantry.tasted_count", tasted.size(), dishes);
		graphics.text(this.font, count, x + TEXT_WIDTH - this.font.width(count), this.top + MARGIN - 4, FAINT_INK, false);

		int hovered = this.pageAt(graphics.mouseX(), graphics.mouseY());
		int first = this.leaf * COLUMNS * ROWS;
		for (int index = first; index < Math.min(this.pages.size(), first + COLUMNS * ROWS); index++) {
			int cellX = x + (index - first) % COLUMNS * CELL;
			int cellY = this.top + GRID_TOP + (index - first) / COLUMNS * CELL;
			ItemStack food = new ItemStack(this.pages.get(index).food());
			if (index == this.chosen || index == hovered) {
				graphics.fill(cellX, cellY, cellX + 18, cellY + 18, index == this.chosen ? CHOSEN : HOVERED);
			}
			graphics.item(food, cellX + 1, cellY + 1);
			if (tasted.contains(BuiltInRegistries.ITEM.getKey(food.getItem()))) {
				graphics.fill(cellX + 13, cellY + 13, cellX + 17, cellY + 17, TASTED);
			}
			if (index == hovered) {
				graphics.setTooltipForNextFrame(this.font, food, graphics.mouseX(), graphics.mouseY());
			}
		}
	}

	private void drawRecipe(GuiGraphicsExtractor graphics, Page page, Set<Identifier> tasted) {
		Page.Way made = page.ways().get(this.way);
		ItemStack food = new ItemStack(page.food(), made.count());
		int x = this.left + HALF + MARGIN;
		int y = this.top + MARGIN - 4;
		this.drawItem(graphics, food, x, y);
		int nameY = y;
		for (FormattedCharSequence line : this.font.split(food.getHoverName(), TEXT_WIDTH - 22)) {
			graphics.text(this.font, line, x + 22, nameY, INK, false);
			nameY += this.font.lineHeight;
		}
		FoodProperties eaten = food.get(DataComponents.FOOD);
		if (eaten != null) {
			graphics.text(this.font, Component.translatable("cookbook.pasture_pantry.hunger", eaten.nutrition()), x + 22, nameY, FAINT_INK, false);
		}
		y = Math.max(y + 24, nameY + this.font.lineHeight + 4);

		this.drawItem(graphics, made.place().icon(), x, y);
		int titleY = y + 4;
		for (FormattedCharSequence line : this.font.split(made.place().title(), TEXT_WIDTH - 22)) {
			graphics.text(this.font, line, x + 22, titleY, INK, false);
			titleY += this.font.lineHeight;
		}
		y = Math.max(y + 20, titleY + 2);

		for (int i = 0; i < made.ingredients().size(); i++) {
			List<Holder<Item>> choices = made.ingredients().get(i).items().toList();
			if (!choices.isEmpty()) {
				ItemStack choice = new ItemStack(choices.get(this.ticks / TICKS_PER_CHOICE % choices.size()));
				this.drawItem(graphics, choice, x + i % COLUMNS * CELL, y + i / COLUMNS * CELL);
			}
		}
		y += ((made.ingredients().size() - 1) / COLUMNS + 1) * CELL + 2;
		if (made.container().isPresent()) {
			ItemStack container = made.container().get().create();
			Component served = Component.translatable("cookbook.pasture_pantry.served_with", container.getHoverName());
			graphics.text(this.font, served, x, y, INK, false);
			y += this.font.lineHeight + 3;
		}
		for (FormattedCharSequence line : this.font.split(made.place().hint(), TEXT_WIDTH)) {
			if (y + this.font.lineHeight <= this.top + BUTTONS_TOP - 3) {
				graphics.text(this.font, line, x, y, FAINT_INK, false);
				y += this.font.lineHeight;
			}
		}
	}

	/** Draws an item that shows its tooltip when the mouse is over it. */
	private void drawItem(GuiGraphicsExtractor graphics, ItemStack stack, int x, int y) {
		graphics.item(stack, x, y);
		graphics.itemDecorations(this.font, stack, x, y);
		if (graphics.mouseX() >= x && graphics.mouseX() < x + 16 && graphics.mouseY() >= y && graphics.mouseY() < y + 16) {
			graphics.setTooltipForNextFrame(this.font, stack, graphics.mouseX(), graphics.mouseY());
		}
	}
}
