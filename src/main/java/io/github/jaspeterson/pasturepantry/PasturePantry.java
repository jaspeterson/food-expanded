package io.github.jaspeterson.pasturepantry;

import io.github.jaspeterson.pasturepantry.butchery.Carcasses;
import io.github.jaspeterson.pasturepantry.cookbook.Cookbook;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.farming.CropRotation;
import io.github.jaspeterson.pasturepantry.feast.Diet;
import io.github.jaspeterson.pasturepantry.feast.TastedDishes;
import io.github.jaspeterson.pasturepantry.kitchen.CookingSmoke;
import io.github.jaspeterson.pasturepantry.kitchen.MillstoneTether;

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
		ModComponents.init();
		ModRecipes.init();
		ModSounds.init();
		CookingSmoke.init();
		ModBlocks.init();
		ModEntities.init();
		ModItems.init();
		ModTab.init();
		ModWorldgen.init();
		Carcasses.init();
		MillstoneTether.init();
		CropRotation.init();
		TastedDishes.init();
		Diet.init();
		Discoveries.init();
		Cookbook.init();
		LOGGER.info("Pasture & Pantry loaded");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
