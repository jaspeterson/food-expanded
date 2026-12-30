package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

import net.fabricmc.api.ClientModInitializer;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class PasturePantryClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockEntityRendererProvider<ServingBlockEntity, ServingRenderer.State> servingRenderer = ServingRenderer::new;
		Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
				BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlocks.SERVING_ENTITY), servingRenderer);
	}
}
