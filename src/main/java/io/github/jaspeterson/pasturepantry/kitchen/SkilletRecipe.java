package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.List;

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
import net.minecraft.world.level.Level;

/**
 * Food fried in a skillet. A recipe with a single ingredient, such as a steak, can be cooked several at a time.
 *
 * @param time   ticks for each side, not counting the wait for a flip
 * @param result what one round makes, or what each piece makes when there is a single ingredient
 */
public record SkilletRecipe(List<Ingredient> ingredients, int time, ItemStackTemplate result) implements CookwareRecipe {
	/** The most that fits in the pan. */
	public static final int MAX_INGREDIENTS = 4;
	private static final int DEFAULT_TIME = 160;

	public static final RecipeSerializer<SkilletRecipe> SERIALIZER = new RecipeSerializer<>(
			RecordCodecBuilder.mapCodec(instance -> instance.group(
					Ingredient.CODEC.listOf(1, MAX_INGREDIENTS).fieldOf("ingredients").forGetter(SkilletRecipe::ingredients),
					ExtraCodecs.intRange(1, 72000).optionalFieldOf("time", DEFAULT_TIME).forGetter(SkilletRecipe::time),
					ItemStackTemplate.CODEC.fieldOf("result").forGetter(SkilletRecipe::result)
			).apply(instance, SkilletRecipe::new)),
			StreamCodec.composite(
					Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), SkilletRecipe::ingredients,
					ByteBufCodecs.VAR_INT, SkilletRecipe::time,
					ItemStackTemplate.STREAM_CODEC, SkilletRecipe::result,
					SkilletRecipe::new));

	private boolean cooksByThePiece() {
		return this.ingredients.size() == 1;
	}

	@Override
	public boolean canUse(List<ItemStack> items) {
		return this.cooksByThePiece() ? items.stream().allMatch(this.ingredients.getFirst()) : CookwareRecipe.super.canUse(items);
	}

	@Override
	public boolean matches(Input input, Level level) {
		return this.cooksByThePiece() ? !input.items().isEmpty() && this.canUse(input.items())
				: CookwareRecipe.super.matches(input, level);
	}

	@Override
	public ItemStack assemble(Input input) {
		ItemStack made = this.result.create();
		if (this.cooksByThePiece()) {
			made.setCount(made.getCount() * input.size());
		}
		return made;
	}

	@Override
	public RecipeSerializer<SkilletRecipe> getSerializer() {
		return SERIALIZER;
	}

	@Override
	public RecipeType<SkilletRecipe> getType() {
		return ModRecipes.SKILLET;
	}
}
