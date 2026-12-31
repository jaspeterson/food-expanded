package io.github.jaspeterson.pasturepantry;

import java.util.List;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.levelgen.GenerationStep;

public final class ModWorldgen {
	/** Each has a placed feature, and a {@code has_wild/<crop>} biome tag that decides where it grows. */
	public static final List<String> WILD_CROPS = List.of("tomato", "onion", "cabbage", "garlic", "corn", "rice");

	private ModWorldgen() {
	}

	public static void init() {
		for (String crop : WILD_CROPS) {
			BiomeModifications.addFeature(
					BiomeSelectors.tag(TagKey.create(Registries.BIOME, PasturePantry.id("has_wild/" + crop))),
					GenerationStep.Decoration.VEGETAL_DECORATION,
					ResourceKey.create(Registries.PLACED_FEATURE, PasturePantry.id("patch_wild_" + crop)));
		}
		BiomeModifications.addSpawn(BiomeSelectors.tag(TagKey.create(Registries.BIOME, PasturePantry.id("spawns_ducks"))),
				MobCategory.CREATURE, ModEntities.DUCK, 10, 2, 4);
	}
}
