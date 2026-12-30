package io.github.jaspeterson.pasturepantry;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.item.ConsumableItem;

/**
 * Food values follow Farmer's Delight's tiers: 12/0.8 for simple meals, 14/0.75 for the most involved ones,
 * and Nourishment that lasts longer the more a dish asks for.
 */
public final class ModItems {
	/** Every item in creative tab order. */
	private static final List<Item> ALL = new ArrayList<>();

	// Meals, served in a bowl
	public static final Item REEF_PAELLA = register("reef_paella", bowl(food(14, 0.75F),
			eat(FoodValues.nourishment(FoodValues.LONG_DURATION))));
	public static final Item RABBIT_RAGU = register("rabbit_ragu", bowl(food(14, 0.75F),
			eat(FoodValues.nourishment(FoodValues.LONG_DURATION))));
	public static final Item CRIMSON_CURRY = register("crimson_curry", bowl(food(14, 0.75F),
			eat(FoodValues.nourishment(FoodValues.MEDIUM_DURATION), effect(MobEffects.FIRE_RESISTANCE, 600))));
	public static final Item BAMBOO_PORK_STIR_FRY = register("bamboo_pork_stir_fry", bowl(food(12, 0.8F),
			eat(FoodValues.nourishment(FoodValues.MEDIUM_DURATION))));
	public static final Item BORSCHT = register("borscht", bowl(food(12, 0.8F),
			eat(FoodValues.nourishment(FoodValues.MEDIUM_DURATION))));

	// Snacks, eaten by hand
	public static final Item CACTUS_BEEF_WRAP = register("cactus_beef_wrap",
			new Item.Properties().food(food(10, 0.8F)));
	public static final Item POTATO_PANCAKES = register("potato_pancakes",
			new Item.Properties().food(food(8, 0.8F)));

	// Sweets and drinks
	public static final Item APPLE_BERRY_COBBLER = register("apple_berry_cobbler", bowl(food(7, 0.6F),
			eat(effect(MobEffects.SPEED, 600))));
	public static final Item CHORUS_SORBET = register("chorus_sorbet", glass(
			new FoodProperties.Builder().nutrition(5).saturationModifier(0.4F).alwaysEdible().build(),
			eat(effect(MobEffects.SLOW_FALLING, 200))));
	public static final Item PUMPKIN_SPICE_HOT_CHOCOLATE = register("pumpkin_spice_hot_chocolate", new Item.Properties()
			.component(DataComponents.CONSUMABLE,
					withEffects(Consumables.defaultDrink(), effect(MobEffects.HASTE, 1200)))
			.craftRemainder(Items.GLASS_BOTTLE)
			.stacksTo(16));

	private ModItems() {
	}

	public static void init() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, PasturePantry.id("pasture_pantry"),
				FabricCreativeModeTab.builder()
						.title(Component.translatable("itemGroup.pasture_pantry"))
						.icon(() -> new ItemStack(REEF_PAELLA))
						.displayItems((parameters, output) -> ALL.forEach(output::accept))
						.build());
	}

	static void addToTab(Item item) {
		ALL.add(item);
	}

	private static Item register(String name, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, PasturePantry.id(name));
		// ConsumableItem returns the bowl or bottle and lists the food's effects in the tooltip.
		Item item = Registry.register(BuiltInRegistries.ITEM, key, new ConsumableItem(properties.setId(key), true));
		addToTab(item);
		return item;
	}

	private static Item.Properties bowl(FoodProperties food, Consumable consumable) {
		return new Item.Properties().food(food, consumable).craftRemainder(Items.BOWL).stacksTo(16);
	}

	private static Item.Properties glass(FoodProperties food, Consumable consumable) {
		return new Item.Properties().food(food, consumable).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16);
	}

	private static FoodProperties food(int nutrition, float saturation) {
		return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
	}

	private static Consumable eat(MobEffectInstance... effects) {
		return withEffects(Consumables.defaultFood(), effects);
	}

	private static Consumable withEffects(Consumable.Builder builder, MobEffectInstance... effects) {
		return builder.onConsume(new ApplyStatusEffectsConsumeEffect(List.of(effects))).build();
	}

	private static MobEffectInstance effect(Holder<MobEffect> effect, int ticks) {
		return new MobEffectInstance(effect, ticks);
	}
}
