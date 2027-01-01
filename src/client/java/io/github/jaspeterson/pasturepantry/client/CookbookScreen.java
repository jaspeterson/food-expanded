package io.github.jaspeterson.pasturepantry.client;

import java.util.List;
import java.util.Locale;
import java.util.Set;

import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.cookbook.Page;
import io.github.jaspeterson.pasturepantry.feast.TastedDishes;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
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

/**
 * The cookbook, open on two pages: every food on the left, and how to make the chosen one on the right, once
 * the reader has made it. */
public class CookbookScreen extends Screen {
	private static final Identifier BOOK = PasturePantry.id("textures/gui/cookbook.png");
	/** How far the cover sticks out around the pages. */
	private static final int COVER = 4;
	private static final int WIDTH = 292;
	private static final int HEIGHT = 180;
	private static final int MARGIN = 14;
	private static final int HALF = WIDTH / 2;
	private static final int TEXT_WIDTH = HALF - 2 * MARGIN;
	private static final int CELL = 19;
	private static final int COLUMNS = 6;
	private static final int ROWS = 6;
	private static final int GRID_TOP = 28;
	private static final int SEARCH_TOP = GRID_TOP + ROWS * CELL + 3;
	private static final int BUTTONS_TOP = HEIGHT - 24;
	private static final int TICKS_PER_CHOICE = 25;

	private static final int INK = 0xFF46301F;
	private static final int FAINT_INK = 0xFF8E7656;
	private static final int CHOSEN = 0x60C9562F;
	private static final int HOVERED = 0x30C9562F;
	private static final int TASTED = 0xFF5E8C3A;
	/** Lies over food that hasn't been made yet, so that it looks faded on the paper. */
	private static final int FADED = 0xB0FFF8E6;

	private final List<Page> pages;
	/** The pages that match the search, which the left side shows. */
	private List<Page> found;
	private int leaf;
	private Page chosen;
	private int way;
	private int ticks;
	private int left;
	private int top;
	private PageButton back;
	private PageButton forward;
	private Button otherWay;
	private EditBox search;

	public CookbookScreen(List<Page> pages) {
		super(Component.translatable("item.pasture_pantry.cookbook"));
		this.pages = pages;
		this.found = pages;
		this.chosen = pages.isEmpty() ? null : pages.getFirst();
	}

	@Override
	protected void init() {
		this.left = (this.width - WIDTH) / 2;
		this.top = (this.height - HEIGHT) / 2;
		this.back = this.addRenderableWidget(new PageButton(this.left + MARGIN, this.top + BUTTONS_TOP, false, button -> this.turn(-1), true));
		this.forward = this.addRenderableWidget(new PageButton(this.left + HALF - MARGIN - 23, this.top + BUTTONS_TOP, true, button -> this.turn(1), true));
		this.otherWay = this.addRenderableWidget(Button.builder(Component.empty(), button -> this.nextWay())
				.bounds(this.left + HALF + MARGIN, this.top + BUTTONS_TOP - 2, TEXT_WIDTH, 16).build());
		String searched = this.search == null ? "" : this.search.getValue();
		this.search = new EditBox(this.font, this.left + MARGIN, this.top + SEARCH_TOP, TEXT_WIDTH, this.font.lineHeight,
				Component.translatable("cookbook.pasture_pantry.search"));
		this.search.setBordered(false);
		this.search.setTextColor(INK);
		this.search.setTextShadow(false);
		this.search.setValue(searched);
		this.search.setResponder(this::search);
		this.addRenderableWidget(this.search);
		this.updateButtons();
	}

	/** Shows only foods with this in their name or in that of an ingredient. */
	private void search(String text) {
		String wanted = text.strip().toLowerCase(Locale.ROOT);
		this.found = this.pages.stream().filter(page -> matches(page, wanted)).toList();
		this.leaf = 0;
		if (!this.found.isEmpty() && !this.found.contains(this.chosen)) {
			this.choose(this.found.getFirst());
		}
		this.updateButtons();
	}

	private static boolean matches(Page page, String wanted) {
		return wanted.isEmpty() || isCalled(page.food(), wanted) || page.ways().stream().flatMap(way -> way.ingredients().stream())
				.flatMap(ingredient -> ingredient.items()).anyMatch(item -> isCalled(item, wanted));
	}

	private static boolean isCalled(Holder<Item> item, String wanted) {
		return new ItemStack(item).getHoverName().getString().toLowerCase(Locale.ROOT).contains(wanted);
	}

	private void choose(Page page) {
		this.chosen = page;
		this.way = 0;
		this.updateButtons();
	}

	private void turn(int leaves) {
		this.leaf = Math.clamp(this.leaf + leaves, 0, this.lastLeaf());
		this.updateButtons();
	}

