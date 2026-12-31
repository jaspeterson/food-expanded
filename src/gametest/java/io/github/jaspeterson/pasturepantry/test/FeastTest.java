package io.github.jaspeterson.pasturepantry.test;

import java.util.List;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

import io.github.jaspeterson.pasturepantry.DishItem;
import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEffects;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.feast.SharedTable;
import io.github.jaspeterson.pasturepantry.feast.TastedDishes;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

public class FeastTest {
	private static final int MINUTE = 1200;
	private static final BlockPos PLATE = new BlockPos(1, 2, 1);
	private static final BlockPos PLATTER = new BlockPos(3, 2, 1);
	private static final BlockPos DISH = new BlockPos(5, 2, 1);

	/** The padding keeps the tables of other tests out of reach. */
	@GameTest(padding = 8)
	public void varietyMakesAMealBetter(GameTestHelper helper) {
		Visitor guest = Visitor.arrive(helper, new Vec3(1, 1, 3));
		ServingBlockEntity plate = place(helper, PLATE, ModBlocks.PLATE);
		ServingBlockEntity platter = place(helper, PLATTER, ModBlocks.SERVING_PLATTER);
		ServingBlockEntity dish = place(helper, DISH, ModBlocks.ROASTING_DISH);

		// Two kinds of food are nothing special.
		platter.setPile(0, new ItemStack(Items.BREAD, 4));
		assertHearty(helper, guest, plate, Items.APPLE, 0, 0);
		// The same food twice counts once.
		platter.setPile(1, new ItemStack(Items.BREAD, 2));
		assertHearty(helper, guest, plate, Items.APPLE, 0, 0);
		platter.setPile(1, new ItemStack(Items.COOKIE, 2));
		assertHearty(helper, guest, plate, Items.APPLE, 3 * MINUTE, 0);
		// On top of the five minutes of the meal itself.
		assertHearty(helper, guest, plate, ModItems.REEF_PAELLA, 8 * MINUTE, 0);

		platter.setPile(2, new ItemStack(Items.MELON_SLICE));
		platter.setPile(3, new ItemStack(ModItems.CORN));
		dish.setPile(0, new ItemStack(ModItems.ROAST_TURKEY, 6));
		helper.assertValueEqual(SharedTable.variety(helper.getLevel(), helper.absolutePos(PLATE)), 7, "variety with a turkey");
		assertHearty(helper, guest, plate, Items.APPLE, 8 * MINUTE, 1);
		guest.leave();
		helper.succeed();
	}

	private static void assertHearty(GameTestHelper helper, Visitor guest, ServingBlockEntity plate, Item food, int ticks, int level) {
		guest.removeAllEffects();
		guest.getFoodData().setFoodLevel(4);
		plate.setPile(0, new ItemStack(food));
		Hands.click(helper, guest, PLATE);
		MobEffectInstance hearty = guest.getEffect(ModEffects.HEARTY);
		helper.assertValueEqual(hearty == null ? 0 : hearty.getDuration(), ticks, "ticks of Hearty from " + food);
		helper.assertValueEqual(hearty == null ? 0 : hearty.getAmplifier(), level, "extra levels of Hearty from " + food);
		plate.setPile(0, ItemStack.EMPTY);
	}

	private static ServingBlockEntity place(GameTestHelper helper, BlockPos pos, net.minecraft.world.level.block.Block block) {
		helper.setBlock(pos.below(), ModBlocks.DINING_TABLE);
		helper.setBlock(pos, block);
		return helper.getBlockEntity(pos, ServingBlockEntity.class);
	}

	@GameTest
	public void tenDishesGiveAHeart(GameTestHelper helper) {
		Visitor guest = Visitor.arrive(helper, new Vec3(1, 1, 1));
		float before = guest.getMaxHealth();
		List<Item> dishes = BuiltInRegistries.ITEM.stream().filter(DishItem.class::isInstance).toList();
		int most = TastedDishes.DISHES_FOR_A_HEART * TastedDishes.MOST_HEARTS;
		helper.assertTrue(dishes.size() >= most, "There should be at least " + most + " dishes, not " + dishes.size());

		for (int i = 0; i < 9; i++) {
			taste(helper, guest, dishes.get(i));
			// Again, which makes no difference.
			taste(helper, guest, dishes.get(i));
		}
		helper.assertValueEqual(guest.getMaxHealth(), before, "max health after nine dishes");
		taste(helper, guest, dishes.get(9));
		helper.assertValueEqual(guest.getMaxHealth(), before + 2, "max health after ten dishes");
		dishes.forEach(dish -> taste(helper, guest, dish));
		helper.assertValueEqual(TastedDishes.of(guest).size(), dishes.size(), "dishes tasted");
		helper.assertValueEqual(guest.getMaxHealth(), before + 2 * TastedDishes.MOST_HEARTS, "max health after every dish");
		guest.leave();
		helper.succeed();
	}

	private static void taste(GameTestHelper helper, Visitor guest, Item dish) {
		new ItemStack(dish).finishUsingItem(helper.getLevel(), guest);
		guest.removeAllEffects();
	}

	@GameTest
	public void heartsSurviveDeath(GameTestHelper helper) {
		Visitor guest = Visitor.arrive(helper, new Vec3(1, 1, 1));
		BuiltInRegistries.ITEM.stream().filter(DishItem.class::isInstance).limit(20).forEach(dish -> taste(helper, guest, dish));
		var respawned = helper.getLevel().getServer().getPlayerList().respawn(guest, false,
				net.minecraft.world.entity.Entity.RemovalReason.KILLED);
		helper.assertValueEqual(TastedDishes.of(respawned).size(), 20, "dishes remembered after death");
		helper.assertValueEqual(respawned.getMaxHealth(), 24F, "max health after death");
		helper.assertValueEqual(respawned.getHealth(), 24F, "health after death");
		helper.getLevel().getServer().getPlayerList().remove(respawned);
		helper.succeed();
	}
}
