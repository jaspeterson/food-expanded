package io.github.jaspeterson.pasturepantry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public final class ModTags {
	/** Tools that cut food on a kitchen counter. Includes other mods' knives. */
	public static final TagKey<Item> KNIVES = TagKey.create(Registries.ITEM, PasturePantry.id("knives"));

	/** Tools that take whole carcasses and chop them on a butcher's block. */
	public static final TagKey<Item> CLEAVERS = TagKey.create(Registries.ITEM, PasturePantry.id("cleavers"));

	/** What animals usually drop that stays on the carcass instead. */
	public static final TagKey<Item> CARCASS_PARTS = TagKey.create(Registries.ITEM, PasturePantry.id("carcass_parts"));

	/** What ducks follow, and eat to have ducklings. */
	public static final TagKey<Item> DUCK_FOOD = TagKey.create(Registries.ITEM, PasturePantry.id("duck_food"));

	/** What turkeys follow, and eat to have poults. */
	public static final TagKey<Item> TURKEY_FOOD = TagKey.create(Registries.ITEM, PasturePantry.id("turkey_food"));

	/** What quail follow, and eat to calm down and have chicks. */
	public static final TagKey<Item> QUAIL_FOOD = TagKey.create(Registries.ITEM, PasturePantry.id("quail_food"));

	/** What brings crabs and shrimp into a trap. */
	public static final TagKey<Item> CRAB_TRAP_BAIT = TagKey.create(Registries.ITEM, PasturePantry.id("crab_trap_bait"));

	/** Where crabs and shrimp can be caught. */
	public static final TagKey<Biome> HAS_CRABS = TagKey.create(Registries.BIOME, PasturePantry.id("has_crabs"));

	/** What can be put in a trough. Each animal still only eats its own food. */
	public static final TagKey<Item> TROUGH_FEED = TagKey.create(Registries.ITEM, PasturePantry.id("trough_feed"));

	/** Animals that never let anyone brush them. */
	public static final TagKey<EntityType<?>> CANNOT_BE_BRUSHED = TagKey.create(Registries.ENTITY_TYPE, PasturePantry.id("cannot_be_brushed"));

	/** What food is served on. Everything on it counts toward the variety of a shared table. */
	public static final TagKey<Block> TABLEWARE = TagKey.create(Registries.BLOCK, PasturePantry.id("tableware"));

	/** Big, festive food that makes a table count for more. */
	public static final TagKey<Item> CENTERPIECES = TagKey.create(Registries.ITEM, PasturePantry.id("centerpieces"));

	/** Oil, butter, and other fats that grease a skillet. */
	public static final TagKey<Item> COOKING_FATS = TagKey.create(Registries.ITEM, PasturePantry.id("cooking_fats"));

	/** Cooking fats that last twice as long. */
	public static final TagKey<Item> RICH_COOKING_FATS = TagKey.create(Registries.ITEM, PasturePantry.id("rich_cooking_fats"));

	/** Butter, which every mod shares. */
	public static final TagKey<Item> BUTTER = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "foods/butter"));

	/** Cheese of any kind, which every mod shares. */
	public static final TagKey<Item> CHEESE = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "foods/cheese"));

	/** Cookware that a campfire's smoke doesn't get through. */
	public static final TagKey<Block> STOPS_SMOKE = TagKey.create(Registries.BLOCK, PasturePantry.id("stops_smoke"));

	/** Blocks that heat cookware above them. Ones that can be lit only count while they are. */
	public static final TagKey<Block> HEAT_SOURCES = TagKey.create(Registries.BLOCK, PasturePantry.id("heat_sources"));

	/** Ground that rice can be planted on, under shallow water. */
	public static final TagKey<Block> SUPPORTS_RICE = TagKey.create(Registries.BLOCK, PasturePantry.id("supports_rice"));

	private ModTags() {
	}
}
