package io.github.jaspeterson.pasturepantry;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PasturePantry implements ModInitializer {
	public static final String MOD_ID = "pasture_pantry";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModEffects.init();
		ModRecipes.init();
		ModSounds.init();
		ModBlocks.init();
		ModItems.init();
		ModTab.init();
		ModWorldgen.init();
		LOGGER.info("Pasture & Pantry loaded");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
