package io.github.jaspeterson.pasturepantry.butchery;

import java.util.List;
import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModComponents;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.ModTags;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Unit;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.TemperatureVariants;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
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

	/** What vanilla calls the looks of these animals. The carcass keeps it, and its item model picks a hide by it. */
	private static final List<DataComponentType<?>> KINDS = List.of(DataComponents.COW_VARIANT, DataComponents.MOOSHROOM_VARIANT,
			DataComponents.PIG_VARIANT, DataComponents.CHICKEN_VARIANT, DataComponents.RABBIT_VARIANT);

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
		drops.stream().filter(drop -> drop.is(ItemTags.WOOL)).findFirst().ifPresentOrElse(
				wool -> whole.set(ModComponents.FLEECE, wool.typeHolder()), () -> whole.remove(ModComponents.FLEECE));
		KINDS.forEach(kind -> remember(kind, animal, whole));
		if (animal.is(EntityTypes.MOOSHROOM)) {
			whole.set(DataComponents.ITEM_NAME, Component.translatable("item.pasture_pantry.mooshroom_carcass"));
		}
		if (animal.is(EntityTypes.RABBIT) && animal.getName().getString().equals("Toast")) {
			whole.set(ModComponents.TOAST, Unit.INSTANCE);
		}
		drops.removeIf(drop -> drop.is(ModTags.CARCASS_PARTS));
		drops.add(whole);
	}

	/** The plain kind isn't written down, so that its carcasses are the same as those from the creative menu. */
	private static <T> void remember(DataComponentType<T> component, LivingEntity animal, ItemStack carcass) {
		T kind = animal.get(component);
		boolean plain = kind == Rabbit.Variant.BROWN || kind instanceof Holder<?> holder && holder.is(TemperatureVariants.TEMPERATE);
		if (kind != null && !plain) {
			carcass.set(component, kind);
		}
	}
}
