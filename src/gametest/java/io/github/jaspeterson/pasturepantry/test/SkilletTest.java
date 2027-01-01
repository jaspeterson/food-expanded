package io.github.jaspeterson.pasturepantry.test;

import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.SkilletBlockEntity.Stage;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;

public class SkilletTest {
	private static final BlockPos FIRE = new BlockPos(1, 1, 1);
	private static final BlockPos PAN = FIRE.above();
	/** The default time for each side. */
	private static final int SIDE = 160;

	@GameTest
	public void simpleFoodsFry(GameTestHelper helper) {
		SkilletBlockEntity pan = place(helper);
		Map<Item, Item> foods = Map.of(Items.EGG, ModItems.FRIED_EGG, Items.BEEF, Items.COOKED_BEEF,
				Items.PORKCHOP, Items.COOKED_PORKCHOP, Items.MUTTON, Items.COOKED_MUTTON, Items.CHICKEN, Items.COOKED_CHICKEN,
				Items.RABBIT, Items.COOKED_RABBIT, Items.COD, Items.COOKED_COD, Items.SALMON, Items.COOKED_SALMON);
		foods.forEach((raw, cooked) -> {
			Player player = helper.makeMockPlayer(GameType.SURVIVAL);
			Hands.hold(player, raw, 1);
			Hands.click(helper, player, PAN);
			fry(helper, player, pan);
			helper.assertValueEqual(player.getInventory().countItem(cooked), 1, cooked + " fried");
			assertStage(helper, pan, Stage.EMPTY);
		});
		helper.succeed();
	}

