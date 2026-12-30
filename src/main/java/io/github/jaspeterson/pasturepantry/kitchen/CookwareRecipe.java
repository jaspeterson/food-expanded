package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.List;
import java.util.Optional;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

/** Food cooked in a pot or pan, with ingredients added one at a time in any order. */
public interface CookwareRecipe extends HandRecipe<CookwareRecipe.Input> {
	record Input(List<ItemStack> items) implements RecipeInput {
		@Override
		public ItemStack getItem(int index) {
			return this.items.get(index);
		}

		@Override
		public int size() {
			return this.items.size();
		}
	}

	List<Ingredient> ingredients();

	/** The recipe that these ingredients complete. */
	static <R extends CookwareRecipe> Optional<R> find(Level level, RecipeType<R> type, List<ItemStack> items) {
		Input input = new Input(items);
		return HandRecipe.all(level, type).filter(recipe -> recipe.matches(input, level)).findFirst();
	}

	/** Whether these ingredients are part of some recipe, finished or not. */
	static <R extends CookwareRecipe> boolean leadsSomewhere(Level level, RecipeType<R> type, List<ItemStack> items) {
		return HandRecipe.all(level, type).anyMatch(recipe -> recipe.canUse(items));
	}

	/** Whether all of these could go into this recipe together. */
	default boolean canUse(List<ItemStack> items) {
		return canUse(this.ingredients(), items, 0, 0);
	}

	@Override
	default boolean matches(Input input, Level level) {
		return input.size() == this.ingredients().size() && this.canUse(input.items());
	}

	/**
	 * Whether every item from {@code next} on can fill a different ingredient. Tries each choice, since an item can
	 * fit more than one. {@code used} has a bit set for each ingredient already filled.
	 */
	private static boolean canUse(List<Ingredient> ingredients, List<ItemStack> items, int next, int used) {
		if (next == items.size()) {
			return true;
		}
		for (int i = 0; i < ingredients.size(); i++) {
			if ((used & 1 << i) == 0 && ingredients.get(i).test(items.get(next))
					&& canUse(ingredients, items, next + 1, used | 1 << i)) {
				return true;
			}
		}
		return false;
	}
}
