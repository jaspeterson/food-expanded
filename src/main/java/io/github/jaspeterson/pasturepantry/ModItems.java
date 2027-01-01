package io.github.jaspeterson.pasturepantry;

import java.util.List;
import java.util.function.Function;

import io.github.jaspeterson.pasturepantry.care.GroomingBrushItem;
import io.github.jaspeterson.pasturepantry.cookbook.CookbookItem;
import io.github.jaspeterson.pasturepantry.farming.CuttingItem;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

/** Food values and effect lengths follow the balance table in docs/DESIGN.md. */
public final class ModItems {
	private static final int MINUTE = 1200;

	/** Shows every dish and how to make it. */
	public static final Item COOKBOOK = register("cookbook", properties -> new CookbookItem(ModBlocks.COOKBOOK, properties),
			new Item.Properties().stacksTo(1));
	public static final Item KITCHEN_KNIFE = register("kitchen_knife", Item::new,
			new Item.Properties().sword(ToolMaterial.IRON, 1.0F, -2.0F));

	/** Slower than a knife but heavier. Animals killed with it leave a carcass. */
	public static final Item CLEAVER = register("cleaver", Item::new,
			new Item.Properties().sword(ToolMaterial.IRON, 4.0F, -3.0F));

	// Crops and seeds
	public static final Item TOMATO = register("tomato", Item::new, produce(2, 0.3F));
	public static final Item TOMATO_SEEDS = registerSeed("tomato_seeds", ModBlocks.TOMATOES, seed());
	public static final Item ONION = registerSeed("onion", ModBlocks.ONIONS, produce(2, 0.3F));
	public static final Item CABBAGE = register("cabbage", Item::new, produce(3, 0.3F));
	public static final Item CABBAGE_SEEDS = registerSeed("cabbage_seeds", ModBlocks.CABBAGES, seed());
	public static final Item GARLIC = registerSeed("garlic", ModBlocks.GARLIC, produce(1, 0.3F));
	public static final Item CORN = register("corn", Item::new, produce(2, 0.3F));
	public static final Item CORN_KERNELS = registerSeed("corn_kernels", ModBlocks.CORN, seed());
	public static final Item RICE = registerSeed("rice", ModBlocks.RICE, seed());
	public static final Item CHILI_PEPPER = register("chili_pepper", Item::new, produce(1, 0.3F));
	public static final Item CHILI_PEPPER_SEEDS = registerSeed("chili_pepper_seeds", ModBlocks.CHILI_PEPPERS, seed());
	public static final Item STRAWBERRY = register("strawberry", Item::new, produce(2, 0.3F));
	public static final Item STRAWBERRY_SEEDS = registerSeed("strawberry_seeds", ModBlocks.STRAWBERRIES, seed());
	public static final Item SOYBEANS = registerSeed("soybeans", ModBlocks.SOYBEANS, seed());
	public static final Item GRAPES = register("grapes", Item::new, produce(2, 0.3F));
	/** Planted at the foot of a trellis. */
	public static final Item GRAPE_SEEDS = register("grape_seeds", Item::new, seed());
	/** Too bitter to eat until they are cured. */
	public static final Item OLIVES = register("olives", Item::new, new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));
	public static final Item LEMON = register("lemon", Item::new, produce(1, 0.3F));
	public static final Item CHERRIES = register("cherries", Item::new, produce(2, 0.3F));
	public static final Item OLIVE_CUTTING = register("olive_cutting", properties -> new CuttingItem(ModBlocks.OLIVE_SAPLING, properties), seed());
	public static final Item LEMON_CUTTING = register("lemon_cutting", properties -> new CuttingItem(ModBlocks.LEMON_SAPLING, properties), seed());
	public static final Item APPLE_CUTTING = register("apple_cutting", properties -> new CuttingItem(ModBlocks.APPLE_SAPLING, properties), seed());
	public static final Item SWEET_CHERRY_CUTTING = register("sweet_cherry_cutting",
			properties -> new CuttingItem(ModBlocks.SWEET_CHERRY_SAPLING, properties), seed());

	// Prepared by hand
	public static final Item FLOUR = register("flour", Item::new, new Item.Properties());
	public static final Item WHEAT_DOUGH = register("wheat_dough", Item::new, new Item.Properties());
	public static final Item RAW_PASTA = register("raw_pasta", Item::new, new Item.Properties());
	public static final Item PUMPKIN_SLICE = register("pumpkin_slice", Item::new, produce(2, 0.3F));

	// Put together by hand, then cooked on a grill or in an oven
	public static final Item RAW_GARDEN_SKEWER = register("raw_garden_skewer", Item::new,
			new Item.Properties().craftRemainder(Items.STICK));
	public static final Item UNBAKED_COBBLER = register("unbaked_cobbler", Item::new, new Item.Properties().stacksTo(16));
	public static final Item UNBAKED_POT_PIE = register("unbaked_pot_pie", Item::new, new Item.Properties());
	public static final Item UNCOOKED_ROAST = register("uncooked_roast", Item::new, new Item.Properties().stacksTo(16));

	public static final Item UNBAKED_PIZZA = register("unbaked_pizza", Item::new, new Item.Properties());

	/** Greases a skillet. */
	public static final Item COOKING_OIL = register("cooking_oil", Item::new,
			new Item.Properties().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));

	public static final Item UNBAKED_FOCACCIA = register("unbaked_focaccia", Item::new, new Item.Properties());
	public static final Item UNBAKED_CHERRY_PIE = register("unbaked_cherry_pie", Item::new, new Item.Properties());
	public static final Item UNBAKED_MACARONI = register("unbaked_macaroni", Item::new, new Item.Properties().stacksTo(16));
	public static final Item UNBAKED_SHORTCAKE = register("unbaked_shortcake", Item::new, new Item.Properties());

	// Fermented in a crock
	public static final Item SAUERKRAUT = registerDish("sauerkraut", new Item.Properties().food(food(3, 0.6F)));
	public static final Item KIMCHI = registerDish("kimchi", new Item.Properties().food(food(4, 0.6F)));
	public static final Item CURED_OLIVES = registerDish("cured_olives", new Item.Properties().food(food(3, 0.6F)));
	/** Pink from the beetroot. */
	public static final Item PICKLED_QUAIL_EGGS = registerDish("pickled_quail_eggs", new Item.Properties().food(food(6, 0.6F)));
	public static final Item SOY_SAUCE = register("soy_sauce", Item::new,
			new Item.Properties().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));

	// Preserves, which also go on toast
	public static final Item STRAWBERRY_JAM = registerDish("strawberry_jam", preserve());
	public static final Item GRAPE_JELLY = registerDish("grape_jelly", preserve());
	public static final Item LEMON_MARMALADE = registerDish("lemon_marmalade", preserve());
	public static final Item CHERRY_JAM = registerDish("cherry_jam", preserve());

	// Dairy
	public static final Item BUTTER = register("butter", Item::new, new Item.Properties());
	public static final Item CHEESE_CURDS = register("cheese_curds", Item::new, new Item.Properties().food(food(2, 0.3F)));
	public static final Item FRESH_CHEESE_WHEEL = register("fresh_cheese_wheel", Item::new, new Item.Properties().stacksTo(16));
	public static final Item AGED_CHEESE_WHEEL = register("aged_cheese_wheel", Item::new, new Item.Properties().stacksTo(16));
	public static final Item FRESH_CHEESE = register("fresh_cheese", Item::new, new Item.Properties().food(food(3, 0.6F)));
	public static final Item AGED_CHEESE = register("aged_cheese", Item::new, new Item.Properties().food(food(5, 0.8F)));

	// Butchery
	public static final Item COW_CARCASS = register("cow_carcass", Item::new, bigCarcass());
	public static final Item PIG_CARCASS = register("pig_carcass", Item::new, bigCarcass());
	public static final Item SHEEP_CARCASS = register("sheep_carcass", Item::new,
			bigCarcass().component(ModComponents.FLEECE, Items.WOOL.white().builtInRegistryHolder()));
	public static final Item CHICKEN_CARCASS = register("chicken_carcass", Item::new, smallCarcass());
	public static final Item RABBIT_CARCASS = register("rabbit_carcass", Item::new, smallCarcass());
	public static final Item DUCK_CARCASS = register("duck_carcass", Item::new, smallCarcass());
	public static final Item TURKEY_CARCASS = register("turkey_carcass", Item::new, smallCarcass());
	public static final Item DEER_CARCASS = register("deer_carcass", Item::new, bigCarcass());
	public static final Item SIDE_OF_BEEF = register("side_of_beef", Item::new, side());
	public static final Item SIDE_OF_PORK = register("side_of_pork", Item::new, side());
	public static final Item SIDE_OF_LAMB = register("side_of_lamb", Item::new, side());
	public static final Item SIDE_OF_VENISON = register("side_of_venison", Item::new, side());
	/** Dries into leather. */
	public static final Item RAW_HIDE = register("raw_hide", Item::new, new Item.Properties());
	public static final Item ANIMAL_FAT = register("animal_fat", Item::new, new Item.Properties());
	/** Greases a skillet as well as oil. */
	public static final Item LARD = register("lard", Item::new, new Item.Properties());
	public static final Item RAW_RIBS = register("raw_ribs", Item::new, new Item.Properties().food(food(3, 0.3F)));
	public static final Item PORK_BELLY = register("pork_belly", Item::new, new Item.Properties().food(food(3, 0.3F)));
	public static final Item RAW_HAM = register("raw_ham", Item::new, new Item.Properties().stacksTo(16));
	public static final Item RAW_SAUSAGE = register("raw_sausage", Item::new, new Item.Properties().food(food(2, 0.3F)));
	public static final Item SMOKED_HAM = register("smoked_ham", Item::new, new Item.Properties().stacksTo(16));
	public static final Item UNBAKED_GLAZED_HAM = register("unbaked_glazed_ham", Item::new, new Item.Properties().stacksTo(16));

	/** Brushed once a day, an animal feels better and doesn't have to wait as long. */
	public static final Item GROOMING_BRUSH = register("grooming_brush", GroomingBrushItem::new, new Item.Properties().durability(128));

	// Animals
	public static final Item DUCK_SPAWN_EGG = register("duck_spawn_egg", SpawnEggItem::new, new Item.Properties().spawns(ModEntities.DUCK));
	/** Works in every recipe that takes an egg. */
	public static final Item DUCK_EGG = register("duck_egg", Item::new, new Item.Properties().stacksTo(16));
	public static final Item RAW_DUCK = register("raw_duck", Item::new, new Item.Properties().food(food(2, 0.3F)));
	public static final Item COOKED_DUCK = registerDish("cooked_duck", new Item.Properties().food(food(7, 0.7F)));

	public static final Item TURKEY_SPAWN_EGG = register("turkey_spawn_egg", SpawnEggItem::new, new Item.Properties().spawns(ModEntities.TURKEY));
	public static final Item RAW_TURKEY = register("raw_turkey", Item::new, new Item.Properties().food(food(3, 0.3F)));
	public static final Item COOKED_TURKEY = registerDish("cooked_turkey", new Item.Properties().food(food(7, 0.7F)));
	/** A whole bird, stuffed and ready for the oven. */
	public static final Item UNCOOKED_TURKEY = register("uncooked_turkey", Item::new, new Item.Properties().stacksTo(16));

	public static final Item QUAIL_SPAWN_EGG = register("quail_spawn_egg", SpawnEggItem::new, new Item.Properties().spawns(ModEntities.QUAIL));
	/** Small, but as good as any other egg. */
	public static final Item QUAIL_EGG = register("quail_egg", Item::new, new Item.Properties().stacksTo(16));
	public static final Item RAW_QUAIL = register("raw_quail", Item::new, new Item.Properties().food(food(2, 0.3F)));
	public static final Item COOKED_QUAIL = registerDish("cooked_quail", new Item.Properties().food(food(5, 0.7F)));

	public static final Item DEER_SPAWN_EGG = register("deer_spawn_egg", SpawnEggItem::new, new Item.Properties().spawns(ModEntities.DEER));
	public static final Item RAW_VENISON = register("raw_venison", Item::new, new Item.Properties().food(food(3, 0.3F)));
	public static final Item COOKED_VENISON = registerDish("cooked_venison", new Item.Properties().food(food(8, 0.8F)));

	public static final Item CRAB_SPAWN_EGG = register("crab_spawn_egg", SpawnEggItem::new, new Item.Properties().spawns(ModEntities.CRAB));
	public static final Item RAW_CRAB = register("raw_crab", Item::new, new Item.Properties().food(food(2, 0.3F)));
	public static final Item COOKED_CRAB = registerDish("cooked_crab", new Item.Properties().food(food(6, 0.7F)));
	public static final Item RAW_SHRIMP = register("raw_shrimp", Item::new, new Item.Properties().food(food(1, 0.3F)));
	public static final Item COOKED_SHRIMP = registerDish("cooked_shrimp", new Item.Properties().food(food(4, 0.6F)));

	// Meals, served in a bowl
	public static final Item REEF_PAELLA = registerDish("reef_paella", bowl(food(14, 0.7F), eat(hearty(5))));
	public static final Item RABBIT_RAGU = registerDish("rabbit_ragu", bowl(food(14, 0.7F), eat(hearty(5))));
	public static final Item CRIMSON_CURRY = registerDish("crimson_curry", bowl(food(14, 0.7F),
			eat(hearty(4), effect(MobEffects.FIRE_RESISTANCE, 600))));
	public static final Item BAMBOO_PORK_STIR_FRY = registerDish("bamboo_pork_stir_fry", bowl(food(12, 0.7F), eat(hearty(3))));
	public static final Item BORSCHT = registerDish("borscht", bowl(food(12, 0.7F), eat(hearty(3))));

	public static final Item BONE_BROTH = registerDish("bone_broth", bowl(food(6, 0.8F),
			eat(effect(MobEffects.REGENERATION, 200))).craftRemainder(Items.BOWL));
	public static final Item SUNDAY_ROAST = registerDish("sunday_roast", bowl(food(14, 0.7F), eat(hearty(5))));
	public static final Item FARMHOUSE_CHILI = registerDish("farmhouse_chili", bowl(food(14, 0.7F), eat(hearty(5))));
	public static final Item LEMON_SHRIMP_PASTA = registerDish("lemon_shrimp_pasta", bowl(food(14, 0.7F), eat(hearty(5))));
	public static final Item FRENCH_ONION_SOUP = registerDish("french_onion_soup", bowl(food(14, 0.7F), eat(hearty(5))));
	public static final Item BAKED_MACARONI = registerDish("baked_macaroni", bowl(food(14, 0.7F), eat(hearty(4))));
	public static final Item HUNTERS_STEW = registerDish("hunters_stew", bowl(food(12, 0.7F), eat(hearty(3))));
	public static final Item VENISON_STEAK_WITH_CHERRY_SAUCE = registerDish("venison_steak_with_cherry_sauce",
			new Item.Properties().food(food(12, 0.7F), eat(hearty(3))));
	/** Plain, as a side or to cook with. */
	public static final Item COOKED_RICE = registerDish("cooked_rice", bowl(food(5, 0.6F), eat()).craftRemainder(Items.BOWL));
	public static final Item KIMCHI_FRIED_RICE = registerDish("kimchi_fried_rice", bowl(food(12, 0.7F), eat(hearty(3))));
	public static final Item HARVEST_POT_PIE = registerDish("harvest_pot_pie",
			new Item.Properties().food(food(12, 0.7F), eat(hearty(3))));

	/** A thick slice. One ham makes enough for the whole table. */
	public static final Item GLAZED_HAM = registerDish("glazed_ham", new Item.Properties().food(food(12, 0.7F), eat(hearty(3))));

	/** A serving. One bird is enough for the whole table. */
	public static final Item ROAST_TURKEY = registerDish("roast_turkey", new Item.Properties().food(food(14, 0.7F), eat(hearty(4))));

	/** A heap for the whole table, eaten with the fingers. */
	public static final Item CRAB_BOIL = registerDish("crab_boil", new Item.Properties().food(food(12, 0.7F), eat(hearty(4))));

	// Snacks, eaten by hand
	public static final Item GARDEN_SKEWER = registerDish("garden_skewer",
			new Item.Properties().food(food(8, 0.7F)).usingConvertsTo(Items.STICK));
	public static final Item FRIED_EGG = registerDish("fried_egg", new Item.Properties().food(food(5, 0.6F)));
	public static final Item ROASTED_CORN = registerDish("roasted_corn", new Item.Properties().food(food(6, 0.6F)));
	public static final Item CACTUS_BEEF_WRAP = registerDish("cactus_beef_wrap", new Item.Properties().food(food(10, 0.7F)));
	public static final Item POTATO_PANCAKES = registerDish("potato_pancakes", new Item.Properties().food(food(7, 0.6F)));

	public static final Item GRILLED_CHEESE = registerDish("grilled_cheese", new Item.Properties().food(food(8, 0.7F)));
	public static final Item GARDEN_PIZZA = registerDish("garden_pizza", new Item.Properties().food(food(9, 0.7F)));

	public static final Item BACON_AND_EGGS = registerDish("bacon_and_eggs", new Item.Properties().food(food(10, 0.7F)));
	public static final Item SAUSAGE_HASH = registerDish("sausage_hash", new Item.Properties().food(food(10, 0.7F)));
	public static final Item GRILLED_RIBS = registerDish("grilled_ribs",
			new Item.Properties().food(food(9, 0.8F)).usingConvertsTo(Items.BONE));
	public static final Item SMOKED_SAUSAGE = registerDish("smoked_sausage", new Item.Properties().food(food(8, 0.8F)));
	public static final Item SAUSAGE = registerDish("sausage", new Item.Properties().food(food(6, 0.7F)));
	public static final Item HAM_SLICE = registerDish("ham_slice", new Item.Properties().food(food(5, 0.8F)));
	/** Smoked, but better once it is fried. */
	public static final Item BACON = registerDish("bacon", new Item.Properties().food(food(3, 0.6F)));
	public static final Item CRISPY_BACON = registerDish("crispy_bacon", new Item.Properties().food(food(5, 0.8F)));
	public static final Item SCOTCH_EGGS = registerDish("scotch_eggs", new Item.Properties().food(food(9, 0.7F)));
	public static final Item TERIYAKI_DUCK = registerDish("teriyaki_duck", new Item.Properties().food(food(10, 0.7F)));
	public static final Item SAUSAGE_AND_SAUERKRAUT = registerDish("sausage_and_sauerkraut", new Item.Properties().food(food(10, 0.7F)));
	public static final Item OLIVE_FOCACCIA = registerDish("olive_focaccia", new Item.Properties().food(food(8, 0.7F)));
	public static final Item JAM_TOAST = registerDish("jam_toast", new Item.Properties().food(food(7, 0.6F)));
	/** Quick to eat on the road. */
	public static final Item JERKY = registerDish("jerky", new Item.Properties().food(food(4, 0.8F),
			Consumables.defaultFood().consumeSeconds(0.8F).build()));

	// Sweets and drinks
	public static final Item APPLE_BERRY_COBBLER = registerDish("apple_berry_cobbler", bowl(food(7, 0.5F),
			eat(effect(MobEffects.SPEED, 600))));
	public static final Item CHERRY_PIE = registerDish("cherry_pie", new Item.Properties().food(food(7, 0.5F)));
	public static final Item STRAWBERRY_SHORTCAKE = registerDish("strawberry_shortcake", new Item.Properties().food(food(7, 0.5F),
			eat(effect(MobEffects.JUMP_BOOST, 600))));
	public static final Item FRUIT_SALAD = registerDish("fruit_salad", bowl(food(7, 0.5F), Consumables.DEFAULT_FOOD));
	public static final Item LEMONADE = registerDish("lemonade", glass(new Item.Properties().component(DataComponents.CONSUMABLE,
			withEffects(Consumables.defaultDrink(), effect(MobEffects.SPEED, MINUTE)))));
	public static final Item CHORUS_SORBET = registerDish("chorus_sorbet", glass(new Item.Properties().food(
			new FoodProperties.Builder().nutrition(5).saturationModifier(0.4F).alwaysEdible().build(),
			eat(effect(MobEffects.SLOW_FALLING, 200)))));
	public static final Item PUMPKIN_SPICE_HOT_CHOCOLATE = registerDish("pumpkin_spice_hot_chocolate", glass(
			new Item.Properties().component(DataComponents.CONSUMABLE,
					withEffects(Consumables.defaultDrink(), effect(MobEffects.HASTE, MINUTE)))));

	private ModItems() {
	}

	/** Loads this class, which registers everything in it. */
	public static void init() {
	}

	private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, PasturePantry.id(name));
		Item item = Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
		ModTab.add(item);
		return item;
	}

	private static Item registerDish(String name, Item.Properties properties) {
		return register(name, DishItem::new, properties);
	}

	/** An item that plants a crop. */
	private static Item registerSeed(String name, Block crop, Item.Properties properties) {
		return register(name, seedProperties -> new BlockItem(crop, seedProperties), properties.useItemDescriptionPrefix());
	}

	/** An animal that has to hang on a hook first. */
	private static Item.Properties bigCarcass() {
		return new Item.Properties().stacksTo(1);
	}

	/** A bird or rabbit, which goes straight onto the butcher's block. */
	private static Item.Properties smallCarcass() {
		return new Item.Properties().stacksTo(2);
	}

	/** What is left of a big carcass without its hide. */
	private static Item.Properties side() {
		return new Item.Properties().stacksTo(4);
	}

	private static Item.Properties seed() {
		return new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW);
	}

	private static Item.Properties produce(int nutrition, float saturation) {
		return new Item.Properties().food(food(nutrition, saturation)).compostable(ContextIntProviders.COMPOSTABLE_MEDIUM);
	}

	private static Item.Properties bowl(FoodProperties food, Consumable consumable) {
		return new Item.Properties().food(food, consumable).usingConvertsTo(Items.BOWL).stacksTo(16);
	}

	private static Item.Properties glass(Item.Properties properties) {
		return properties.usingConvertsTo(Items.GLASS_BOTTLE).stacksTo(16);
	}

	private static Item.Properties preserve() {
		return glass(new Item.Properties().food(food(4, 0.4F))).craftRemainder(Items.GLASS_BOTTLE);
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

	private static MobEffectInstance hearty(int minutes) {
		return effect(ModEffects.HEARTY, minutes * MINUTE);
	}

	private static MobEffectInstance effect(Holder<MobEffect> effect, int ticks) {
		return new MobEffectInstance(effect, ticks);
	}
}
