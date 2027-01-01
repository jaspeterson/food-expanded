package io.github.jaspeterson.pasturepantry.test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.github.jaspeterson.pasturepantry.farming.SprinklerBlock;
import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModComponents;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.animals.Crab;
import io.github.jaspeterson.pasturepantry.animals.Deer;
import io.github.jaspeterson.pasturepantry.animals.Duck;
import io.github.jaspeterson.pasturepantry.animals.PastureAnimal;
import io.github.jaspeterson.pasturepantry.animals.Quail;
import io.github.jaspeterson.pasturepantry.animals.Turkey;
import io.github.jaspeterson.pasturepantry.butchery.DryingRackBlockEntity;
import io.github.jaspeterson.pasturepantry.care.NestBoxBlock;
import io.github.jaspeterson.pasturepantry.care.TroughBlock;
import io.github.jaspeterson.pasturepantry.client.CookbookScreen;
import io.github.jaspeterson.pasturepantry.cookbook.Cookbook;
import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;
import io.github.jaspeterson.pasturepantry.farming.ScarecrowBlock;
import io.github.jaspeterson.pasturepantry.farming.TallCropBlock;
import io.github.jaspeterson.pasturepantry.farming.TrellisBlock;
import io.github.jaspeterson.pasturepantry.feast.TastedDishes;
import io.github.jaspeterson.pasturepantry.fishing.CrabTrapBlock;
import io.github.jaspeterson.pasturepantry.kitchen.BrickOvenBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.FermentingCrockBlock;
import io.github.jaspeterson.pasturepantry.kitchen.FermentingCrockBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.GrillBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.MachineBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.StockpotBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.TimedRecipe;
import io.github.jaspeterson.pasturepantry.serving.ChairBlock;
import io.github.jaspeterson.pasturepantry.serving.DiningTableBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.animal.chicken.ChickenVariants;
import net.minecraft.world.entity.animal.cow.CowVariants;
import net.minecraft.world.entity.animal.cow.MushroomCow;
import net.minecraft.world.entity.animal.pig.PigVariants;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/** Lays a table, a small kitchen, and a field in a real client and takes pictures of it, saved in build/run/clientGameTest/screenshots. */
public class TablePhotoTest implements FabricClientGameTest {
	private static final int Y = -60;
	/** A pose plays once, so a picture has to be taken in the middle of it. */
	private static final int MID_DABBLE = Duck.DABBLE / 2;
	private static final String POSER = "poser";

	/** The scenes to photograph, separated by commas. All of them when it isn't set. */
	private static final String CHOSEN = System.getProperty("pasture_pantry.scene");

	private interface Scene {
		void photograph(ClientGameTestContext context, TestSingleplayerContext game);
	}

	@Override
	public void runTest(ClientGameTestContext context) {
		Map<String, Scene> scenes = new LinkedHashMap<>();
		scenes.put("table", TablePhotoTest::table);
		scenes.put("kitchen", TablePhotoTest::kitchen);
		scenes.put("hearth", TablePhotoTest::hearth);
		scenes.put("butchery", TablePhotoTest::butchery);
		scenes.put("carcasses", TablePhotoTest::carcasses);
		scenes.put("feast", TablePhotoTest::feast);
		scenes.put("ducks", TablePhotoTest::ducks);
		scenes.put("turkeys", TablePhotoTest::turkeys);
		scenes.put("quail", TablePhotoTest::quail);
		scenes.put("deer", TablePhotoTest::deer);
		scenes.put("crabs", TablePhotoTest::crabs);
		scenes.put("field", TablePhotoTest::field);
		scenes.put("farm", TablePhotoTest::farm);
		scenes.put("orchard", TablePhotoTest::orchard);
		scenes.put("dining", TablePhotoTest::dining);
		scenes.put("cookbook", TablePhotoTest::cookbook);
		scenes.put("furniture", TablePhotoTest::furniture);
		scenes.put("crop_speed", TablePhotoTest::cropSpeed);
		scenes.put("tools", TablePhotoTest::tools);
		scenes.put("hearts", TablePhotoTest::hearts);
		scenes.put("mill", TablePhotoTest::mill);
		scenes.put("smoke", TablePhotoTest::smoke);
		scenes.put("sprinkler", TablePhotoTest::sprinkler);
		Set<String> chosen = CHOSEN == null ? scenes.keySet() : Set.of(CHOSEN.split(","));
		if (!scenes.keySet().containsAll(chosen)) {
			throw new IllegalArgumentException("The scenes are " + scenes.keySet() + ", not " + chosen);
		}
		try (TestSingleplayerContext game = context.worldBuilder().create()) {
			game.getServer().runCommand("gamerule send_command_feedback false");
			game.getServer().runCommand("time set noon");
			scenes.forEach((name, scene) -> {
				if (chosen.contains(name)) {
					game.getServer().runCommand("gamemode spectator @a");
					scene.photograph(context, game);
				}
			});
		}
	}

	private static void table(ClientGameTestContext context, TestSingleplayerContext game) {
		List<Item> dishes = List.of(ModItems.RABBIT_RAGU, ModItems.CRIMSON_CURRY, ModItems.BORSCHT,
				ModItems.CACTUS_BEEF_WRAP, ModItems.CHORUS_SORBET);
		List<Item> shared = List.of(ModItems.REEF_PAELLA, ModItems.POTATO_PANCAKES, Items.APPLE, Items.COOKIE,
				ModItems.BAMBOO_PORK_STIR_FRY, ModItems.PUMPKIN_SPICE_HOT_CHOCOLATE, ModItems.APPLE_BERRY_COBBLER, Items.SWEET_BERRIES);
		game.getServer().runOnServer(server -> {
			ServerLevel level = server.overworld();
			for (int x = 0; x < 5; x++) {
				for (int z = 0; z < 2; z++) {
					level.setBlockAndUpdate(new BlockPos(x, Y, z), Blocks.SPRUCE_PLANKS.defaultBlockState());
				}
				put(level, x, 1, ModBlocks.PLATE).setPile(0, new ItemStack(dishes.get(x)));
			}
			for (int i = 0; i < 2; i++) {
				ServingBlockEntity platter = put(level, 1 + i * 2, 0, ModBlocks.SERVING_PLATTER);
				for (int pile = 0; pile < 4; pile++) {
					platter.setPile(pile, new ItemStack(shared.get(i * 4 + pile), 1 + pile * 2));
				}
			}
		});
		game.getServer().runCommand("tp @a 2.5 -58.6 3.6 180 45");
		context.waitTicks(60);
		context.takeScreenshot("table");
		game.getServer().runCommand("tp @a 1.5 -59.4 1.9 180 55");
		context.waitTicks(20);
		context.takeScreenshot("table_close");
		// The hotbar shows how things look as items.
		game.getServer().runCommand("gamemode creative @a");
		game.getServer().runCommand("item replace entity @a hotbar.0 with pasture_pantry:plate");
		game.getServer().runCommand("item replace entity @a hotbar.1 with pasture_pantry:serving_platter");
		game.getServer().runCommand("item replace entity @a hotbar.2 with pasture_pantry:reef_paella");
		context.waitTicks(20);
		context.takeScreenshot("hotbar");
	}

