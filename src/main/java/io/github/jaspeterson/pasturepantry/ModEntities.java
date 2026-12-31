package io.github.jaspeterson.pasturepantry;

import io.github.jaspeterson.pasturepantry.animals.Duck;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModEntities {
	public static final EntityType<Duck> DUCK = register("duck", FabricEntityType.Builder.createMob(Duck::new, MobCategory.CREATURE,
			duck -> duck.defaultAttributes(Duck::createAttributes)
					.spawnPlacement(SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Duck::canSpawn))
			.sized(0.5F, 0.8F).eyeHeight(0.7F).clientTrackingRange(10));

	private ModEntities() {
	}

	/** Loads this class, which registers everything in it. */
	public static void init() {
	}

	private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, PasturePantry.id(name));
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
	}
}
