package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.stream.Stream;

import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategories;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

/** A recipe made in the world instead of a menu, so it stays out of the recipe book. */
interface HandRecipe<T extends RecipeInput> extends Recipe<T> {
	/** All recipes of a type. They are synced, so this works on both sides. */
	static <I extends RecipeInput, R extends Recipe<I>> Stream<R> all(Level level, RecipeType<R> type) {
		return level.recipeAccess().getSynchronizedRecipes().getAllOfType(type).stream().map(RecipeHolder::value);
	}

	@Override
	default boolean isSpecial() {
		return true;
	}

	@Override
	default boolean showNotification() {
		return false;
	}

	@Override
	default String group() {
		return "";
	}

	@Override
	default PlacementInfo placementInfo() {
		return PlacementInfo.NOT_PLACEABLE;
	}

	@Override
	default RecipeBookCategory recipeBookCategory() {
		return RecipeBookCategories.CRAFTING_MISC;
	}
}
