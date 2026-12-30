package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.List;
import java.util.Optional;

import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.github.jaspeterson.pasturepantry.ModRecipes;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

/**
 * Food cooked in a stockpot, with ingredients in any order.
 *
 * @param container what each serving is taken with, or empty if it can be taken by hand
 * @param time      ticks on the heat, not counting the wait for a stir
 * @param result    the food, with one for each serving
 * @param bonus     extra servings for stirring at the right moment
 */
public record StockpotRecipe(List<Ingredient> ingredients, Optional<ItemStackTemplate> container, int time,
		ItemStackTemplate result, int bonus) implements CookwareRecipe {
	public static final int MAX_INGREDIENTS = 6;
	private static final int DEFAULT_TIME = 400;

	public static final RecipeSerializer<StockpotRecipe> SERIALIZER = new RecipeSerializer<>(
			RecordCodecBuilder.mapCodec(instance -> instance.group(
					Ingredient.CODEC.listOf(1, MAX_INGREDIENTS).fieldOf("ingredients").forGetter(StockpotRecipe::ingredients),
					ItemStackTemplate.CODEC.optionalFieldOf("container").forGetter(StockpotRecipe::container),
					ExtraCodecs.intRange(2, 72000).optionalFieldOf("time", DEFAULT_TIME).forGetter(StockpotRecipe::time),
					ItemStackTemplate.CODEC.fieldOf("result").forGetter(StockpotRecipe::result),
					ExtraCodecs.intRange(0, 16).optionalFieldOf("bonus", 1).forGetter(StockpotRecipe::bonus)
			).apply(instance, StockpotRecipe::new)),
			StreamCodec.composite(
					Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), StockpotRecipe::ingredients,
					ItemStackTemplate.STREAM_CODEC.apply(ByteBufCodecs::optional), StockpotRecipe::container,
					ByteBufCodecs.VAR_INT, StockpotRecipe::time,
					ItemStackTemplate.STREAM_CODEC, StockpotRecipe::result,
					ByteBufCodecs.VAR_INT, StockpotRecipe::bonus,
					StockpotRecipe::new));

	@Override
	public ItemStack assemble(Input input) {
		return this.result.create();
	}

	@Override
	public RecipeSerializer<StockpotRecipe> getSerializer() {
		return SERIALIZER;
	}

	@Override
	public RecipeType<StockpotRecipe> getType() {
		return ModRecipes.STOCKPOT;
	}
}
