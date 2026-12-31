package io.github.jaspeterson.pasturepantry.test;

import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.butchery.DryingRackBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.PrepBlockEntity;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;

public class ButcheryTest {
	private static final BlockPos BLOCK = new BlockPos(1, 2, 1);
	private static final int DRYING = 6000;
	private static final int SMOKING = 2400;

	@GameTest
	public void cleaverTakesTheWholeAnimal(GameTestHelper helper) {
		Map<EntityType<? extends Mob>, Item> animals = Map.of(EntityTypes.COW, ModItems.COW_CARCASS, EntityTypes.MOOSHROOM, ModItems.COW_CARCASS,
				EntityTypes.PIG, ModItems.PIG_CARCASS, EntityTypes.SHEEP, ModItems.SHEEP_CARCASS,
				EntityTypes.CHICKEN, ModItems.CHICKEN_CARCASS, EntityTypes.RABBIT, ModItems.RABBIT_CARCASS,
				ModEntities.DUCK, ModItems.DUCK_CARCASS, ModEntities.TURKEY, ModItems.TURKEY_CARCASS,
				ModEntities.DEER, ModItems.DEER_CARCASS);
		animals.forEach((animal, carcass) -> {
			kill(helper, helper.spawn(animal, BLOCK), ModItems.CLEAVER);
			helper.assertValueEqual(dropped(helper, carcass), 1, "carcasses from " + animal);
			for (Item usual : new Item[] {Items.BEEF, Items.LEATHER, Items.PORKCHOP, Items.MUTTON, Items.WOOL.white(), Items.CHICKEN, Items.FEATHER, Items.RABBIT, Items.RABBIT_HIDE, ModItems.RAW_DUCK, ModItems.RAW_TURKEY, ModItems.RAW_VENISON}) {
				helper.assertValueEqual(dropped(helper, usual), 0, usual + " from " + animal);
			}
			helper.killAllEntitiesOfClass(ItemEntity.class);
		});
		helper.succeed();
	}

	@GameTest
	public void otherKillsDontChange(GameTestHelper helper) {
		kill(helper, helper.spawn(EntityTypes.COW, BLOCK), Items.IRON_SWORD);
		helper.assertValueEqual(dropped(helper, ModItems.COW_CARCASS), 0, "carcasses");
		helper.assertTrue(dropped(helper, Items.BEEF) > 0, "A sword should give beef");
		helper.succeed();
	}

	@GameTest
	public void woolStaysOnTheCarcass(GameTestHelper helper) {
		for (boolean sheared : new boolean[] {false, true}) {
			Sheep sheep = helper.spawn(EntityTypes.SHEEP, BLOCK);
			sheep.setColor(DyeColor.BLUE);
			sheep.setSheared(sheared);
			kill(helper, sheep, ModItems.CLEAVER);
			ItemStack carcass = helper.getEntities(EntityTypes.ITEM).getFirst().getItem().copy();
			helper.killAllEntitiesOfClass(ItemEntity.class);

			PrepBlockEntity hook = hook(helper);
			Player player = helper.makeMockPlayer(GameType.SURVIVAL);
			player.getInventory().setItem(player.getInventory().getSelectedSlot(), carcass);
			Hands.click(helper, player, BLOCK);
			Hands.hold(player, ModItems.KITCHEN_KNIFE, 1);
			Hands.click(helper, player, BLOCK, 4);
			helper.assertTrue(hook.food().is(ModItems.SIDE_OF_LAMB), "The lamb should still hang there");
			helper.assertValueEqual(dropped(helper, Items.WOOL.blue()), sheared ? 0 : 2, "blue wool");
			helper.assertValueEqual(dropped(helper, ModItems.RAW_HIDE), sheared ? 1 : 0, "hides");
			hook.setPile(0, ItemStack.EMPTY);
			helper.killAllEntitiesOfClass(ItemEntity.class);
		}
		helper.succeed();
	}

	@GameTest
	public void fromHookToCuts(GameTestHelper helper) {
		PrepBlockEntity hook = hook(helper);
		BlockPos counter = BLOCK.east(2);
		helper.setBlock(counter, ModBlocks.BUTCHERS_BLOCK);
		PrepBlockEntity block = helper.getBlockEntity(counter, PrepBlockEntity.class);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);

		Hands.hold(player, ModItems.COW_CARCASS, 2);
		Hands.click(helper, player, counter);
		helper.assertTrue(block.food().isEmpty(), "A carcass should be skinned before it is chopped");
		Hands.click(helper, player, BLOCK, 2);
		helper.assertValueEqual(player.getMainHandItem().getCount(), 1, "carcasses left, since a hook holds one");
		ItemStack knife = Hands.hold(player, ModItems.KITCHEN_KNIFE, 1);
		Hands.click(helper, player, BLOCK, 4);
		helper.assertValueEqual(knife.getDamageValue(), 1, "wear on the knife");
		helper.assertValueEqual(dropped(helper, ModItems.RAW_HIDE), 2, "hides");
		Hands.empty(player);
		Hands.click(helper, player, BLOCK);
		helper.assertTrue(hook.food().isEmpty(), "The side should come off the hook");

