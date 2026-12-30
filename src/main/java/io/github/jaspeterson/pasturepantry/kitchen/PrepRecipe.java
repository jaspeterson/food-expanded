package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.List;
import java.util.Optional;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.github.jaspeterson.pasturepantry.ModRecipes;
import io.github.jaspeterson.pasturepantry.ModTags;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

/**
 * Food prepared by hand, on a kitchen counter or in a machine such as a millstone.
 *
 * @param count  how many of the ingredient each result takes
 * @param clicks how many times to use the tool on it
 * @param extras what else comes off along with the result
 */
public record PrepRecipe(Ingredient ingredient, int count, Tool tool, int clicks, ItemStackTemplate result,
		List<ItemStackTemplate> extras)
		implements HandRecipe<SingleRecipeInput> {
	public enum Tool implements StringRepresentable {
		/** On a counter. */
		KNIFE("knife"), HANDS("hands"),
		/** In the block with the same name. */
		MILLSTONE("millstone"), CHURN("butter_churn"), PRESS("cheese_press"),
		/** On a butcher's block. */
		CLEAVER("cleaver"),
		/** With a knife, on something hanging from a hook. */
		HOOK("hanging_hook");

		static final Codec<Tool> CODEC = StringRepresentable.fromEnum(Tool::values);

		private final String name;

		Tool(String name) {
			this.name = name;
		}

		@Override
		public String getSerializedName() {
			return this.name;
		}

		/** Whether this is the tool to hold. The rest are used with an empty hand. */
		boolean isHeldAs(ItemStack stack) {
			return switch (this) {
				case KNIFE, HOOK -> stack.is(ModTags.KNIVES);
				case CLEAVER -> stack.is(ModTags.CLEAVERS);
				default -> false;
			};
		}
	}

	public static final RecipeSerializer<PrepRecipe> SERIALIZER = new RecipeSerializer<>(
			RecordCodecBuilder.mapCodec(instance -> instance.group(
					Ingredient.CODEC.fieldOf("ingredient").forGetter(PrepRecipe::ingredient),
					ExtraCodecs.intRange(1, 64).optionalFieldOf("count", 1).forGetter(PrepRecipe::count),
					Tool.CODEC.fieldOf("tool").forGetter(PrepRecipe::tool),
					ExtraCodecs.intRange(1, 64).optionalFieldOf("clicks", 3).forGetter(PrepRecipe::clicks),
					ItemStackTemplate.CODEC.fieldOf("result").forGetter(PrepRecipe::result),
					ItemStackTemplate.CODEC.listOf().optionalFieldOf("extras", List.of()).forGetter(PrepRecipe::extras)
			).apply(instance, PrepRecipe::new)),
			StreamCodec.composite(
					Ingredient.CONTENTS_STREAM_CODEC, PrepRecipe::ingredient,
					ByteBufCodecs.VAR_INT, PrepRecipe::count,
					ByteBufCodecs.VAR_INT.map(index -> Tool.values()[index], Tool::ordinal), PrepRecipe::tool,
					ByteBufCodecs.VAR_INT, PrepRecipe::clicks,
					ItemStackTemplate.STREAM_CODEC, PrepRecipe::result,
					ItemStackTemplate.STREAM_CODEC.apply(ByteBufCodecs.list()), PrepRecipe::extras,
					PrepRecipe::new));

	/** The recipe for an item with one of these tools, whether or not there are enough of it. */
	public static Optional<PrepRecipe> find(Level level, ItemStack stack, Tool... tools) {
		return stack.isEmpty() ? Optional.empty() : HandRecipe.all(level, ModRecipes.PREP)
				.filter(recipe -> List.of(tools).contains(recipe.tool) && recipe.ingredient.test(stack)).findFirst();
	}

	public List<ItemStack> createExtras() {
		return this.extras.stream().map(ItemStackTemplate::create).toList();
	}

	@Override
	public boolean matches(SingleRecipeInput input, Level level) {
		return this.ingredient.test(input.item()) && input.item().getCount() >= this.count;
	}

	@Override
	public ItemStack assemble(SingleRecipeInput input) {
		return this.result.create();
	}

	@Override
	public RecipeSerializer<PrepRecipe> getSerializer() {
		return SERIALIZER;
	}

	@Override
	public RecipeType<PrepRecipe> getType() {
		return ModRecipes.PREP;
	}
}
