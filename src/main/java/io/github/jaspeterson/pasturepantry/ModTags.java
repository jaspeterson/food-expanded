package io.github.jaspeterson.pasturepantry;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class ModTags {
	/** Tools that cut food on a kitchen counter. Includes other mods' knives. */
	public static final TagKey<Item> KNIVES = TagKey.create(Registries.ITEM, PasturePantry.id("knives"));

	/** Oil, butter, and other fats that grease a skillet. */
	public static final TagKey<Item> COOKING_FATS = TagKey.create(Registries.ITEM, PasturePantry.id("cooking_fats"));

	/** Cooking fats that last twice as long. */
	public static final TagKey<Item> RICH_COOKING_FATS = TagKey.create(Registries.ITEM, PasturePantry.id("rich_cooking_fats"));

	/** Blocks that heat cookware above them. Ones that can be lit only count while they are. */
	public static final TagKey<Block> HEAT_SOURCES = TagKey.create(Registries.BLOCK, PasturePantry.id("heat_sources"));

	/** Ground that rice can be planted on, under shallow water. */
	public static final TagKey<Block> SUPPORTS_RICE = TagKey.create(Registries.BLOCK, PasturePantry.id("supports_rice"));

	private ModTags() {
	}
}
