package io.github.jaspeterson.pasturepantry;

import io.github.jaspeterson.pasturepantry.kitchen.PrepRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.CrockRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.StockpotRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.TimedRecipe;

import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public final class ModRecipes {
	public static final RecipeType<PrepRecipe> PREP = register("prep", PrepRecipe.SERIALIZER);
	public static final RecipeType<StockpotRecipe> STOCKPOT = register("stockpot", StockpotRecipe.SERIALIZER);
	public static final RecipeType<CrockRecipe> FERMENTING = register("fermenting", CrockRecipe.SERIALIZER);
	public static final RecipeType<SkilletRecipe> SKILLET = register("skillet", SkilletRecipe.SERIALIZER);
	public static final RecipeType<TimedRecipe> BAKING = register("baking", TimedRecipe.Kind.BAKING.serializer);
	public static final RecipeType<TimedRecipe> AGING = register("aging", TimedRecipe.Kind.AGING.serializer);
	public static final RecipeType<TimedRecipe> DRYING = register("drying", TimedRecipe.Kind.DRYING.serializer);
	public static final RecipeType<TimedRecipe> SMOKING = register("smoking", TimedRecipe.Kind.SMOKING.serializer);

	private ModRecipes() {
	}

	public static void init() {
		// Anything a campfire cooks can go on a grill.
		RecipeSynchronization.synchronizeRecipeSerializer(CampfireCookingRecipe.SERIALIZER);
	}

	private static <T extends Recipe<?>> RecipeType<T> register(String name, RecipeSerializer<T> serializer) {
		Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, PasturePantry.id(name), serializer);
		// The client needs these to know which items can go on a counter or in a pot.
		RecipeSynchronization.synchronizeRecipeSerializer(serializer);
		return Registry.register(BuiltInRegistries.RECIPE_TYPE, PasturePantry.id(name), new RecipeType<T>() {
			@Override
			public String toString() {
				return name;
			}
		});
	}
}