	@GameTest
	public void pancakesNeedAllTheirIngredients(GameTestHelper helper) {
		SkilletBlockEntity pan = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		for (Item ingredient : new Item[] {Items.POTATO, ModItems.ONION, Items.POTATO}) {
			Hands.hold(player, ingredient, 1);
			Hands.click(helper, player, PAN);
			helper.assertTrue(player.getMainHandItem().isEmpty(), "The pan should take " + ingredient);
			assertStage(helper, pan, Stage.NEEDS_MORE);
		}
		Hands.hold(player, Items.BEEF, 1);
		Hands.click(helper, player, PAN);
		helper.assertValueEqual(pan.ingredients().size(), 3, "ingredients after trying to add beef");
		Hands.hold(player, Items.EGG, 1);
		Hands.click(helper, player, PAN);
		fry(helper, player, pan);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.POTATO_PANCAKES), 4, "pancakes");
		helper.succeed();
	}

	@GameTest
	public void timelyFlipInAGreasedPanBrownsFood(GameTestHelper helper) {
		SkilletBlockEntity pan = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.COOKING_OIL, 2);
		Hands.click(helper, player, PAN, 2);
		helper.assertValueEqual(player.getMainHandItem().getCount(), 1, "oil left, since a greased pan needs no more");
		helper.assertValueEqual(player.getInventory().countItem(Items.GLASS_BOTTLE), 1, "bottles returned");

		// Four rounds are browned, four steaks at a time. By the fifth the pan is dry.
		int plain = new ItemStack(Items.COOKED_BEEF).get(DataComponents.FOOD).nutrition();
		for (int round = 1; round <= 5; round++) {
			player.getInventory().clearContent();
			Hands.hold(player, Items.BEEF, 5);
			Hands.click(helper, player, PAN, 5);
			helper.assertValueEqual(player.getMainHandItem().getCount(), 1, "steaks that don't fit");
			// The leftover steak stays in hand, and must not get in the way of flipping and taking.
			fry(helper, player, pan);
			helper.assertValueEqual(player.getInventory().countItem(Items.COOKED_BEEF), 4, "steaks in round " + round);
			ItemStack steak = Hands.find(player, Items.COOKED_BEEF);
			helper.assertValueEqual(steak.get(DataComponents.FOOD).nutrition(), round <= 4 ? plain + 2 : plain, "hunger in round " + round);
		}
		helper.succeed();
	}

	@GameTest
	public void butterLastsLongerThanOil(GameTestHelper helper) {
		SkilletBlockEntity pan = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		for (Item ingredient : new Item[] {ModItems.COOKING_OIL, ModItems.BUTTER}) {
			Hands.hold(player, ingredient, 1);
			Hands.click(helper, player, PAN);
			helper.assertFalse(player.getMainHandItem().is(ingredient), "The pan should take " + ingredient);
		}
		for (int round = 1; round <= 8; round++) {
			helper.assertTrue(pan.isGreased(), "Butter should last through round " + round);
			for (Item ingredient : new Item[] {Items.BREAD, ModItems.AGED_CHEESE, Items.BREAD}) {
				Hands.hold(player, ingredient, 1);
				Hands.click(helper, player, PAN);
			}
			fry(helper, player, pan);
		}
		helper.assertFalse(pan.isGreased(), "The butter should be used up");
		helper.assertValueEqual(player.getInventory().countItem(ModItems.GRILLED_CHEESE), 16, "grilled cheese");
		helper.succeed();
	}

	@GameTest
	public void lateFlipOnlyLosesTheBonus(GameTestHelper helper) {
		SkilletBlockEntity pan = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		pan.grease(new ItemStack(ModItems.COOKING_OIL), 4);
		Hands.hold(player, Items.EGG, 1);
		Hands.click(helper, player, PAN);
		cook(helper, pan, SIDE * 10);
		assertStage(helper, pan, Stage.NEEDS_FLIP);
		Hands.click(helper, player, PAN);
		// Putting the fire out pauses it.
		helper.setBlock(FIRE, Blocks.STONE);
		cook(helper, pan, SIDE * 2);
		assertStage(helper, pan, Stage.NO_HEAT);
		helper.setBlock(FIRE, Blocks.CAMPFIRE);
		cook(helper, pan, SIDE);
		Hands.click(helper, player, PAN);
		ItemStack egg = Hands.find(player, ModItems.FRIED_EGG);
		helper.assertTrue(ItemStack.isSameItemSameComponents(egg, new ItemStack(ModItems.FRIED_EGG)), "A late egg should be a plain one");
		helper.succeed();
	}

	@GameTest
	public void foodCanBeTakenBackBeforeTheFlip(GameTestHelper helper) {
		SkilletBlockEntity pan = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.BEEF, 1);
		Hands.click(helper, player, PAN);
		cook(helper, pan, SIDE / 2);
		player.setShiftKeyDown(true);
		Hands.click(helper, player, PAN);
		helper.assertValueEqual(player.getInventory().countItem(Items.BEEF), 1, "beef taken back");
		assertStage(helper, pan, Stage.EMPTY);
		helper.succeed();
	}

	private static SkilletBlockEntity place(GameTestHelper helper) {
		helper.setBlock(FIRE, Blocks.CAMPFIRE);
		helper.setBlock(PAN, ModBlocks.SKILLET);
		return helper.getBlockEntity(PAN, SkilletBlockEntity.class);
	}

	/** Cooks both sides, flipping right on time, and takes the food. */
	private static void fry(GameTestHelper helper, Player player, SkilletBlockEntity pan) {
		cook(helper, pan, SIDE);
		assertStage(helper, pan, Stage.NEEDS_FLIP);
		Hands.click(helper, player, PAN);
		cook(helper, pan, SIDE);
		assertStage(helper, pan, Stage.READY);
		Hands.click(helper, player, PAN);
	}

	/** Runs the pan without waiting for real time to pass. */
	private static void cook(GameTestHelper helper, SkilletBlockEntity pan, int ticks) {
		for (int i = 0; i < ticks; i++) {
			SkilletBlockEntity.serverTick(helper.getLevel(), pan.getBlockPos(), pan.getBlockState(), pan);
		}
	}

	private static void assertStage(GameTestHelper helper, SkilletBlockEntity pan, Stage expected) {
		helper.assertValueEqual(pan.stage(), expected, "stage of the pan");
	}
}
