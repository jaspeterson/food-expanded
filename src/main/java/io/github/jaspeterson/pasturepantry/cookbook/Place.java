package io.github.jaspeterson.pasturepantry.cookbook;

import java.util.function.Supplier;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.kitchen.PrepRecipe;

/** Where food is made, in the order that the cookbook lists the ways to make something. */
public enum Place {
	CRAFTING("crafting", () -> Items.CRAFTING_TABLE),
	KNIFE("knife", () -> ModBlocks.KITCHEN_COUNTER),
	HANDS("hands", () -> ModBlocks.KITCHEN_COUNTER),
	STOCKPOT("stockpot", () -> ModBlocks.STOCKPOT),
	SKILLET("skillet", () -> ModBlocks.SKILLET),
	GRILL("grill", () -> ModBlocks.GRILL),
	OVEN("oven", () -> ModBlocks.BRICK_OVEN),
	MILLSTONE("millstone", () -> ModBlocks.MILLSTONE),
	CHURN("churn", () -> ModBlocks.BUTTER_CHURN),
	PRESS("press", () -> ModBlocks.CHEESE_PRESS),
	SHELF("shelf", () -> ModBlocks.AGING_SHELF),
	CROCK("crock", () -> ModBlocks.FERMENTING_CROCK),
	RACK("rack", () -> ModBlocks.DRYING_RACK),
	SMOKE("smoke", () -> ModBlocks.DRYING_RACK),
	HOOK("hook", () -> ModBlocks.HANGING_HOOK),
	CLEAVER("cleaver", () -> ModBlocks.BUTCHERS_BLOCK);

	private final String name;
	private final Supplier<ItemLike> icon;

	Place(String name, Supplier<ItemLike> icon) {
		this.name = name;
		this.icon = icon;
	}

	static Place of(PrepRecipe.Tool tool) {
		return switch (tool) {
			case KNIFE -> KNIFE;
			case HANDS -> HANDS;
			case MILLSTONE -> MILLSTONE;
			case CHURN -> CHURN;
			case PRESS -> PRESS;
			case CLEAVER -> CLEAVER;
			case HOOK -> HOOK;
		};
	}

	public ItemStack icon() {
		return new ItemStack(this.icon.get());
	}

	public Component title() {
		return Component.translatable("cookbook.pasture_pantry.place." + this.name);
	}

	/** A sentence on what to do there. */
	public Component hint() {
		return Component.translatable("cookbook.pasture_pantry.hint." + this.name);
	}
}
