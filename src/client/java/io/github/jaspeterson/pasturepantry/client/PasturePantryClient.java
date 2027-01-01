package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.cookbook.Cookbook;
import io.github.jaspeterson.pasturepantry.kitchen.CookingSmoke;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class PasturePantryClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		HeartBar.init();
		SprinklerPreview.init();
		ClientPlayNetworking.registerGlobalReceiver(Cookbook.OpenPayload.TYPE,
				(payload, context) -> context.client().gui.setScreen(new CookbookScreen(payload.pages(), payload.total())));
		ClientPlayNetworking.registerGlobalReceiver(Cookbook.DiscoveredPayload.TYPE, (payload, context) -> context.client().gui.toastManager()
				.addToast(new DiscoveryToast(new ItemStack(payload.food()), context.client().font)));
		register(ModBlocks.SERVING_ENTITY, ServingRenderer::new);
		register(ModBlocks.PREP_ENTITY, ServingRenderer::new);
		register(ModBlocks.STOCKPOT_ENTITY, context -> new StockpotRenderer<>(context, StockpotRenderer.Shape.STOCKPOT));
		register(ModBlocks.FERMENTING_CROCK_ENTITY, context -> new StockpotRenderer<>(context, StockpotRenderer.Shape.CROCK));
		register(ModBlocks.SKILLET_ENTITY, SkilletRenderer::new);
		register(ModBlocks.GRILL_ENTITY, context -> new SpotRenderer<>(context, SpotRenderer.Layout.GRILL));
		register(ModBlocks.BRICK_OVEN_ENTITY, context -> new SpotRenderer<>(context, SpotRenderer.Layout.OVEN));
		register(ModBlocks.MILLSTONE_ENTITY, context -> new MachineRenderer<>(context));
		register(ModBlocks.MACHINE_ENTITY, context -> new MachineRenderer<>(context));
		register(ModBlocks.DRYING_RACK_ENTITY, context -> new SpotRenderer<>(context, SpotRenderer.Layout.RACK));
		register(ModBlocks.AGING_SHELF_ENTITY, ServingRenderer::new);
		register(ModEntities.DUCK, DuckRenderer::new);
		register(ModEntities.TURKEY, TurkeyRenderer::new);
		register(ModEntities.QUAIL, QuailRenderer::new);
		register(ModEntities.DEER, DeerRenderer::new);
		register(ModEntities.CRAB, CrabRenderer::new);
		register(ModEntities.SEAT, NoopRenderer::new);
		register(ModEntities.MILLSTONE_TETHER, NoopRenderer::new);
		ParticleProviderRegistry.getInstance().register(CookingSmoke.PARTICLE, CookingSmokeParticle::provider);
	}

	private static <T extends Entity> void register(EntityType<T> type, EntityRendererProvider<T> renderer) {
		Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type), renderer);
	}

	private static <T extends BlockEntity, S extends BlockEntityRenderState> void register(BlockEntityType<T> type,
			BlockEntityRendererProvider<T, S> renderer) {
		Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
				BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type), renderer);
	}
}