		ItemStack side = Hands.find(player, ModItems.SIDE_OF_BEEF);
		helper.assertValueEqual(side.getCount(), 1, "sides of beef");
		Hands.hold(player, ModItems.SIDE_OF_BEEF, 1);
		Hands.click(helper, player, counter);
		Hands.hold(player, ModItems.KITCHEN_KNIFE, 1);
		Hands.click(helper, player, counter, 5);
		helper.assertValueEqual(dropped(helper, Items.BEEF), 0, "beef cut with a kitchen knife");
		Hands.hold(player, ModItems.CLEAVER, 1);
		Hands.click(helper, player, counter, 5);
		Map.of(Items.BEEF, 3, ModItems.RAW_RIBS, 2, ModItems.ANIMAL_FAT, 2, Items.BONE, 2)
				.forEach((cut, count) -> helper.assertValueEqual(dropped(helper, cut), count, cut + " from a side of beef"));
		helper.succeed();
	}

	@GameTest
	public void hookNeedsACeiling(GameTestHelper helper) {
		hook(helper);
		helper.setBlock(BLOCK.above(), Blocks.AIR);
		helper.assertBlockNotPresent(ModBlocks.HANGING_HOOK, BLOCK);
		helper.succeed();
	}

	@GameTest
	public void racksDryAnywhereAndSmokeOverACampfire(GameTestHelper helper) {
		DryingRackBlockEntity rack = rack(helper, BLOCK);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Item[] raw = {ModItems.RAW_HIDE, Items.BEEF, ModItems.RAW_HAM, ModItems.PORK_BELLY};
		for (Item item : raw) {
			Hands.hold(player, item, 1);
			Hands.click(helper, player, BLOCK);
			helper.assertTrue(player.getMainHandItem().isEmpty(), "The rack should take " + item);
		}
		rack.dry(helper.getLevel(), DRYING - 1);
		helper.assertTrue(rack.findDone(0) < 0, "Nothing should be ready yet");
		rack.dry(helper.getLevel(), 1);
		Hands.empty(player);
		Hands.click(helper, player, BLOCK, 4);
		helper.assertValueEqual(player.getInventory().countItem(Items.LEATHER), 1, "leather");
		helper.assertValueEqual(player.getInventory().countItem(ModItems.JERKY), 2, "jerky");
		helper.assertTrue(rack.isWaitingForSmoke(), "Ham and bacon need smoke");

		helper.setBlock(BLOCK.below(), Blocks.CAMPFIRE);
		rack.dry(helper.getLevel(), SMOKING);
		Hands.click(helper, player, BLOCK, 4);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.SMOKED_HAM), 1, "smoked hams");
		helper.assertValueEqual(player.getInventory().countItem(ModItems.BACON), 2, "bacon");
		helper.assertTrue(rack.isEmpty(), "Everything should be taken");
		helper.succeed();
	}

	@GameTest
	public void smokeRisesThroughRacksButNotStone(GameTestHelper helper) {
		helper.setBlock(BLOCK, Blocks.CAMPFIRE);
		DryingRackBlockEntity low = rack(helper, BLOCK.above());
		DryingRackBlockEntity high = rack(helper, BLOCK.above(3));
		helper.assertTrue(low.hasSmoke() && high.hasSmoke(), "Both racks should be in the smoke");
		helper.setBlock(BLOCK.above(2), Blocks.STONE);
		helper.assertFalse(high.hasSmoke(), "Stone should block the smoke");
		helper.succeed();
	}

	@GameTest
	public void hangingThingsComeBackRaw(GameTestHelper helper) {
		DryingRackBlockEntity rack = rack(helper, BLOCK);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.RAW_SAUSAGE, 1);
		Hands.click(helper, player, BLOCK);
		Hands.click(helper, player, BLOCK);
		helper.assertFalse(rack.isEmpty(), "A plain click shouldn't take what isn't ready");
		player.setShiftKeyDown(true);
		Hands.click(helper, player, BLOCK);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.RAW_SAUSAGE), 1, "sausages taken back");
		helper.succeed();
	}

	private static PrepBlockEntity hook(GameTestHelper helper) {
		helper.setBlock(BLOCK.above(), Blocks.STONE);
		helper.setBlock(BLOCK, ModBlocks.HANGING_HOOK);
		return helper.getBlockEntity(BLOCK, PrepBlockEntity.class);
	}

	private static DryingRackBlockEntity rack(GameTestHelper helper, BlockPos pos) {
		helper.setBlock(pos, ModBlocks.DRYING_RACK);
		return helper.getBlockEntity(pos, DryingRackBlockEntity.class);
	}

	private static void kill(GameTestHelper helper, Mob animal, Item weapon) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, weapon, 1);
		animal.hurtServer(helper.getLevel(), helper.getLevel().damageSources().playerAttack(player), 100);
		helper.assertTrue(animal.isDeadOrDying(), "The animal should be dead");
	}

	/** How many of an item are lying around. */
	private static int dropped(GameTestHelper helper, Item item) {
		return helper.getEntities(EntityTypes.ITEM).stream().map(ItemEntity::getItem).filter(stack -> stack.is(item))
				.mapToInt(ItemStack::getCount).sum();
	}
}
