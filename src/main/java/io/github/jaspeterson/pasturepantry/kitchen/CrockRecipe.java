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
 * Food that ferments in a crock, with ingredients in any order.
 *
 * @param container what each serving is taken with, or empty if it can be taken by hand
 * @param time      how long it takes, in ticks
 * @param result    the food, with one for each serving
 */
public record CrockRecipe(List<Ingredient> ingredients, Optional<ItemStackTemplate> container, int time,
		ItemStackTemplate result) implements CookwareRecipe {
	public static final int MAX_INGREDIENTS = 4;
	private static final int DEFAULT_TIME = 24000;

	public static final RecipeSerializer<CrockRecipe> SERIALIZER = new RecipeSerializer<>(
			RecordCodecBuilder.mapCodec(instance -> instance.group(
					Ingredient.CODEC.listOf(1, MAX_INGREDIENTS).fieldOf("ingredients").forGetter(CrockRecipe::ingredients),
					ItemStackTemplate.CODEC.optionalFieldOf("container").forGetter(CrockRecipe::container),
					ExtraCodecs.POSITIVE_INT.optionalFieldOf("time", DEFAULT_TIME).forGetter(CrockRecipe::time),
					ItemStackTemplate.CODEC.fieldOf("result").forGetter(CrockRecipe::result)
			).apply(instance, CrockRecipe::new)),
			StreamCodec.composite(
					Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), CrockRecipe::ingredients,
					ItemStackTemplate.STREAM_CODEC.apply(ByteBufCodecs::optional), CrockRecipe::container,
					ByteBufCodecs.VAR_INT, CrockRecipe::time,
					ItemStackTemplate.STREAM_CODEC, CrockRecipe::result,
					CrockRecipe::new));

	@Override
	public ItemStack assemble(Input input) {
		return this.result.create();
	}

	@Override
	public RecipeSerializer<CrockRecipe> getSerializer() {
		return SERIALIZER;
	}

	@Override
	public RecipeType<CrockRecipe> getType() {
		return ModRecipes.FERMENTING;
	}
}
