package io.github.jaspeterson.pasturepantry.kitchen;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;

/**
 * The bonus for cooking something just right: it is more filling and says so. Everything is kept on the item itself,
 * so it works for any food, including vanilla's.
 */
public enum CookingBonus {
	GOLDEN_BROWN("golden_brown"), FLAME_GRILLED("flame_grilled");

	private static final int EXTRA_HUNGER = 2;
	private static final float SATURATION_BOOST = 1.25F;

	private final Component label;

	CookingBonus(String name) {
		this.label = Component.translatable("tooltip.pasture_pantry." + name)
				.withStyle(style -> style.withColor(ChatFormatting.GOLD).withItalic(false));
	}

	/** Adds the bonus to the food. Does nothing to things that aren't eaten. */
	public void apply(ItemStack stack) {
		FoodProperties food = stack.get(DataComponents.FOOD);
		if (food != null) {
			stack.set(DataComponents.FOOD, new FoodProperties(food.nutrition() + EXTRA_HUNGER,
					food.saturation() * SATURATION_BOOST, food.canAlwaysEat()));
			stack.set(DataComponents.LORE, stack.getOrDefault(DataComponents.LORE, ItemLore.EMPTY).withLineAdded(this.label));
		}
	}
}
