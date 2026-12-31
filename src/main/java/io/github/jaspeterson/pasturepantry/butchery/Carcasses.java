package io.github.jaspeterson.pasturepantry.butchery;

import java.util.List;
import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModComponents;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.ModTags;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;

import net.minecraft.core.Holder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

/** Animals killed with a cleaver leave a whole carcass. Anything they drop that isn't part of it still drops. */
public final class Carcasses {
	private static final Map<EntityType<?>, Item> CARCASSES = Map.ofEntries(
			Map.entry(EntityTypes.COW, ModItems.COW_CARCASS), Map.entry(EntityTypes.MOOSHROOM, ModItems.COW_CARCASS),
			Map.entry(EntityTypes.PIG, ModItems.PIG_CARCASS), Map.entry(EntityTypes.SHEEP, ModItems.SHEEP_CARCASS),
			Map.entry(EntityTypes.CHICKEN, ModItems.CHICKEN_CARCASS), Map.entry(EntityTypes.RABBIT, ModItems.RABBIT_CARCASS),
			Map.entry(ModEntities.DUCK, ModItems.DUCK_CARCASS), Map.entry(ModEntities.TURKEY, ModItems.TURKEY_CARCASS),
			Map.entry(ModEntities.DEER, ModItems.DEER_CARCASS));

	private Carcasses() {
	}

	public static void init() {
		LootTableEvents.MODIFY_DROPS.register(Carcasses::replaceDrops);
	}

	private static void replaceDrops(Holder<LootTable> table, LootContext context, List<ItemStack> drops) {
		DamageSource source = context.getOptional(LootContextParams.DAMAGE_SOURCE);
		if (source == null || !(context.getOptional(LootContextParams.THIS_ENTITY) instanceof LivingEntity animal)) {
			return;
		}
		Item carcass = CARCASSES.get(animal.getType());
		ItemStack weapon = source.getWeaponItem();
		if (carcass == null || weapon == null || !weapon.is(ModTags.CLEAVERS) || !table.unwrapKey().equals(animal.getLootTable())) {
			return;
		}
		ItemStack whole = new ItemStack(carcass);
		drops.stream().filter(drop -> drop.is(ItemTags.WOOL)).findFirst()
				.ifPresent(wool -> whole.set(ModComponents.FLEECE, wool.typeHolder()));
		drops.removeIf(drop -> drop.is(ModTags.CARCASS_PARTS));
		drops.add(whole);
	}
}
