package io.github.jaspeterson.pasturepantry.test;

import java.util.List;
import java.util.stream.Stream;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

import io.github.jaspeterson.pasturepantry.DishItem;
import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEffects;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.feast.Diet;
import io.github.jaspeterson.pasturepantry.feast.SharedTable;
import io.github.jaspeterson.pasturepantry.feast.TastedDishes;
import io.github.jaspeterson.pasturepantry.kitchen.CookingBonus;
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

		// Company makes it better still, and even more at a feast.
		Visitor friend = Visitor.arrive(helper, new Vec3(3, 1, 3));
		assertHearty(helper, guest, plate, Items.APPLE, 10 * MINUTE, 2);
		dish.setPile(0, ItemStack.EMPTY);
		assertHearty(helper, guest, plate, Items.APPLE, 7 * MINUTE, 0);
		friend.leave();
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
	public void aVariedDietMakesYouWholesome(GameTestHelper helper) {
		Visitor guest = Visitor.arrive(helper, new Vec3(1, 1, 1));
		float before = guest.getMaxHealth();
		eat(helper, guest, new ItemStack(ModItems.FRIED_EGG));
		eat(helper, guest, new ItemStack(ModItems.JERKY));
		// Again, which makes no difference.
		eat(helper, guest, new ItemStack(ModItems.JERKY));
		assertWholesome(helper, guest, 0, 0);
		eat(helper, guest, new ItemStack(ModItems.ROASTED_CORN));
		assertWholesome(helper, guest, 5 + 4 + 6, 1);
		helper.assertValueEqual(guest.getMaxHealth(), before + 2, "max health with one heart");
		// Cooked just right, it is more filling.
		ItemStack golden = new ItemStack(ModItems.FRIED_EGG);
		CookingBonus.GOLDEN_BROWN.apply(golden);
		eat(helper, guest, golden);
		assertWholesome(helper, guest, 7 + 4 + 6, 1);

		List<Item> dishes = dishes().limit(Diet.REMEMBERED).toList();
		dishes.forEach(dish -> eat(helper, guest, new ItemStack(dish)));
		// Whatever was better on the way there would stay, so look at the last one alone.
		guest.removeEffect(ModEffects.WHOLESOME);
		eat(helper, guest, new ItemStack(dishes.getFirst()));
		assertWholesome(helper, guest, dishes.stream().mapToInt(dish -> new ItemStack(dish).get(DataComponents.FOOD).nutrition()).sum(), 4);
		guest.leave();
		helper.succeed();
	}

	@GameTest
	public void theSameDishAgainAndAgainIsNoVariedDiet(GameTestHelper helper) {
		Visitor guest = Visitor.arrive(helper, new Vec3(1, 1, 1));
		dishes().limit(6).forEach(dish -> eat(helper, guest, new ItemStack(dish)));
		MobEffectInstance earned = guest.getEffect(ModEffects.WHOLESOME);
		helper.assertValueEqual(earned.getAmplifier(), 1, "extra levels after six dishes");
		for (int i = 0; i < Diet.REMEMBERED; i++) {
			eat(helper, guest, new ItemStack(ModItems.JERKY));
		}
		helper.assertValueEqual(guest.getEffect(ModEffects.WHOLESOME).getAmplifier(), 1, "extra levels, which stay until they run out");
		guest.removeEffect(ModEffects.WHOLESOME);
		eat(helper, guest, new ItemStack(ModItems.JERKY));
		assertWholesome(helper, guest, 0, 0);
		guest.leave();
		helper.succeed();
	}

	@GameTest
	public void dyingStartsTheDietOver(GameTestHelper helper) {
		Visitor guest = Visitor.arrive(helper, new Vec3(1, 1, 1));
		dishes().limit(Diet.REMEMBERED).forEach(dish -> eat(helper, guest, new ItemStack(dish)));
		helper.assertValueEqual(guest.getMaxHealth(), 28F, "max health before death");
		var respawned = helper.getLevel().getServer().getPlayerList().respawn(guest, false,
				net.minecraft.world.entity.Entity.RemovalReason.KILLED);
		assertWholesome(helper, respawned, 0, 0);
		helper.assertValueEqual(respawned.getMaxHealth(), 20F, "max health after death");
		eat(helper, respawned, new ItemStack(ModItems.JERKY));
		assertWholesome(helper, respawned, 0, 0);
		helper.assertTrue(TastedDishes.of(respawned).size() >= Diet.REMEMBERED, "The cookbook should still know what was tasted");
		helper.getLevel().getServer().getPlayerList().remove(respawned);
		helper.succeed();
	}

	@GameTest
	public void heartsFromOlderWorldsGoAway(GameTestHelper helper) {
		Visitor guest = Visitor.arrive(helper, new Vec3(1, 1, 1));
		guest.getAttribute(Attributes.MAX_HEALTH).addPermanentModifier(
				new AttributeModifier(PasturePantry.id("varied_diet"), 8, AttributeModifier.Operation.ADD_VALUE));
		helper.assertValueEqual(guest.getMaxHealth(), 28F, "max health before");
		ServerPlayerEvents.JOIN.invoker().onJoin(guest);
		helper.assertValueEqual(guest.getMaxHealth(), 20F, "max health after joining again");
		guest.leave();
		helper.succeed();
	}

	/** Everything that fills the stomach, so no drinks. */
	private static Stream<Item> dishes() {
		return BuiltInRegistries.ITEM.stream().filter(DishItem.class::isInstance).filter(dish -> new ItemStack(dish).has(DataComponents.FOOD));
	}

	private static void eat(GameTestHelper helper, ServerPlayer guest, ItemStack dish) {
		dish.finishUsingItem(helper.getLevel(), guest);
	}

	private static void assertWholesome(GameTestHelper helper, ServerPlayer guest, int hunger, int hearts) {
		MobEffectInstance wholesome = guest.getEffect(ModEffects.WHOLESOME);
		helper.assertValueEqual(wholesome == null ? 0 : wholesome.getAmplifier() + 1, hearts, "hearts from a varied diet");
		helper.assertValueEqual(wholesome == null ? 0 : wholesome.getDuration(), hunger * Diet.TICKS_PER_HUNGER, "ticks of Wholesome");
	}
}