	/** Turns to this food. */
	public void show(Item food) {
		this.search.setValue("");
		for (int index = 0; index < this.found.size(); index++) {
			if (this.found.get(index).food().value() == food) {
				this.choose(this.found.get(index));
				this.turn(index / (COLUMNS * ROWS) - this.leaf);
			}
		}
	}

	/** Types this into the search box. */
	public void searchFor(String text) {
		this.search.setValue(text);
	}

	private void nextWay() {
		this.way = (this.way + 1) % this.chosen.ways().size();
		this.updateButtons();
	}

	private int lastLeaf() {
		return Math.max(0, (this.found.size() - 1) / (COLUMNS * ROWS));
	}

	private void updateButtons() {
		this.back.setVisible(this.leaf > 0);
		this.forward.setVisible(this.leaf < this.lastLeaf());
		int ways = this.chosen == null ? 0 : this.chosen.ways().size();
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
			this.choose(this.found.get(clicked));
			this.setFocused(null);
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
		return column >= 0 && column < COLUMNS && row >= 0 && row < ROWS && index < this.found.size() ? index : -1;
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		super.extractBackground(graphics);
		graphics.blit(GuiPipeline.TEXTURED, BOOK, this.left - COVER, this.top - COVER, 0, 0, WIDTH + 2 * COVER, HEIGHT + 2 * COVER, 512, 256);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);
		Set<Identifier> tasted = TastedDishes.of(this.minecraft.player);
		this.drawFoods(graphics, tasted);
		if (this.chosen != null) {
			this.drawRecipe(graphics, this.chosen, tasted);
		}
	}

	private void drawFoods(GuiGraphicsExtractor graphics, Set<Identifier> tasted) {
		int x = this.left + MARGIN;
		graphics.text(this.font, this.title, x, this.top + MARGIN - 4, INK, false);
		Component count = Component.translatable("cookbook.pasture_pantry.discovered_count",
				this.pages.stream().filter(Page::isDiscovered).count(), this.pages.size());
		graphics.text(this.font, count, x + TEXT_WIDTH - this.font.width(count), this.top + MARGIN - 4, FAINT_INK, false);

		graphics.fill(x, this.top + SEARCH_TOP + this.font.lineHeight, x + TEXT_WIDTH, this.top + SEARCH_TOP + this.font.lineHeight + 1, FAINT_INK);
		if (this.search.getValue().isEmpty() && !this.search.isFocused()) {
			// The box's own hint always has a shadow, which smudges on paper.
			graphics.text(this.font, this.search.getMessage(), x, this.top + SEARCH_TOP, FAINT_INK, false);
		}
		if (this.found.isEmpty()) {
			graphics.text(this.font, Component.translatable("cookbook.pasture_pantry.nothing_found"), x, this.top + GRID_TOP + 4, FAINT_INK, false);
		}

		int hovered = this.pageAt(graphics.mouseX(), graphics.mouseY());
		int first = this.leaf * COLUMNS * ROWS;
		for (int index = first; index < Math.min(this.found.size(), first + COLUMNS * ROWS); index++) {
			int cellX = x + (index - first) % COLUMNS * CELL;
			int cellY = this.top + GRID_TOP + (index - first) / COLUMNS * CELL;
			ItemStack food = new ItemStack(this.found.get(index).food());
			boolean isChosen = this.found.get(index) == this.chosen;
			if (isChosen || index == hovered) {
				graphics.fill(cellX, cellY, cellX + 18, cellY + 18, isChosen ? CHOSEN : HOVERED);
			}
			graphics.item(food, cellX + 1, cellY + 1);
			if (!this.found.get(index).isDiscovered()) {
				graphics.fill(cellX + 1, cellY + 1, cellX + 17, cellY + 17, FADED);
			}
			if (tasted.contains(BuiltInRegistries.ITEM.getKey(food.getItem()))) {
				graphics.fill(cellX + 13, cellY + 13, cellX + 17, cellY + 17, TASTED);
			}
			if (index == hovered) {
				graphics.setTooltipForNextFrame(this.font, food, graphics.mouseX(), graphics.mouseY());
			}
		}
	}

	private void drawRecipe(GuiGraphicsExtractor graphics, Page page, Set<Identifier> tasted) {
		ItemStack food = new ItemStack(page.food(), page.isDiscovered() ? page.ways().get(this.way).count() : 1);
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
		if (!page.isDiscovered()) {
			for (FormattedCharSequence line : this.font.split(Component.translatable("cookbook.pasture_pantry.undiscovered"), TEXT_WIDTH)) {
				graphics.text(this.font, line, x, y, FAINT_INK, false);
				y += this.font.lineHeight;
			}
			return;
		}

		Page.Way made = page.ways().get(this.way);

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
