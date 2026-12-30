package io.github.jaspeterson.pasturepantry;

import java.util.function.Function;

import io.github.jaspeterson.pasturepantry.serving.ServingBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

public final class ModBlocks {
	/** Holds one of anything. Food is eaten straight from it. */
	public static final ServingBlock PLATE = register("plate", properties -> new ServingBlock(
			properties.instabreak().noOcclusion().sound(BlockSoundSets.DECORATED_POT).pushReaction(PushReaction.POPPED),
			new ServingBlock.Layout(1, 1, 1, 0.55F, ServingBlock.Use.EAT), Block.column(12, 0, 1)));

	/** Holds four piles that everyone at the table can take servings from. */
	public static final ServingBlock SERVING_PLATTER = register("serving_platter", properties -> new ServingBlock(
			properties.instabreak().noOcclusion().sound(BlockSoundSets.WOOD).pushReaction(PushReaction.POPPED),
			new ServingBlock.Layout(4, 8, 1, 0.42F, ServingBlock.Use.GRAB), Block.column(16, 0, 2)));

	public static final BlockEntityType<ServingBlockEntity> SERVING_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("serving"),
			FabricBlockEntityTypeBuilder.create(ServingBlockEntity::new, PLATE, SERVING_PLATTER).build());

	private ModBlocks() {
	}

	/** Loads this class, which registers everything in it. */
	public static void init() {
	}

	private static <T extends Block> T register(String name, Function<BlockBehaviour.Properties, T> factory) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, PasturePantry.id(name));
		T block = Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(BlockBehaviour.Properties.of().setId(key)));
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, key.identifier());
		ModItems.addToTab(Registry.register(BuiltInRegistries.ITEM, itemKey,
				new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix())));
		return block;
	}
}
