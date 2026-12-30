package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.ModBlocks;

import net.fabricmc.api.ClientModInitializer;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class PasturePantryClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		register(ModBlocks.SERVING_ENTITY, ServingRenderer::new);
		register(ModBlocks.PREP_ENTITY, ServingRenderer::new);
		register(ModBlocks.STOCKPOT_ENTITY, StockpotRenderer::new);
		register(ModBlocks.SKILLET_ENTITY, SkilletRenderer::new);
		register(ModBlocks.GRILL_ENTITY, context -> new SpotRenderer<>(context, SpotRenderer.Layout.GRILL));
		register(ModBlocks.BRICK_OVEN_ENTITY, context -> new SpotRenderer<>(context, SpotRenderer.Layout.OVEN));
		register(ModBlocks.MILLSTONE_ENTITY, context -> new MachineRenderer<>(context));
		register(ModBlocks.MACHINE_ENTITY, context -> new MachineRenderer<>(context));
		register(ModBlocks.DRYING_RACK_ENTITY, context -> new SpotRenderer<>(context, SpotRenderer.Layout.RACK));
		register(ModBlocks.AGING_SHELF_ENTITY, ServingRenderer::new);
	}

	private static <T extends BlockEntity, S extends BlockEntityRenderState> void register(BlockEntityType<T> type,
			BlockEntityRendererProvider<T, S> renderer) {
		Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
				BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type), renderer);
	}
}
