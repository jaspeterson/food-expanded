package io.github.jaspeterson.pasturepantry.kitchen;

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
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

/** One thing that turns into another after some time, in ticks. */
public record TimedRecipe(Kind kind, Ingredient ingredient, int time, ItemStackTemplate result)
		implements HandRecipe<SingleRecipeInput> {
	public enum Kind {
		/** In a brick oven, for 20 seconds by default. */
		BAKING(400),
		/** On an aging shelf, for one day by default. */
		AGING(24000),
		/** On a drying rack, for 5 minutes by default. */
		DRYING(6000),
		/** On a drying rack over a campfire, for 2 minutes by default. */
		SMOKING(2400);

		public final RecipeSerializer<TimedRecipe> serializer;

		Kind(int defaultTime) {
			this.serializer = new RecipeSerializer<>(
					RecordCodecBuilder.mapCodec(instance -> instance.group(
							Ingredient.CODEC.fieldOf("ingredient").forGetter(TimedRecipe::ingredient),
							ExtraCodecs.POSITIVE_INT.optionalFieldOf("time", defaultTime).forGetter(TimedRecipe::time),
							ItemStackTemplate.CODEC.fieldOf("result").forGetter(TimedRecipe::result)
					).apply(instance, (ingredient, time, result) -> new TimedRecipe(this, ingredient, time, result))),
					StreamCodec.composite(
							Ingredient.CONTENTS_STREAM_CODEC, TimedRecipe::ingredient,
							ByteBufCodecs.VAR_INT, TimedRecipe::time,
							ItemStackTemplate.STREAM_CODEC, TimedRecipe::result,
							(ingredient, time, result) -> new TimedRecipe(this, ingredient, time, result)));
		}

		private RecipeType<TimedRecipe> type() {
			return switch (this) {
				case BAKING -> ModRecipes.BAKING;
				case AGING -> ModRecipes.AGING;
				case DRYING -> ModRecipes.DRYING;
				case SMOKING -> ModRecipes.SMOKING;
			};
		}

		public Optional<TimedRecipe> find(Level level, ItemStack stack) {
			return stack.isEmpty() ? Optional.empty()
					: HandRecipe.all(level, this.type()).filter(recipe -> recipe.ingredient.test(stack)).findFirst();
		}
	}

	@Override
	public boolean matches(SingleRecipeInput input, Level level) {
		return this.ingredient.test(input.item());
	}

	@Override
	public ItemStack assemble(SingleRecipeInput input) {
		return this.result.create();
	}

	@Override
	public RecipeSerializer<TimedRecipe> getSerializer() {
		return this.kind.serializer;
	}

	@Override
	public RecipeType<TimedRecipe> getType() {
		return this.kind.type();
	}
}
