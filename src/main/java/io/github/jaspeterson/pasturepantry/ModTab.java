package io.github.jaspeterson.pasturepantry;

import java.util.ArrayList;
import java.util.List;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** The mod's creative tab. Items show up in the order they are registered. */
final class ModTab {
	private static final List<Item> ITEMS = new ArrayList<>();

	private ModTab() {
	}

	static void add(Item item) {
		ITEMS.add(item);
	}

	static void init() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, PasturePantry.id("pasture_pantry"),
				FabricCreativeModeTab.builder()
						.title(Component.translatable("itemGroup.pasture_pantry"))
						.icon(() -> new ItemStack(ModItems.REEF_PAELLA))
						.displayItems((parameters, output) -> ITEMS.forEach(output::accept))
						.build());
	}
}
