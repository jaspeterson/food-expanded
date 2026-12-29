package io.github.jaspeterson.foodexpanded.test;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.fabricmc.loader.api.FabricLoader;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;

public class SmokeTest {
	@GameTest
	public void loadsAlongsideFarmersDelight(GameTestHelper helper) {
		if (!FabricLoader.getInstance().isModLoaded("food_expanded")) {
			throw new IllegalStateException("food_expanded is not loaded");
		}

		Identifier cookingPot = Identifier.fromNamespaceAndPath("farmersdelight", "cooking_pot");
		if (!BuiltInRegistries.BLOCK.containsKey(cookingPot)) {
			throw new IllegalStateException("Farmer's Delight cooking pot is not registered");
		}

		helper.succeed();
	}
}
