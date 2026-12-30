package io.github.jaspeterson.pasturepantry.test;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.fabricmc.loader.api.FabricLoader;

import net.minecraft.gametest.framework.GameTestHelper;

public class SmokeTest {
	@GameTest
	public void loadsOnItsOwn(GameTestHelper helper) {
		FabricLoader loader = FabricLoader.getInstance();
		helper.assertTrue(loader.isModLoaded("pasture_pantry"), "Pasture & Pantry should be loaded");
		helper.assertTrue(!loader.isModLoaded("farmersdelight"), "Farmer's Delight should not be needed");
		helper.succeed();
	}
}
