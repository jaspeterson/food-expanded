package io.github.jaspeterson.pasturepantry;

import io.github.jaspeterson.pasturepantry.animals.Crab;
import io.github.jaspeterson.pasturepantry.animals.Deer;
import io.github.jaspeterson.pasturepantry.animals.Duck;
import io.github.jaspeterson.pasturepantry.animals.Quail;
import io.github.jaspeterson.pasturepantry.animals.Turkey;
import io.github.jaspeterson.pasturepantry.kitchen.MillstoneTether;
import io.github.jaspeterson.pasturepantry.serving.Seat;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModEntities {
	public static final EntityType<Duck> DUCK = register("duck", FabricEntityType.Builder.createMob(Duck::new, MobCategory.CREATURE,
			duck -> duck.defaultAttributes(Duck::createAttributes)
					.spawnPlacement(SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Duck::canSpawn))
			.sized(0.5F, 0.8F).eyeHeight(0.7F).clientTrackingRange(10));

	public static final EntityType<Turkey> TURKEY = register("turkey", FabricEntityType.Builder.createMob(Turkey::new, MobCategory.CREATURE,
			turkey -> turkey.defaultAttributes(Turkey::createAttributes)
					.spawnPlacement(SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules))
			.sized(0.8F, 1.2F).eyeHeight(1.1F).clientTrackingRange(10));

	public static final EntityType<Quail> QUAIL = register("quail", FabricEntityType.Builder.createMob(Quail::new, MobCategory.CREATURE,
			quail -> quail.defaultAttributes(Quail::createAttributes)
					.spawnPlacement(SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules))
			.sized(0.4F, 0.5F).eyeHeight(0.4F).clientTrackingRange(10));

	public static final EntityType<Deer> DEER = register("deer", FabricEntityType.Builder.createMob(Deer::new, MobCategory.CREATURE,
			deer -> deer.defaultAttributes(Deer::createAttributes)
					.spawnPlacement(SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules))
			.sized(0.9F, 1.4F).eyeHeight(1.3F).clientTrackingRange(10));

	public static final EntityType<Crab> CRAB = register("crab", FabricEntityType.Builder.createMob(Crab::new, MobCategory.CREATURE,
			crab -> crab.defaultAttributes(Crab::createAttributes)
					.spawnPlacement(SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Crab::canSpawn))
			.sized(0.6F, 0.4F).eyeHeight(0.35F).clientTrackingRange(8));

	/** Holds up whoever sits in a chair. */
	public static final EntityType<Seat> SEAT = register("seat", EntityType.Builder.<Seat>of(Seat::new, MobCategory.MISC)
			.sized(0, 0).noSummon().fireImmune().clientTrackingRange(10));

	/** Holds the leads of the animals that turn a millstone. Made like vanilla's knot on a fence, but can't be seen. */
	public static final EntityType<MillstoneTether> MILLSTONE_TETHER = register("millstone_tether", EntityType.Builder
			.<MillstoneTether>of(MillstoneTether::new, MobCategory.MISC).sized(0.375F, 0.5F).eyeHeight(0.0625F).noLootTable().noSave().noSummon()
			.clientTrackingRange(10).noUpdateInterval());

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
