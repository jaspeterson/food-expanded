package io.github.jaspeterson.pasturepantry;

import java.util.List;
import java.util.stream.Stream;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.levelgen.GenerationStep;

public final class ModWorldgen {
	/** Each has a placed feature, and a {@code has_wild/<crop>} biome tag that decides where it grows. */
	public static final List<String> WILD_CROPS = List.of("tomato", "onion", "cabbage", "garlic", "corn", "rice",
			"chili_pepper", "strawberry", "soybean", "grape");

	/** Fruit trees that stand alone here and there, set up the same way as the crops. */
	private static final List<String> WILD_TREES = List.of("olive_tree", "lemon_tree", "apple_tree", "sweet_cherry_tree");

	private ModWorldgen() {
	}

	public static void init() {
		Stream.concat(WILD_CROPS.stream(), WILD_TREES.stream()).forEach(plant -> {
			BiomeModifications.addFeature(
					BiomeSelectors.tag(TagKey.create(Registries.BIOME, PasturePantry.id("has_wild/" + plant))),
					GenerationStep.Decoration.VEGETAL_DECORATION,
					ResourceKey.create(Registries.PLACED_FEATURE, PasturePantry.id("patch_wild_" + plant)));
		});
		addSpawn("spawns_ducks", ModEntities.DUCK, 10, 2, 4);
		addSpawn("spawns_turkeys", ModEntities.TURKEY, 8, 3, 5);
		addSpawn("spawns_quail", ModEntities.QUAIL, 8, 4, 6);
		addSpawn("spawns_deer", ModEntities.DEER, 6, 2, 4);
		addSpawn("spawns_crabs", ModEntities.CRAB, 8, 2, 4);
	}

	private static void addSpawn(String biomes, EntityType<?> animal, int weight, int smallest, int largest) {
		BiomeModifications.addSpawn(BiomeSelectors.tag(TagKey.create(Registries.BIOME, PasturePantry.id(biomes))),
				MobCategory.CREATURE, animal, weight, smallest, largest);
	}
}
