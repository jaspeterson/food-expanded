package io.github.jaspeterson.pasturepantry;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.Item;

/** Extra things that our items remember. */
public final class ModComponents {
	/** The wool that a sheep's carcass still has on it. */
	public static final DataComponentType<Holder<Item>> FLEECE = Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE,
			PasturePantry.id("fleece"), new DataComponentType.Builder<Holder<Item>>()
					.persistent(BuiltInRegistries.ITEM.holderByNameCodec())
					.networkSynchronized(ByteBufCodecs.holderRegistry(Registries.ITEM))
					.build());

	private ModComponents() {
	}

	/** Loads this class, which registers everything in it. */
	public static void init() {
	}
}
