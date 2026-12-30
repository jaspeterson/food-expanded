package io.github.jaspeterson.pasturepantry.test;

import java.util.Map;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.kitchen.BrickOvenBlock;
import io.github.jaspeterson.pasturepantry.kitchen.BrickOvenBlockEntity;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;

public class BrickOvenTest {
	private static final BlockPos OVEN = new BlockPos(1, 1, 1);
	private static final int BAKE = 400;

	@GameTest
	public void bakesOverAWoodFire(GameTestHelper helper) {
		BrickOvenBlockEntity oven = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.WHEAT_DOUGH, 1);
		Hands.click(helper, player, OVEN);
		bake(helper, oven, BAKE);
		helper.assertFalse(oven.hasDone(), "Nothing should bake without a fire");

		ItemStack flint = Hands.hold(player, Items.FLINT_AND_STEEL, 1);
		Hands.click(helper, player, OVEN);
		helper.assertFalse(oven.isLit(), "An oven with no wood shouldn't light");
		Hands.hold(player, Items.OAK_LOG, 5);
		Hands.click(helper, player, OVEN, 5);
		helper.assertValueEqual(player.getMainHandItem().getCount(), 2, "logs that don't fit");
		player.setItemInHand(InteractionHand.MAIN_HAND, flint);
		Hands.click(helper, player, OVEN);
		helper.assertBlockProperty(OVEN, BrickOvenBlock.LIT, true);
		helper.assertValueEqual(flint.getDamageValue(), 1, "wear on the flint and steel");

		bake(helper, oven, BAKE);
		Hands.empty(player);
		Hands.click(helper, player, OVEN);
		int plain = new ItemStack(Items.BREAD).get(DataComponents.FOOD).nutrition();
		helper.assertValueEqual(Hands.find(player, Items.BREAD).get(DataComponents.FOOD).nutrition(), plain + 2, "hunger from golden bread");

		// Three logs burn down one at a time, and then the fire goes out.
		bake(helper, oven, BrickOvenBlockEntity.LOG_TIME);
		helper.assertBlockProperty(OVEN, BrickOvenBlock.WOOD, 2);
		bake(helper, oven, BrickOvenBlockEntity.LOG_TIME * 2);
		helper.assertBlockProperty(OVEN, BrickOvenBlock.WOOD, 0);
		helper.assertBlockProperty(OVEN, BrickOvenBlock.LIT, false);
		helper.succeed();
	}

	@GameTest
	public void everythingBakes(GameTestHelper helper) {
		BrickOvenBlockEntity oven = place(helper);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		oven.addWood(new ItemStack(Items.OAK_LOG));
		oven.light();
		Map<Item, Item> foods = Map.of(Items.POTATO, Items.BAKED_POTATO, ModItems.UNBAKED_COBBLER, ModItems.APPLE_BERRY_COBBLER,
				ModItems.UNBAKED_PIZZA, ModItems.GARDEN_PIZZA, ModItems.UNCOOKED_ROAST, ModItems.SUNDAY_ROAST);
		foods.keySet().forEach(raw -> {
			Hands.hold(player, raw, 1);
			Hands.click(helper, player, OVEN);
			helper.assertTrue(player.getMainHandItem().isEmpty(), "The oven should take " + raw);
		});
		// Left in too long, food is still good but plain.
		bake(helper, oven, BAKE * 2);
		Hands.click(helper, player, OVEN);
		foods.values().forEach(baked -> helper.assertTrue(
				ItemStack.isSameItemSameComponents(Hands.find(player, baked), new ItemStack(baked)), "Expected a plain " + baked));
		Hands.hold(player, ModItems.UNBAKED_POT_PIE, 1);
		Hands.click(helper, player, OVEN);
		bake(helper, oven, BAKE);
		Hands.click(helper, player, OVEN);
		helper.assertValueEqual(player.getInventory().countItem(ModItems.HARVEST_POT_PIE), 1, "pot pies");
		helper.assertTrue(oven.isEmpty(), "One click should take out everything");
		helper.succeed();
	}

	private static BrickOvenBlockEntity place(GameTestHelper helper) {
		helper.setBlock(OVEN, ModBlocks.BRICK_OVEN);
		return helper.getBlockEntity(OVEN, BrickOvenBlockEntity.class);
	}

	/** Runs the oven without waiting for real time to pass. */
	private static void bake(GameTestHelper helper, BrickOvenBlockEntity oven, int ticks) {
		for (int i = 0; i < ticks; i++) {
			BrickOvenBlockEntity.serverTick(helper.getLevel(), oven.getBlockPos(), oven.getBlockState(), oven);
		}
	}
}
