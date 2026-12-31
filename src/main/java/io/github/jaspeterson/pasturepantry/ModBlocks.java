package io.github.jaspeterson.pasturepantry;

import java.util.function.Function;

import io.github.jaspeterson.pasturepantry.butchery.DryingRackBlock;
import io.github.jaspeterson.pasturepantry.butchery.DryingRackBlockEntity;
import io.github.jaspeterson.pasturepantry.butchery.HangingHookBlock;
import io.github.jaspeterson.pasturepantry.care.NestBoxBlock;
import io.github.jaspeterson.pasturepantry.care.NestBoxBlockEntity;
import io.github.jaspeterson.pasturepantry.care.TroughBlock;
import io.github.jaspeterson.pasturepantry.care.TroughBlockEntity;
import io.github.jaspeterson.pasturepantry.cookbook.CookbookBlock;
import io.github.jaspeterson.pasturepantry.farming.FruitLeavesBlock;
import io.github.jaspeterson.pasturepantry.farming.FruitSaplingBlock;
import io.github.jaspeterson.pasturepantry.farming.FruitTrunkBlock;
import io.github.jaspeterson.pasturepantry.farming.HangingFruitBlock;
import io.github.jaspeterson.pasturepantry.farming.PantryCropBlock;
import io.github.jaspeterson.pasturepantry.farming.PickableCropBlock;
import io.github.jaspeterson.pasturepantry.farming.RiceBlock;
import io.github.jaspeterson.pasturepantry.farming.TallCropBlock;
import io.github.jaspeterson.pasturepantry.farming.ScarecrowBlock;
import io.github.jaspeterson.pasturepantry.farming.SprinklerBlock;
import io.github.jaspeterson.pasturepantry.farming.TrellisBlock;
import io.github.jaspeterson.pasturepantry.farming.WildCropBlock;
import io.github.jaspeterson.pasturepantry.fishing.CrabTrapBlock;
import io.github.jaspeterson.pasturepantry.fishing.CrabTrapBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.AgingShelfBlock;
import io.github.jaspeterson.pasturepantry.kitchen.AgingShelfBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.BrickOvenBlock;
import io.github.jaspeterson.pasturepantry.kitchen.BrickOvenBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.FermentingCrockBlock;
import io.github.jaspeterson.pasturepantry.kitchen.FermentingCrockBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.GrillBlock;
import io.github.jaspeterson.pasturepantry.kitchen.GrillBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.MachineBlock;
import io.github.jaspeterson.pasturepantry.kitchen.MachineBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.MillstoneBlock;
import io.github.jaspeterson.pasturepantry.kitchen.MillstoneBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.PrepBlock;
import io.github.jaspeterson.pasturepantry.kitchen.PrepBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.PrepRecipe;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletBlock;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.StockpotBlock;
import io.github.jaspeterson.pasturepantry.kitchen.StockpotBlockEntity;
import io.github.jaspeterson.pasturepantry.serving.ChairBlock;
import io.github.jaspeterson.pasturepantry.serving.DiningTableBlock;
import io.github.jaspeterson.pasturepantry.serving.MugBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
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

	/** One big pile, such as fruit or rolls. */
	public static final ServingBlock SERVING_BOWL = register("serving_bowl", properties -> new ServingBlock(
			properties.instabreak().noOcclusion().sound(BlockSoundSets.DECORATED_POT).pushReaction(PushReaction.POPPED),
			new ServingBlock.Layout(1, 16, 3, 0.5F, ServingBlock.Use.GRAB), Block.column(12, 0, 6)));
	/** Lifts something sweet above the rest of the table. */
	public static final ServingBlock CAKE_STAND = register("cake_stand", properties -> new ServingBlock(
			properties.instabreak().noOcclusion().sound(BlockSoundSets.DECORATED_POT).pushReaction(PushReaction.POPPED),
			new ServingBlock.Layout(1, 8, 8, 0.7F, ServingBlock.Use.GRAB), Block.column(14, 0, 8)));
	/** For a whole roast. */
	public static final ServingBlock ROASTING_DISH = register("roasting_dish", properties -> new ServingBlock(
			properties.strength(0.5F).noOcclusion().sound(BlockSoundSets.LANTERN).pushReaction(PushReaction.POPPED),
			new ServingBlock.Layout(1, 16, 2, 0.8F, ServingBlock.Use.GRAB), Block.column(16, 0, 4)));
	/** Holds one drink. */
	public static final MugBlock MUG = register("mug", properties -> new MugBlock(
			properties.instabreak().noOcclusion().sound(BlockSoundSets.DECORATED_POT).pushReaction(PushReaction.POPPED)));
	public static final DiningTableBlock DINING_TABLE = register("dining_table", properties -> new DiningTableBlock(
			properties.strength(2.0F, 3.0F).noOcclusion().ignitedByLava().sound(BlockSoundSets.WOOD)));
	public static final ChairBlock CHAIR = register("chair", properties -> new ChairBlock(
			properties.strength(1.5F, 3.0F).noOcclusion().ignitedByLava().sound(BlockSoundSets.WOOD)));
	/** Its item is in ModItems, because it can also be read without putting it down. */
	public static final CookbookBlock COOKBOOK = registerWithoutItem("cookbook", properties -> new CookbookBlock(
			properties.instabreak().noOcclusion().sound(BlockSoundSets.WOOD).pushReaction(PushReaction.POPPED)));
	/** Where food is cut and kneaded. */
	public static final PrepBlock KITCHEN_COUNTER = register("kitchen_counter", properties -> new PrepBlock(
			properties.strength(2.0F, 3.0F).noOcclusion().sound(BlockSoundSets.WOOD), "kitchen_counter",
			PrepRecipe.Tool.KNIFE, PrepRecipe.Tool.HANDS));

	/** Cooks meals over a fire. */
	public static final StockpotBlock STOCKPOT = register("stockpot", properties -> new StockpotBlock(
			properties.strength(1.5F, 6.0F).noOcclusion().sound(BlockSoundSets.LANTERN)));

	/** Fries food over a fire. */
	public static final SkilletBlock SKILLET = register("skillet", properties -> new SkilletBlock(
			properties.strength(1.0F, 6.0F).noOcclusion().sound(BlockSoundSets.LANTERN)));

	/** Cooks food right over the flames, four pieces at a time. */
	public static final GrillBlock GRILL = register("grill", properties -> new GrillBlock(
			properties.strength(1.0F, 6.0F).noOcclusion().sound(BlockSoundSets.LANTERN)));

	/** Bakes over its own wood fire. */
	public static final BrickOvenBlock BRICK_OVEN = register("brick_oven", properties -> new BrickOvenBlock(
			properties.strength(2.0F, 6.0F).noOcclusion().lightLevel(state -> state.getValue(BrickOvenBlock.LIT) ? 13 : 0)));

	/** Grinds grain, turned by hand or by an animal. */
	public static final MillstoneBlock MILLSTONE = register("millstone", properties -> new MillstoneBlock(
			properties.strength(2.0F, 6.0F).noOcclusion().requiresCorrectToolForDrops()));

	/** Turns milk into butter. */
	public static final MachineBlock BUTTER_CHURN = register("butter_churn", properties -> new MachineBlock(
			properties.strength(1.5F).noOcclusion().sound(BlockSoundSets.WOOD), PrepRecipe.Tool.CHURN, Block.column(10, 0, 14),
			ModSounds.CHURN_STROKE, () -> ModBlocks.MACHINE_ENTITY));

	/** Turns curds into a wheel of cheese. */
	public static final MachineBlock CHEESE_PRESS = register("cheese_press", properties -> new MachineBlock(
			properties.strength(1.5F).noOcclusion().sound(BlockSoundSets.WOOD), PrepRecipe.Tool.PRESS, Block.column(14, 0, 16),
			ModSounds.PRESS_TURN, () -> ModBlocks.MACHINE_ENTITY));

	/** Where cheese ages. */
	public static final AgingShelfBlock AGING_SHELF = register("aging_shelf", properties -> new AgingShelfBlock(
			properties.strength(1.5F).noOcclusion().sound(BlockSoundSets.WOOD)));

	/** Where vegetables ferment. */
	public static final FermentingCrockBlock FERMENTING_CROCK = register("fermenting_crock", properties -> new FermentingCrockBlock(
			properties.strength(1.5F).noOcclusion().sound(BlockSoundSets.DECORATED_POT)));
	/** Where a carcass hangs to be skinned. */
	public static final HangingHookBlock HANGING_HOOK = register("hanging_hook", properties -> new HangingHookBlock(
			properties.strength(1.5F, 6.0F).noOcclusion().sound(BlockSoundSets.LANTERN)));

	/** Where carcasses are chopped into cuts. */
	public static final PrepBlock BUTCHERS_BLOCK = register("butchers_block", properties -> new PrepBlock(
			properties.strength(2.0F, 3.0F).noOcclusion().sound(BlockSoundSets.WOOD), "butchers_block", PrepRecipe.Tool.CLEAVER));

	/** Dries hides and jerky, and smokes meat over a campfire. */
	public static final DryingRackBlock DRYING_RACK = register("drying_rack", properties -> new DryingRackBlock(
			properties.strength(1.5F).noOcclusion().sound(BlockSoundSets.WOOD)));

	/** Catches crabs and shrimp under water. */
	public static final CrabTrapBlock CRAB_TRAP = register("crab_trap", properties -> new CrabTrapBlock(
			properties.strength(1.5F).noOcclusion().sound(BlockSoundSets.WOOD)));

	/** Feeds the animals around it. */
	public static final TroughBlock TROUGH = register("trough", properties -> new TroughBlock(
			properties.strength(1.5F).noOcclusion().sound(BlockSoundSets.WOOD)));

	/** Where birds lay their eggs. */
	public static final NestBoxBlock NEST_BOX = register("nest_box", properties -> new NestBoxBlock(
			properties.strength(1).noOcclusion().sound(BlockSoundSets.GRASS)));

	// Crops. Their items are the seeds, in ModItems.
	public static final Block TOMATOES = registerWithoutItem("tomatoes", properties -> new PickableCropBlock(
			crop(properties), () -> ModItems.TOMATO_SEEDS, () -> ModItems.TOMATO));
	public static final Block ONIONS = registerWithoutItem("onions", properties -> new PantryCropBlock(
			crop(properties), () -> ModItems.ONION));
	public static final Block CABBAGES = registerWithoutItem("cabbages", properties -> new PantryCropBlock(
			crop(properties), () -> ModItems.CABBAGE_SEEDS));
	public static final Block GARLIC = registerWithoutItem("garlic_crop", properties -> new PantryCropBlock(
			crop(properties), () -> ModItems.GARLIC));
	public static final Block CORN = registerWithoutItem("corn_crop", properties -> new TallCropBlock(
			crop(properties), () -> ModItems.CORN_KERNELS));
	/** Also grows wild, so there is no separate wild rice. */
	public static final Block RICE = registerWithoutItem("rice_crop", properties -> new RiceBlock(
			crop(properties), () -> ModItems.RICE));

	public static final Block CHILI_PEPPERS = registerWithoutItem("chili_peppers", properties -> new PickableCropBlock(
			crop(properties), () -> ModItems.CHILI_PEPPER_SEEDS, () -> ModItems.CHILI_PEPPER));
	public static final Block STRAWBERRIES = registerWithoutItem("strawberries", properties -> new PickableCropBlock(
			crop(properties), () -> ModItems.STRAWBERRY_SEEDS, () -> ModItems.STRAWBERRY));
	public static final Block SOYBEANS = registerWithoutItem("soybean_crop", properties -> new PantryCropBlock(
			crop(properties), () -> ModItems.SOYBEANS));

	public static final Block WILD_TOMATOES = register("wild_tomatoes", ModBlocks::wildCrop);
	public static final Block WILD_ONIONS = register("wild_onions", ModBlocks::wildCrop);
	public static final Block WILD_CABBAGES = register("wild_cabbages", ModBlocks::wildCrop);
	public static final Block WILD_GARLIC = register("wild_garlic", ModBlocks::wildCrop);
	public static final Block WILD_CORN = register("wild_corn", ModBlocks::wildCrop);
	public static final Block WILD_CHILI_PEPPERS = register("wild_chili_peppers", ModBlocks::wildCrop);
	public static final Block WILD_STRAWBERRIES = register("wild_strawberries", ModBlocks::wildCrop);
	public static final Block WILD_SOYBEANS = register("wild_soybeans", ModBlocks::wildCrop);

	public static final Block WILD_GRAPES = register("wild_grapes", ModBlocks::wildCrop);

	/** What grapes climb. */
	public static final TrellisBlock TRELLIS = register("trellis", properties -> new TrellisBlock(
			properties.strength(1).noOcclusion().randomTicks().sound(BlockSoundSets.LADDER), () -> ModItems.GRAPE_SEEDS, () -> ModItems.GRAPES));

	/** Waters a field. */
	public static final SprinklerBlock SPRINKLER = register("sprinkler", properties -> new SprinklerBlock(
			properties.strength(1.5F, 6.0F).noOcclusion().sound(BlockSoundSets.LANTERN)));
	/** Guards a field. */
	public static final ScarecrowBlock SCARECROW = register("scarecrow", properties -> new ScarecrowBlock(
			properties.strength(1).noOcclusion().ignitedByLava().sound(BlockSoundSets.WOOD).pushReaction(PushReaction.POPPED)));

	// Fruit trees, which are grafted. They are small enough to pick everything from the ground.
	public static final Block OLIVE_TRUNK = registerWithoutItem("olive_trunk", properties -> new FruitTrunkBlock(trunk(properties)));
	public static final Block OLIVE_LEAVES = register("olive_leaves", properties -> new FruitLeavesBlock(
			leaves(properties), () -> ModBlocks.HANGING_OLIVES));
	public static final Block HANGING_OLIVES = registerWithoutItem("hanging_olives", properties -> new HangingFruitBlock(
			crop(properties), () -> ModBlocks.OLIVE_LEAVES, () -> ModItems.OLIVES, () -> ModItems.OLIVE_CUTTING));
	public static final Block OLIVE_SAPLING = register("olive_sapling", properties -> new FruitSaplingBlock(crop(properties), "olive_tree"));
	public static final Block LEMON_TRUNK = registerWithoutItem("lemon_trunk", properties -> new FruitTrunkBlock(trunk(properties)));
	public static final Block LEMON_LEAVES = register("lemon_leaves", properties -> new FruitLeavesBlock(
			leaves(properties), () -> ModBlocks.HANGING_LEMON));
	public static final Block HANGING_LEMON = registerWithoutItem("hanging_lemon", properties -> new HangingFruitBlock(
			crop(properties), () -> ModBlocks.LEMON_LEAVES, () -> ModItems.LEMON, () -> ModItems.LEMON_CUTTING));
	public static final Block LEMON_SAPLING = register("lemon_sapling", properties -> new FruitSaplingBlock(crop(properties), "lemon_tree"));
	public static final Block APPLE_TRUNK = registerWithoutItem("apple_trunk", properties -> new FruitTrunkBlock(trunk(properties)));
	public static final Block APPLE_LEAVES = register("apple_leaves", properties -> new FruitLeavesBlock(
			leaves(properties), () -> ModBlocks.HANGING_APPLE));
	public static final Block HANGING_APPLE = registerWithoutItem("hanging_apple", properties -> new HangingFruitBlock(
			crop(properties), () -> ModBlocks.APPLE_LEAVES, () -> Items.APPLE, () -> ModItems.APPLE_CUTTING));
	public static final Block APPLE_SAPLING = register("apple_sapling", properties -> new FruitSaplingBlock(crop(properties), "apple_tree"));
	public static final Block SWEET_CHERRY_TRUNK = registerWithoutItem("sweet_cherry_trunk", properties -> new FruitTrunkBlock(trunk(properties)));
	public static final Block SWEET_CHERRY_LEAVES = register("sweet_cherry_leaves", properties -> new FruitLeavesBlock(
			leaves(properties), () -> ModBlocks.HANGING_CHERRIES));
	public static final Block HANGING_CHERRIES = registerWithoutItem("hanging_cherries", properties -> new HangingFruitBlock(
			crop(properties), () -> ModBlocks.SWEET_CHERRY_LEAVES, () -> ModItems.CHERRIES, () -> ModItems.SWEET_CHERRY_CUTTING));
	public static final Block SWEET_CHERRY_SAPLING = register("sweet_cherry_sapling", properties -> new FruitSaplingBlock(crop(properties), "sweet_cherry_tree"));

	public static final BlockEntityType<ServingBlockEntity> SERVING_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("serving"),
			FabricBlockEntityTypeBuilder.create(ServingBlockEntity::new, PLATE, SERVING_PLATTER, SERVING_BOWL, CAKE_STAND, ROASTING_DISH,
					MUG).build());

	public static final BlockEntityType<PrepBlockEntity> PREP_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("kitchen_counter"),
			FabricBlockEntityTypeBuilder.create(PrepBlockEntity::new, KITCHEN_COUNTER, HANGING_HOOK, BUTCHERS_BLOCK).build());

	public static final BlockEntityType<StockpotBlockEntity> STOCKPOT_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("stockpot"),
			FabricBlockEntityTypeBuilder.create(StockpotBlockEntity::new, STOCKPOT).build());

	public static final BlockEntityType<SkilletBlockEntity> SKILLET_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("skillet"),
			FabricBlockEntityTypeBuilder.create(SkilletBlockEntity::new, SKILLET).build());

	public static final BlockEntityType<GrillBlockEntity> GRILL_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("grill"),
			FabricBlockEntityTypeBuilder.create(GrillBlockEntity::new, GRILL).build());

	public static final BlockEntityType<BrickOvenBlockEntity> BRICK_OVEN_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("brick_oven"),
			FabricBlockEntityTypeBuilder.create(BrickOvenBlockEntity::new, BRICK_OVEN).build());

	public static final BlockEntityType<MillstoneBlockEntity> MILLSTONE_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("millstone"),
			FabricBlockEntityTypeBuilder.create(MillstoneBlockEntity::new, MILLSTONE).build());

	public static final BlockEntityType<MachineBlockEntity> MACHINE_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("machine"),
			FabricBlockEntityTypeBuilder.create((pos, state) -> new MachineBlockEntity(ModBlocks.MACHINE_ENTITY, pos, state),
					BUTTER_CHURN, CHEESE_PRESS).build());

	public static final BlockEntityType<AgingShelfBlockEntity> AGING_SHELF_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("aging_shelf"),
			FabricBlockEntityTypeBuilder.create(AgingShelfBlockEntity::new, AGING_SHELF).build());

	public static final BlockEntityType<FermentingCrockBlockEntity> FERMENTING_CROCK_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("fermenting_crock"),
			FabricBlockEntityTypeBuilder.create(FermentingCrockBlockEntity::new, FERMENTING_CROCK).build());

	public static final BlockEntityType<DryingRackBlockEntity> DRYING_RACK_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("drying_rack"),
			FabricBlockEntityTypeBuilder.create(DryingRackBlockEntity::new, DRYING_RACK).build());

	public static final BlockEntityType<CrabTrapBlockEntity> CRAB_TRAP_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("crab_trap"),
			FabricBlockEntityTypeBuilder.create(CrabTrapBlockEntity::new, CRAB_TRAP).build());

	public static final BlockEntityType<TroughBlockEntity> TROUGH_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("trough"),
			FabricBlockEntityTypeBuilder.create(TroughBlockEntity::new, TROUGH).build());

	public static final BlockEntityType<NestBoxBlockEntity> NEST_BOX_ENTITY = Registry.register(
			BuiltInRegistries.BLOCK_ENTITY_TYPE, PasturePantry.id("nest_box"),
			FabricBlockEntityTypeBuilder.create(NestBoxBlockEntity::new, NEST_BOX).build());

	private ModBlocks() {
	}

	/** Loads this class, which registers everything in it. */
	public static void init() {
	}

	private static BlockBehaviour.Properties crop(BlockBehaviour.Properties properties) {
		return properties.noCollision().randomTicks().instabreak().sound(BlockSoundSets.CROP).pushReaction(PushReaction.POPPED);
	}

	private static Block wildCrop(BlockBehaviour.Properties properties) {
		return new WildCropBlock(properties.noCollision().instabreak().ignitedByLava().sound(BlockSoundSets.GRASS)
				.offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED));
	}

	private static BlockBehaviour.Properties trunk(BlockBehaviour.Properties properties) {
		return properties.strength(1.5F, 3.0F).noOcclusion().ignitedByLava().sound(BlockSoundSets.WOOD);
	}

	private static BlockBehaviour.Properties leaves(BlockBehaviour.Properties properties) {
		return properties.strength(0.2F).randomTicks().noOcclusion().sound(BlockSoundSets.AZALEA_LEAVES).ignitedByLava()
				.isSuffocating((state, level, pos) -> false).isRedstoneConductor((state, level, pos) -> false)
				.pushReaction(PushReaction.POPPED);
	}

	private static <T extends Block> T register(String name, Function<BlockBehaviour.Properties, T> factory) {
		T block = registerWithoutItem(name, factory);
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, PasturePantry.id(name));
		ModTab.add(Registry.register(BuiltInRegistries.ITEM, key,
				new BlockItem(block, new Item.Properties().setId(key).useBlockDescriptionPrefix())));
		return block;
	}

	private static <T extends Block> T registerWithoutItem(String name, Function<BlockBehaviour.Properties, T> factory) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, PasturePantry.id(name));
		return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(BlockBehaviour.Properties.of().setId(key)));
	}
}