	private static void kitchen(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> layKitchen(server.overworld()));
		game.getServer().runCommand("tp @a 13 -58.2 3.2 180 45");
		context.waitTicks(40);
		context.takeScreenshot("kitchen");
		game.getServer().runCommand("tp @a 15 -58.6 1.9 180 50");
		context.waitTicks(20);
		context.takeScreenshot("skillets");
	}

	private static void hearth(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> buildHearth(server.overworld()));
		game.getServer().runCommand("tp @a 34 -58.4 3.4 180 35");
		context.waitTicks(60);
		context.takeScreenshot("hearth");
		game.getServer().runCommand("tp @a 32 -59.6 1.7 180 30");
		context.waitTicks(20);
		context.takeScreenshot("oven");
		game.getServer().runCommand("tp @a 35 -58.9 2 180 45");
		context.waitTicks(20);
		context.takeScreenshot("dairy");
	}

	private static void butchery(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> buildButchery(server.overworld()));
		game.getServer().runCommand("tp @a 46 -58.4 4 180 15");
		context.waitTicks(60);
		context.takeScreenshot("butchery");
		game.getServer().runCommand("tp @a 47.5 -58.4 2.6 180 25");
		context.waitTicks(20);
		context.takeScreenshot("drying_racks");
	}

	private static void feast(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> {
			List<Item> feast = List.of(ModItems.HARVEST_POT_PIE, ModItems.GARDEN_PIZZA, ModItems.SUNDAY_ROAST,
					ModItems.GLAZED_HAM, ModItems.BACON_AND_EGGS, ModItems.BONE_BROTH);
			List<Item> newer = List.of(ModItems.ROAST_TURKEY, ModItems.CRAB_BOIL, ModItems.FARMHOUSE_CHILI,
					ModItems.LEMON_SHRIMP_PASTA, ModItems.KIMCHI_FRIED_RICE, ModItems.STRAWBERRY_SHORTCAKE);
			for (int x = 0; x < feast.size(); x++) {
				for (int z = 0; z < 2; z++) {
					server.overworld().setBlockAndUpdate(new BlockPos(55 + x, Y, z), Blocks.SPRUCE_PLANKS.defaultBlockState());
					put(server.overworld(), 55 + x, z, ModBlocks.PLATE).setPile(0, new ItemStack((z == 0 ? feast : newer).get(x)));
				}
			}
		});
		game.getServer().runCommand("tp @a 58 -58.2 3.9 180 45");
		context.waitTicks(40);
		context.takeScreenshot("feast");
	}

	private static void ducks(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> fillPond(server.overworld()));
		game.getServer().runCommand("tp @a 72 -58.4 4.6 180 32");
		context.waitTicks(30);
		game.getServer().runOnServer(server -> strikePoses(server.overworld(), true));
		context.waitTicks(MID_DABBLE);
		context.takeScreenshot("ducks");
		game.getServer().runOnServer(server -> strikePoses(server.overworld(), false));
		game.getServer().runCommand("tp @a 72 -59.5 3.4 180 12");
		context.waitTicks(10);
		game.getServer().runOnServer(server -> strikePoses(server.overworld(), true));
		context.waitTicks(MID_DABBLE);
		context.takeScreenshot("ducks_close");
	}

	private static void turkeys(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> gatherTurkeys(server.overworld()));
		game.getServer().runCommand("tp @a 84 -59 4.4 180 15");
		context.waitTicks(30);
		game.getServer().runOnServer(server -> strikePoses(server.overworld(), true));
		context.waitTicks(Turkey.DISPLAY / 2);
		context.takeScreenshot("turkeys");
	}

	private static void quail(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> gatherQuail(server.overworld()));
		game.getServer().runCommand("tp @a 95 -59.6 3 180 15");
		context.waitTicks(30);
		context.takeScreenshot("quail");
	}

	private static void deer(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> gatherDeer(server.overworld()));
		game.getServer().runCommand("tp @a 105 -58.6 5.4 180 12");
		context.waitTicks(30);
		game.getServer().runOnServer(server -> strikePoses(server.overworld(), true));
		context.waitTicks(Deer.GRAZE / 2);
		context.takeScreenshot("deer");
	}

	private static void crabs(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> gatherCrabs(server.overworld()));
		game.getServer().runCommand("tp @a 115 -58.9 4 180 25");
		context.waitTicks(30);
		game.getServer().runOnServer(server -> strikePoses(server.overworld(), true));
		context.waitTicks(Crab.SNAP / 2);
		context.takeScreenshot("crabs");
	}

	private static void field(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> plantField(server.overworld()));
		game.getServer().runCommand("tp @a 23.5 -57.2 7 180 38");
		context.waitTicks(40);
		context.takeScreenshot("field");
	}

	private static void farm(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> buildFarm(server.overworld()));
		game.getServer().runCommand("tp @a 204.5 -57.8 8 180 18");
		context.waitTicks(60);
		context.takeScreenshot("farm");
		game.getServer().runCommand("tp @a 204.5 -58.4 5.5 180 28");
		context.waitTicks(20);
		context.takeScreenshot("farm_close");
	}

	/** The health bar with extra hearts: all of them, some lost, with a golden apple, poisoned, nearly dead, and more than fit in one row. */
	private static void hearts(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runCommand("tp @a 440.5 -60 0.5 180 0");
		game.getServer().runCommand("gamemode survival @a");
		game.getServer().runCommand("gamerule natural_health_regeneration false");
		game.getServer().runCommand("item replace entity @a armor.chest with iron_chestplate");
		game.getServer().runCommand("effect give @a pasture_pantry:hearty 600 1");
		game.getServer().runCommand("effect give @a pasture_pantry:wholesome 600 3");
		// New players can't be hurt for a moment.
		context.waitTicks(80);
		context.runOnClient(client -> client.gui.hud.getChat().clearMessages(false));
		heartsAt(context, game, 36, "full");
		heartsAt(context, game, 29, "hurt");
		game.getServer().runCommand("effect give @a absorption 600 1");
		heartsAt(context, game, 29, "golden_apple");
		game.getServer().runCommand("effect clear @a absorption");
		game.getServer().runCommand("effect give @a wither 600 0");
		heartsAt(context, game, 29, "withered");
		game.getServer().runCommand("effect clear @a wither");
		heartsAt(context, game, 33, "before_a_hit");
		game.getServer().runOnServer(server -> {
			ServerPlayer player = server.getPlayerList().getPlayers().getFirst();
			player.hurtServer(server.overworld(), server.overworld().damageSources().generic(), 9);
		});
		for (int i = 1; i <= 3; i++) {
			context.waitTicks(3);
			context.takeScreenshot("hearts_hit" + i);
		}
		heartsAt(context, game, 9, "low");
		game.getServer().runCommand("attribute @p max_health base set 40");
		heartsAt(context, game, 49, "many");
		game.getServer().runCommand("attribute @p max_health base set 20");
		game.getServer().runCommand("effect clear @a");
		game.getServer().runCommand("item replace entity @a armor.chest with air");
	}

	private static void heartsAt(ClientGameTestContext context, TestSingleplayerContext game, float health, String name) {
		game.getServer().runOnServer(server -> server.getPlayerList().getPlayers().getFirst().setHealth(health));
		context.waitTicks(30);
		context.takeScreenshot("hearts_" + name);
	}

	/** The carcass of every kind of animal: on hooks, on butcher's blocks, and in the inventory. */
	private static void carcasses(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runCommand("tp @a 425 -58 8.5 180 2");
		context.waitTicks(40);
		game.getServer().runOnServer(server -> {
			ServerLevel level = server.overworld();
			List<ItemStack> kinds = carcassKinds(level);
			// The big ones, which come first, hang in rows of nine.
			for (int i = 0; i < 25; i++) {
				BlockPos pos = new BlockPos(421 + i % 9, Y + 5 - i / 9 * 2, 0);
				level.setBlockAndUpdate(pos.above(), Blocks.SPRUCE_PLANKS.defaultBlockState());
				fill(level, pos, ModBlocks.HANGING_HOOK, Items.AIR);
				((ServingBlockEntity) level.getBlockEntity(pos)).setPile(0, kinds.get(i));
			}
			for (int i = 25; i < kinds.size(); i++) {
				BlockPos pos = new BlockPos(420 + i - 25, Y, 3);
				fill(level, pos, ModBlocks.BUTCHERS_BLOCK, Items.AIR);
				((ServingBlockEntity) level.getBlockEntity(pos)).setPile(0, kinds.get(i));
			}
			List<ItemStack> more = List.of(new ItemStack(ModItems.TURKEY_CARCASS), new ItemStack(ModItems.DUCK_CARCASS, 2), new ItemStack(ModItems.SIDE_OF_BEEF, 2));
			for (int i = 0; i < more.size(); i++) {
				BlockPos pos = new BlockPos(431 + i, Y, 3);
				fill(level, pos, ModBlocks.BUTCHERS_BLOCK, Items.AIR);
				((ServingBlockEntity) level.getBlockEntity(pos)).setPile(0, more.get(i));
			}
			ServerPlayer player = server.getPlayerList().getPlayers().getFirst();
			player.setGameMode(GameType.SURVIVAL);
			player.setNoGravity(true);
			for (int i = 0; i < kinds.size(); i++) {
				player.getInventory().setItem(i, kinds.get(i).copy());
			}
		});
		context.waitTicks(40);
		context.setScreen(() -> new InventoryScreen(Minecraft.getInstance().player));
		context.waitTicks(10);
		context.takeScreenshot("carcasses_inventory");
		context.setScreen(() -> null);
		game.getServer().runCommand("clear @a");
		game.getServer().runCommand("gamemode spectator @a");
		game.getServer().runCommand("tp @a 425.5 -58 6.5 180 5");
		context.waitTicks(20);
		context.takeScreenshot("carcasses");
		game.getServer().runCommand("tp @a 427 -57.3 5.4 180 55");
		context.waitTicks(20);
		context.takeScreenshot("carcasses_small");
		game.getServer().runCommand("tp @a 432.5 -58.9 5.6 180 40");
		context.waitTicks(20);
		context.takeScreenshot("carcasses_pairs");
	}

	/** Cows, mooshrooms, pigs, and sheep, and then the small ones: chickens and rabbits. */
	private static List<ItemStack> carcassKinds(ServerLevel level) {
		List<ItemStack> kinds = new ArrayList<>();
		kinds.add(new ItemStack(ModItems.COW_CARCASS));
		for (var key : List.of(CowVariants.WARM, CowVariants.COLD)) {
			kinds.add(kind(ModItems.COW_CARCASS, DataComponents.COW_VARIANT, level.registryAccess().lookupOrThrow(Registries.COW_VARIANT).getOrThrow(key)));
		}
		for (MushroomCow.Variant variant : MushroomCow.Variant.values()) {
			kinds.add(kind(ModItems.COW_CARCASS, DataComponents.MOOSHROOM_VARIANT, variant));
		}
		kinds.add(new ItemStack(ModItems.PIG_CARCASS));
		for (var key : List.of(PigVariants.WARM, PigVariants.COLD)) {
			kinds.add(kind(ModItems.PIG_CARCASS, DataComponents.PIG_VARIANT, level.registryAccess().lookupOrThrow(Registries.PIG_VARIANT).getOrThrow(key)));
		}
		for (DyeColor color : DyeColor.values()) {
			kinds.add(kind(ModItems.SHEEP_CARCASS, ModComponents.FLEECE, Items.WOOL.pick(color).builtInRegistryHolder()));
		}
		ItemStack shorn = new ItemStack(ModItems.SHEEP_CARCASS);
		shorn.remove(ModComponents.FLEECE);
		kinds.add(shorn);

		kinds.add(new ItemStack(ModItems.CHICKEN_CARCASS));
		for (var key : List.of(ChickenVariants.WARM, ChickenVariants.COLD)) {
			kinds.add(kind(ModItems.CHICKEN_CARCASS, DataComponents.CHICKEN_VARIANT, level.registryAccess().lookupOrThrow(Registries.CHICKEN_VARIANT).getOrThrow(key)));
		}
		for (Rabbit.Variant variant : Rabbit.Variant.values()) {
			kinds.add(kind(ModItems.RABBIT_CARCASS, DataComponents.RABBIT_VARIANT, variant));
		}
		kinds.add(kind(ModItems.RABBIT_CARCASS, ModComponents.TOAST, Unit.INSTANCE));
		return kinds;
	}

	private static <T> ItemStack kind(Item carcass, DataComponentType<T> component, T kind) {
		ItemStack stack = new ItemStack(carcass);
		stack.set(component, kind);
		return stack;
	}

	/** One of each fruit tree, as they grow in the wild. */
	private static void orchard(ClientGameTestContext context, TestSingleplayerContext game) {
		// Trees can only be placed where the world is loaded, so go there first.
		game.getServer().runCommand("tp @a 390.5 -57.5 10 180 8");
		context.waitTicks(40);
		game.getServer().runCommand("fill 378 -61 -4 402 -61 4 grass_block");
		int x = 381;
		for (String tree : List.of("olive", "lemon", "apple", "sweet_cherry")) {
			game.getServer().runCommand("place feature pasture_pantry:wild_" + tree + "_tree " + x + " -60 0");
			x += 6;
		}
		context.waitTicks(60);
		context.takeScreenshot("orchard");
		// What a player sees from below.
		game.getServer().runCommand("tp @a 390.5 -60 4.5 160 -8");
		context.waitTicks(20);
		context.takeScreenshot("orchard_close");
	}

	private static void dining(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> setDiningTable(server.overworld()));
		game.getServer().runCommand("tp @a 222.5 -57.9 5.5 180 27");
		context.waitTicks(60);
		context.takeScreenshot("dining");
		// Sit down, and look back at whoever is in the chair.
		BlockPos chair = new BlockPos(222, Y, 1);
		game.getServer().runCommand("gamemode creative @a");
		game.getServer().runCommand("tp @a 222.5 -60 2.5 180 0");
		context.waitTicks(5);
		game.getServer().runOnServer(server -> server.overworld().getBlockState(chair).useWithoutItem(server.overworld(),
				server.getPlayerList().getPlayers().getFirst(), new BlockHitResult(Vec3.atCenterOf(chair), Direction.UP, chair, false)));
		context.runOnClient(client -> client.options.setCameraType(CameraType.THIRD_PERSON_BACK));
		context.waitTicks(20);
		context.takeScreenshot("dining_seated");
		context.runOnClient(client -> client.options.setCameraType(CameraType.FIRST_PERSON));
		game.getServer().runOnServer(server -> server.getPlayerList().getPlayers().getFirst().stopRiding());
		game.getServer().runCommand("gamemode spectator @a");
	}

	/** A cow that turns a millstone, seen twice along its way, and churns with milk, butter, and both. */
	private static void mill(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runCommand("tp @a 263.5 -57 5.5 180 40");
		context.waitTicks(40);
		game.getServer().runOnServer(server -> {
			ServerLevel level = server.overworld();
			BlockPos stone = new BlockPos(262, Y, 0);
			level.setBlockAndUpdate(stone, ModBlocks.MILLSTONE.defaultBlockState());
			((MachineBlockEntity) level.getBlockEntity(stone)).add(new ItemStack(Items.WHEAT, 64), 64);
			Animal cow = EntityTypes.COW.create(level, EntitySpawnReason.COMMAND);
			cow.snapTo(264.5, Y, 0.5, 90, 0);
			level.addFreshEntity(cow);
			cow.setLeashedTo(LeashFenceKnotEntity.createKnot(level, stone), true);
			for (int i = 0; i < 3; i++) {
				BlockPos pos = new BlockPos(266 + i, Y, 1);
				level.setBlockAndUpdate(pos, ModBlocks.BUTTER_CHURN.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH));
				MachineBlockEntity churn = (MachineBlockEntity) level.getBlockEntity(pos);
				churn.add(new ItemStack(Items.MILK_BUCKET), 1 + i / 2);
				for (int stroke = 0; i > 0 && stroke < 16; stroke++) {
					churn.work();
				}
			}
		});
		context.waitTicks(100);
		context.takeScreenshot("mill_1");
		context.waitTicks(35);
		context.takeScreenshot("mill_2");
		game.getServer().runCommand("tp @a 262.5 -57.6 4.2 180 42");
		context.waitTicks(30);
		context.takeScreenshot("mill_close_1");
		context.waitTicks(25);
		context.takeScreenshot("mill_close_2");
		game.getServer().runCommand("tp @a 267.5 -58.6 3.4 180 40");
		context.waitTicks(20);
		context.takeScreenshot("churns");
	}

	/** Steaks in pans with butter, lard, oil, and nothing, each over a campfire, next to a grill and a campfire of its own. */
	private static void smoke(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runCommand("tp @a 283 -58.6 4.2 180 25");
		context.waitTicks(40);
		game.getServer().runOnServer(server -> {
			ServerLevel level = server.overworld();
			List<Item> fats = List.of(ModItems.BUTTER, ModItems.LARD, ModItems.COOKING_OIL, Items.AIR);
			for (int x = 0; x < 6; x++) {
				level.setBlockAndUpdate(new BlockPos(280 + x, Y, 0), Blocks.CAMPFIRE.defaultBlockState());
			}
			for (int x = 0; x < fats.size(); x++) {
				BlockPos pos = new BlockPos(280 + x, Y + 1, 0);
				level.setBlockAndUpdate(pos, ModBlocks.SKILLET.defaultBlockState());
				SkilletBlockEntity pan = (SkilletBlockEntity) level.getBlockEntity(pos);
				if (fats.get(x) != Items.AIR) {
					pan.grease(new ItemStack(fats.get(x)), 4);
				}
				pan.add(new ItemStack(Items.BEEF));
			}
			BlockPos pos = new BlockPos(284, Y + 1, 0);
			level.setBlockAndUpdate(pos, ModBlocks.GRILL.defaultBlockState());
			GrillBlockEntity grill = (GrillBlockEntity) level.getBlockEntity(pos);
			grill.put(0, new ItemStack(Items.BEEF), GrillBlockEntity.recipe(level, new ItemStack(Items.BEEF)).orElseThrow());
		});
		context.waitTicks(60);
		context.takeScreenshot("smoke");
		// By now everything waits to be flipped.
		context.waitTicks(200);
		context.takeScreenshot("smoke_flip");
	}

	/** What a sprinkler would water, while one is held and where one stands. */
	private static void sprinkler(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runCommand("tp @a 300.5 -57 12.5 180 20");
		context.waitTicks(40);
		game.getServer().runOnServer(server -> {
			ServerLevel level = server.overworld();
			level.setBlockAndUpdate(new BlockPos(300, Y + 2, 12), Blocks.GLASS.defaultBlockState());
			level.setBlockAndUpdate(new BlockPos(300, Y, 9), Blocks.STONE.defaultBlockState());
		});
		game.getServer().runCommand("gamemode creative @a");
		game.getServer().runCommand("item replace entity @a hotbar.0 with pasture_pantry:sprinkler");
		game.getServer().runCommand("tp @a 300.5 -57 12.5 180 55");
		context.waitTicks(40);
		context.takeScreenshot("sprinkler_held");
		game.getServer().runCommand("item replace entity @a hotbar.0 with air");
		game.getServer().runOnServer(server -> {
			ServerLevel level = server.overworld();
			level.setBlockAndUpdate(new BlockPos(300, Y - 1, 0), Blocks.WATER.defaultBlockState());
			level.setBlockAndUpdate(new BlockPos(300, Y, 0), ModBlocks.SPRINKLER.defaultBlockState());
		});
		game.getServer().runCommand("tp @a 300.5 -57 12.5 180 25");
		context.waitTicks(60);
		context.runOnClient(client -> SprinklerBlock.markEdge(client.level, new BlockPos(300, Y, 0)));
		context.waitTicks(4);
		context.takeScreenshot("sprinkler_spraying");
	}

	/** The cookbook on a counter, and open at a dish and at something with more than one way to make it. */
	private static void cookbook(ClientGameTestContext context, TestSingleplayerContext game) {
		game.getServer().runOnServer(server -> {
			ServerLevel level = server.overworld();
			level.setBlockAndUpdate(new BlockPos(240, Y, 0), ModBlocks.KITCHEN_COUNTER.defaultBlockState());
			level.setBlockAndUpdate(new BlockPos(240, Y + 1, 0), ModBlocks.COOKBOOK.defaultBlockState()
					.setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH));
			ServerPlayer reader = server.getPlayerList().getPlayers().getFirst();
			List.of(ModItems.REEF_PAELLA, ModItems.BORSCHT, ModItems.RABBIT_RAGU).forEach(dish -> TastedDishes.taste(reader, dish));
		});
		game.getServer().runCommand("tp @a 240.5 -59.4 2.3 180 40");
		context.waitTicks(40);
		context.takeScreenshot("cookbook_block");
		game.getServer().runOnServer(server -> Cookbook.open(server.getPlayerList().getPlayers().getFirst()));
		context.waitForScreen(CookbookScreen.class);
		context.takeScreenshot("cookbook_empty");
		context.setScreen(() -> null);
		// The first thing made slides in at the corner. The rest would take minutes to do the same.
		game.getServer().runOnServer(server -> Discoveries.made(server.getPlayerList().getPlayers().getFirst(),
				new ItemStack(ModItems.VENISON_STEAK_WITH_CHERRY_SAUCE)));
		context.waitTicks(25);
		context.takeScreenshot("cookbook_discovered");
		game.getServer().runOnServer(server -> List.of(ModItems.REEF_PAELLA, ModItems.BORSCHT, ModItems.RABBIT_RAGU, ModItems.GARDEN_PIZZA,
				ModItems.BONE_BROTH, ModItems.FRENCH_ONION_SOUP, ModItems.JAM_TOAST, ModItems.COOKING_OIL, ModItems.FLOUR, ModItems.WHEAT_DOUGH,
				ModItems.BUTTER).forEach(food -> Discoveries.made(server.getPlayerList().getPlayers().getFirst(), new ItemStack(food))));
		context.waitTicks(5);
		context.runOnClient(client -> client.gui.toastManager().clear());
		game.getServer().runOnServer(server -> Cookbook.open(server.getPlayerList().getPlayers().getFirst()));
		context.waitForScreen(CookbookScreen.class);
		context.takeScreenshot("cookbook");
		context.runOnClient(client -> ((CookbookScreen) client.gui.screen()).show(ModItems.COOKING_OIL));
		context.waitTicks(2);
		context.takeScreenshot("cookbook_ways");
		context.runOnClient(client -> ((CookbookScreen) client.gui.screen()).show(ModItems.FARMHOUSE_CHILI));
		context.waitTicks(2);
		context.takeScreenshot("cookbook_undiscovered");
		context.runOnClient(client -> ((CookbookScreen) client.gui.screen()).searchFor("tomato"));
		context.waitTicks(2);
		context.takeScreenshot("cookbook_search");
		context.setScreen(() -> null);
	}

	/** How the furniture, cookware, and tools of the farm look as items. */
	private static void furniture(ClientGameTestContext context, TestSingleplayerContext game) {
		List<Item> items = List.of(ModBlocks.SERVING_BOWL.asItem(), ModBlocks.CAKE_STAND.asItem(), ModBlocks.ROASTING_DISH.asItem(),
				ModBlocks.MUG.asItem(), ModBlocks.DINING_TABLE.asItem(), ModBlocks.CHAIR.asItem(), ModBlocks.CRAB_TRAP.asItem(),
				ModBlocks.TROUGH.asItem(), ModBlocks.NEST_BOX.asItem(), ModBlocks.FERMENTING_CROCK.asItem(), ModBlocks.TRELLIS.asItem(),
				ModBlocks.SPRINKLER.asItem(), ModBlocks.SCARECROW.asItem(), ModBlocks.OLIVE_LEAVES.asItem(), ModBlocks.LEMON_LEAVES.asItem(),
				ModItems.COOKBOOK, ModItems.GROOMING_BRUSH);
		game.getServer().runCommand("gamemode creative @a");
		for (int first = 0; first < items.size(); first += 9) {
			for (int slot = 0; slot < 9; slot++) {
				Item item = first + slot < items.size() ? items.get(first + slot) : Items.AIR;
				game.getServer().runCommand("item replace entity @a hotbar." + slot + " with " + BuiltInRegistries.ITEM.getKey(item));
			}
			context.waitTicks(20);
			context.takeScreenshot("furniture_hotbar");
		}
	}

	/**
	 * Prints how fast the game draws a big, ripe field of each crop, to compare 3D crops with flat ones. The carrots come
	 * first and last, and have to be about as fast both times, or something else slowed the game down.
	 */
	private static void cropSpeed(ClientGameTestContext context, TestSingleplayerContext game) {
		int seconds = 5;
		context.runOnClient(client -> {
			client.options.enableVsync().set(false);
			client.options.framerateLimit().set(260);
		});
		// Dry farmland would turn to dirt and drop its crops, and thousands of items slow everything down.
		game.getServer().runCommand("gamerule random_tick_speed 0");
		game.getServer().runCommand("tp @a 332 -52 40 180 35");
		for (Block crop : List.of(Blocks.CARROTS, ModBlocks.TOMATOES, ModBlocks.ONIONS, ModBlocks.TOMATOES, Blocks.CARROTS)) {
			game.getServer().runOnServer(server -> BlockPos.betweenClosed(300, Y - 1, -32, 363, Y - 1, 31).forEach(pos -> {
				int quietly = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;
				server.overworld().setBlock(pos, Blocks.FARMLAND.defaultBlockState(), quietly);
				server.overworld().setBlock(pos.above(), crop.defaultBlockState().setValue(BlockStateProperties.AGE_7, 7), quietly);
			}));
			game.getServer().runCommand("kill @e[type=item]");
			context.waitTicks(60);
			int total = 0;
			for (int second = 0; second < seconds; second++) {
				long start = System.nanoTime();
				while (System.nanoTime() - start < 1_000_000_000L) {
					context.waitTick();
				}
				total += context.computeOnClient(client -> client.getFps());
			}
			System.out.println("CROP SPEED " + BuiltInRegistries.BLOCK.getKey(crop) + ": " + total / seconds + " fps");
			context.takeScreenshot("crop_speed");
		}
		game.getServer().runCommand("gamerule random_tick_speed 3");
	}

	private static void tools(ClientGameTestContext context, TestSingleplayerContext game) {
		List<Item> tools = List.of(ModBlocks.KITCHEN_COUNTER.asItem(), ModBlocks.STOCKPOT.asItem(), ModBlocks.SKILLET.asItem(),
				ModBlocks.GRILL.asItem(), ModBlocks.BRICK_OVEN.asItem(), ModBlocks.MILLSTONE.asItem(), ModBlocks.BUTTER_CHURN.asItem(),
				ModBlocks.CHEESE_PRESS.asItem(), ModBlocks.AGING_SHELF.asItem());
		List<Item> butchery = List.of(ModBlocks.HANGING_HOOK.asItem(), ModBlocks.BUTCHERS_BLOCK.asItem(), ModBlocks.DRYING_RACK.asItem());
		game.getServer().runCommand("gamemode creative @a");
		for (int slot = 0; slot < tools.size(); slot++) {
			game.getServer().runCommand("item replace entity @a hotbar." + slot + " with " + BuiltInRegistries.ITEM.getKey(tools.get(slot)));
		}
		context.waitTicks(20);
		context.takeScreenshot("field_hotbar");
		for (int slot = 0; slot < butchery.size(); slot++) {
			game.getServer().runCommand("item replace entity @a hotbar." + slot + " with " + BuiltInRegistries.ITEM.getKey(butchery.get(slot)));
		}
		context.waitTicks(20);
		context.takeScreenshot("butchery_hotbar");
	}

	/** A pumpkin and dough to prepare, and four campfires: an empty pot, a full one, steaks in a dry pan, and flipped pancakes in a greased one. */
	private static void layKitchen(ServerLevel level) {
		List<ItemStack> food = List.of(new ItemStack(Items.PUMPKIN), new ItemStack(Items.WHEAT, 3));
		for (int i = 0; i < food.size(); i++) {
			BlockPos pos = new BlockPos(10 + i, Y, 0);
			level.setBlockAndUpdate(pos, ModBlocks.KITCHEN_COUNTER.defaultBlockState().setValue(ServingBlock.FACING, Direction.SOUTH));
			((ServingBlockEntity) level.getBlockEntity(pos)).setPile(0, food.get(i));
		}
		for (int x = 12; x < 16; x++) {
			level.setBlockAndUpdate(new BlockPos(x, Y, 0), Blocks.CAMPFIRE.defaultBlockState());
			level.setBlockAndUpdate(new BlockPos(x, Y + 1, 0), (x < 14 ? ModBlocks.STOCKPOT : ModBlocks.SKILLET).defaultBlockState()
					.setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH));
		}
		StockpotBlockEntity pot = (StockpotBlockEntity) level.getBlockEntity(new BlockPos(13, Y + 1, 0));
		List.of(Items.BEETROOT, Items.POTATO, Items.MUTTON).forEach(item -> pot.add(new ItemStack(item)));
		SkilletBlockEntity steaks = (SkilletBlockEntity) level.getBlockEntity(new BlockPos(14, Y + 1, 0));
		for (int i = 0; i < 4; i++) {
			steaks.add(new ItemStack(Items.BEEF));
		}
		SkilletBlockEntity pancakes = (SkilletBlockEntity) level.getBlockEntity(new BlockPos(15, Y + 1, 0));
		List.of(Items.POTATO, Items.POTATO, Items.EGG, ModItems.ONION).forEach(item -> pancakes.add(new ItemStack(item)));
		pancakes.grease(new ItemStack(ModItems.COOKING_OIL), 4);
		pancakes.flip();
	}

	/** The rest of the hearth, all in use: a grill, a lit oven, a millstone, and everything for dairy. */
	private static void buildHearth(ServerLevel level) {
		List<Block> blocks = List.of(ModBlocks.GRILL, ModBlocks.BRICK_OVEN, ModBlocks.MILLSTONE, ModBlocks.BUTTER_CHURN,
				ModBlocks.CHEESE_PRESS, ModBlocks.AGING_SHELF);
		for (int i = 0; i < blocks.size(); i++) {
			level.setBlockAndUpdate(new BlockPos(31 + i, Y, 0), blocks.get(i).defaultBlockState()
					.setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH));
		}
		GrillBlockEntity grill = (GrillBlockEntity) level.getBlockEntity(new BlockPos(31, Y, 0));
		List<Item> food = List.of(Items.BEEF, Items.SALMON, ModItems.CORN, Items.POTATO);
		for (int spot = 0; spot < food.size(); spot++) {
			ItemStack stack = new ItemStack(food.get(spot));
			grill.put(spot, stack, GrillBlockEntity.recipe(level, stack).orElseThrow());
		}
		grill.flip(1);

		BrickOvenBlockEntity oven = (BrickOvenBlockEntity) level.getBlockEntity(new BlockPos(32, Y, 0));
		for (int i = 0; i < 3; i++) {
			oven.addWood(new ItemStack(Items.OAK_LOG));
		}
		oven.light();
		List<Item> doughs = List.of(ModItems.WHEAT_DOUGH, Items.POTATO, ModItems.WHEAT_DOUGH);
		for (int spot = 0; spot < doughs.size(); spot++) {
			ItemStack stack = new ItemStack(doughs.get(spot));
			oven.put(spot, stack, TimedRecipe.Kind.BAKING.find(level, stack).orElseThrow());
		}

		MachineBlockEntity millstone = (MachineBlockEntity) level.getBlockEntity(new BlockPos(33, Y, 0));
		millstone.add(new ItemStack(Items.WHEAT), 5);
		MachineBlockEntity press = (MachineBlockEntity) level.getBlockEntity(new BlockPos(35, Y, 0));
		press.add(new ItemStack(ModItems.CHEESE_CURDS), 4);
		for (int i = 0; i < 5; i++) {
			millstone.work();
		}
		press.work();
		press.work();
		ServingBlockEntity shelf = (ServingBlockEntity) level.getBlockEntity(new BlockPos(36, Y, 0));
		shelf.setPile(0, new ItemStack(ModItems.FRESH_CHEESE_WHEEL));
		shelf.setPile(3, new ItemStack(ModItems.AGED_CHEESE_WHEEL));
	}

	/** Carcasses on hooks with and without their hides, two on butcher's blocks, and racks with and without smoke. */
	private static void buildButchery(ServerLevel level) {
		List<Item> hanging = List.of(ModItems.COW_CARCASS, ModItems.SHEEP_CARCASS, ModItems.SIDE_OF_BEEF, ModItems.SIDE_OF_PORK);
		for (int x = 0; x < hanging.size(); x++) {
			level.setBlockAndUpdate(new BlockPos(42 + x, Y + 3, 0), Blocks.SPRUCE_PLANKS.defaultBlockState());
			fill(level, new BlockPos(42 + x, Y + 2, 0), ModBlocks.HANGING_HOOK, hanging.get(x));
		}
		fill(level, new BlockPos(43, Y, 0), ModBlocks.BUTCHERS_BLOCK, ModItems.SIDE_OF_BEEF);
		fill(level, new BlockPos(44, Y, 0), ModBlocks.BUTCHERS_BLOCK, Items.AIR);

		level.setBlockAndUpdate(new BlockPos(47, Y, 0), Blocks.CAMPFIRE.defaultBlockState());
		for (int x = 47; x < 49; x++) {
			BlockPos pos = new BlockPos(x, x == 47 ? Y + 1 : Y, 0);
			level.setBlockAndUpdate(pos, ModBlocks.DRYING_RACK.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.SOUTH));
			DryingRackBlockEntity rack = (DryingRackBlockEntity) level.getBlockEntity(pos);
			List<Item> meat = List.of(ModItems.RAW_HAM, ModItems.RAW_SAUSAGE, ModItems.PORK_BELLY, ModItems.RAW_HIDE);
			for (int spot = 0; spot < 4; spot++) {
				ItemStack stack = new ItemStack(meat.get(spot));
				rack.put(spot, stack, DryingRackBlockEntity.recipe(level, stack).orElseThrow());
			}
		}
	}

	/** Ducks held still in every pose: standing, floating, dabbling, and flying, with ducklings. */
	private static void fillPond(ServerLevel level) {
		for (int x = 69; x < 76; x++) {
			for (int z = -3; z < 0; z++) {
				level.setBlockAndUpdate(new BlockPos(x, Y - 1, z), Blocks.WATER.defaultBlockState());
			}
		}
		double surface = Y - 0.36;
		pose(level, 70, surface, -1, false);
		pose(level, 71.5, surface, -1, false).addTag(POSER);
		pose(level, 73, surface + 0.15, -1, true);
		pose(level, 70, Y, 0.6, false);
		pose(level, 71.5, Y, 0.6, true);
		pose(level, 74, Y + 0.6, 0.6, false);
	}

	/** A hen, a poult, a tom, and a tom that shows off. */
	private static void gatherTurkeys(ServerLevel level) {
		stand(level, new Turkey(ModEntities.TURKEY, level), 82, Y, 0, false).setTom(false);
		stand(level, new Turkey(ModEntities.TURKEY, level), 83.2, Y, 0.6, true);
		stand(level, new Turkey(ModEntities.TURKEY, level), 84.4, Y, 0, false).setTom(true);
		Turkey proud = stand(level, new Turkey(ModEntities.TURKEY, level), 86.2, Y, 0, false);
		proud.setTom(true);
		proud.addTag(POSER);
	}

	private static void gatherQuail(ServerLevel level) {
		stand(level, new Quail(ModEntities.QUAIL, level), 94, Y, 0, false);
		stand(level, new Quail(ModEntities.QUAIL, level), 95, Y, 0.4, true);
		stand(level, new Quail(ModEntities.QUAIL, level), 96, Y + 0.7, 0, false);
	}

	/** A doe, a fawn, a buck, and a doe that grazes. */
	private static void gatherDeer(ServerLevel level) {
		stand(level, new Deer(ModEntities.DEER, level), 102.5, Y, 0, false).setBuck(false);
		stand(level, new Deer(ModEntities.DEER, level), 104, Y, 1, true);
		stand(level, new Deer(ModEntities.DEER, level), 105.5, Y, 0, false).setBuck(true);
		Deer grazing = stand(level, new Deer(ModEntities.DEER, level), 108, Y, 0, false);
		grazing.setBuck(false);
		grazing.addTag(POSER);
	}

	/** Crabs on a beach, with an empty, a baited, and a full trap behind them. */
	private static void gatherCrabs(ServerLevel level) {
		BlockPos.betweenClosed(111, Y - 1, -4, 119, Y - 1, 2).forEach(pos -> level.setBlockAndUpdate(pos, Blocks.SAND.defaultBlockState()));
		int x = 113;
		for (CrabTrapBlock.Contents contents : CrabTrapBlock.Contents.values()) {
			level.setBlockAndUpdate(new BlockPos(x, Y, -2), ModBlocks.CRAB_TRAP.defaultBlockState().setValue(CrabTrapBlock.CONTENTS, contents));
			x += 2;
		}
		stand(level, new Crab(ModEntities.CRAB, level), 113.5, Y, 0.5, false);
		stand(level, new Crab(ModEntities.CRAB, level), 115, Y, 1, true);
		stand(level, new Crab(ModEntities.CRAB, level), 116.5, Y, 0.5, false).addTag(POSER);
	}

	private static void strikePoses(ServerLevel level, boolean posing) {
		level.getEntities(EntityTypeTest.forClass(PastureAnimal.class), animal -> animal.entityTags().contains(POSER)).forEach(animal -> animal.setPosing(posing));
	}

	private static Duck pose(ServerLevel level, double x, double y, double z, boolean baby) {
		return stand(level, new Duck(ModEntities.DUCK, level), x, y, z, baby);
	}

	/** Holds an animal still for its picture. */
	private static <T extends PastureAnimal> T stand(ServerLevel level, T animal, double x, double y, double z, boolean baby) {
		animal.setBaby(baby);
		animal.setNoAi(true);
		animal.setNoGravity(true);
		animal.snapTo(x, y, z, 40, 0);
		animal.setYBodyRot(40);
		animal.setYHeadRot(40);
		level.addFreshEntity(animal);
		return animal;
	}

	private static void fill(ServerLevel level, BlockPos pos, Block block, Item item) {
		level.setBlockAndUpdate(pos, block.defaultBlockState().setValue(ServingBlock.FACING, Direction.SOUTH));
		((ServingBlockEntity) level.getBlockEntity(pos)).setPile(0, new ItemStack(item));
	}

	/** A row for each crop, youngest at the back and ripe in front, with the wild plant nearest the camera. */
	private static void plantField(ServerLevel level) {
		int[] ages = {0, 2, 5, 7};
		List<Block> crops = List.of(ModBlocks.TOMATOES, ModBlocks.ONIONS, ModBlocks.CABBAGES, ModBlocks.GARLIC, ModBlocks.CORN, ModBlocks.RICE);
		List<Block> wild = List.of(ModBlocks.WILD_TOMATOES, ModBlocks.WILD_ONIONS, ModBlocks.WILD_CABBAGES, ModBlocks.WILD_GARLIC, ModBlocks.WILD_CORN);
		for (int i = 0; i < crops.size(); i++) {
			boolean rice = crops.get(i) == ModBlocks.RICE;
			for (int z = 0; z < ages.length; z++) {
				BlockPos pos = new BlockPos(21 + i, rice ? Y - 1 : Y, z);
				level.setBlockAndUpdate(pos.below(), (rice ? Blocks.MUD : Blocks.FARMLAND).defaultBlockState());
				if (rice) {
					level.setBlockAndUpdate(pos, Blocks.WATER.defaultBlockState());
				}
				BlockState crop = crops.get(i).defaultBlockState().setValue(BlockStateProperties.AGE_7, ages[z]);
				if (crop.getBlock() instanceof TallCropBlock && ages[z] >= TallCropBlock.TALL_AGE) {
					DoublePlantBlock.placeAt(level, crop, pos, Block.UPDATE_ALL);
				} else {
					level.setBlockAndUpdate(pos, DoublePlantBlock.copyWaterloggedFrom(level, pos, crop));
				}
			}
			if (i < wild.size()) {
				level.setBlockAndUpdate(new BlockPos(21 + i, Y, ages.length), wild.get(i).defaultBlockState());
			}
		}
	}

	/** In front, every fill of the trough and nest box, and the crocks. Behind them a sprinkler, a scarecrow, and the trellises. */
	private static void buildFarm(ServerLevel level) {
		for (int fill = 0; fill < 4; fill++) {
			BlockPos front = new BlockPos(200 + fill, Y, 2);
			level.setBlockAndUpdate(front, ModBlocks.TROUGH.defaultBlockState().setValue(TroughBlock.FACING, Direction.SOUTH).setValue(TroughBlock.FILL, fill));
			level.setBlockAndUpdate(front.east(5), ModBlocks.NEST_BOX.defaultBlockState().setValue(NestBoxBlock.FACING, Direction.SOUTH)
					.setValue(NestBoxBlock.EGGS, fill));
		}
		for (int growth = 0; growth <= TrellisBlock.RIPE; growth++) {
			for (int y = 0; y < 2; y++) {
				level.setBlockAndUpdate(new BlockPos(202 + growth, Y + y, -1), ModBlocks.TRELLIS.defaultBlockState().setValue(TrellisBlock.GROWTH, growth));
			}
		}
		FermentingCrockBlock.Stage[] stages = FermentingCrockBlock.Stage.values();
		for (int i = 0; i < stages.length; i++) {
			level.setBlockAndUpdate(new BlockPos(203 + i, Y, 3), ModBlocks.FERMENTING_CROCK.defaultBlockState()
					.setValue(FermentingCrockBlock.FACING, Direction.SOUTH).setValue(FermentingCrockBlock.STAGE, stages[i]));
		}
		FermentingCrockBlockEntity filling = (FermentingCrockBlockEntity) level.getBlockEntity(new BlockPos(203, Y, 3));
		// A third one would close the lid.
		filling.add(new ItemStack(ModItems.CABBAGE));
		filling.add(new ItemStack(ModItems.CABBAGE));
		BlockPos well = new BlockPos(209, Y - 1, 0);
		level.setBlockAndUpdate(well, Blocks.WATER.defaultBlockState());
		level.setBlockAndUpdate(well.above(), ModBlocks.SPRINKLER.defaultBlockState());
		BlockPos stand = new BlockPos(200, Y, 0);
		BlockState scarecrow = ModBlocks.SCARECROW.defaultBlockState().setValue(ScarecrowBlock.FACING, Direction.SOUTH);
		level.setBlock(stand, scarecrow, Block.UPDATE_CLIENTS);
		level.setBlockAndUpdate(stand.above(), scarecrow.setValue(ScarecrowBlock.HALF, DoubleBlockHalf.UPPER));
	}

	/** A table of five by two with chairs around it, and one of each piece of tableware. */
	private static void setDiningTable(ServerLevel level) {
		for (int x = 220; x < 225; x++) {
			for (int z = -1; z <= 0; z++) {
				BlockPos pos = new BlockPos(x, Y, z);
				level.setBlockAndUpdate(pos, ModBlocks.DINING_TABLE.defaultBlockState());
				for (Direction side : List.of(Direction.EAST, Direction.WEST, Direction.NORTH, Direction.SOUTH)) {
					BlockState state = level.getBlockState(pos.relative(side));
					if (state.is(ModBlocks.DINING_TABLE)) {
						level.setBlockAndUpdate(pos, level.getBlockState(pos).setValue(DiningTableBlock.CONNECTED.get(side), true));
						level.setBlockAndUpdate(pos.relative(side), state.setValue(DiningTableBlock.CONNECTED.get(side.getOpposite()), true));
					}
				}
			}
		}
		BlockState chair = ModBlocks.CHAIR.defaultBlockState();
		for (int x = 220; x < 225; x += 2) {
			level.setBlockAndUpdate(new BlockPos(x, Y, 1), chair.setValue(ChairBlock.FACING, Direction.NORTH));
			level.setBlockAndUpdate(new BlockPos(x, Y, -2), chair.setValue(ChairBlock.FACING, Direction.SOUTH));
		}
		put(level, 220, 0, ModBlocks.SERVING_BOWL).setPile(0, new ItemStack(Items.APPLE, 6));
		put(level, 221, -1, ModBlocks.CAKE_STAND).setPile(0, new ItemStack(Items.CAKE));
		put(level, 222, -1, ModBlocks.ROASTING_DISH).setPile(0, new ItemStack(ModItems.CRAB_BOIL, 4));
		put(level, 223, 0, ModBlocks.MUG);
		put(level, 224, 0, ModBlocks.MUG).setPile(0, new ItemStack(ModItems.PUMPKIN_SPICE_HOT_CHOCOLATE));
	}

	private static ServingBlockEntity put(ServerLevel level, int x, int z, Block block) {
		BlockPos pos = new BlockPos(x, Y + 1, z);
		// Facing the camera, as if the player had placed it.
		level.setBlockAndUpdate(pos, block.defaultBlockState().setValue(ServingBlock.FACING, Direction.SOUTH));
		return (ServingBlockEntity) level.getBlockEntity(pos);
	}
}
