package io.github.jaspeterson.pasturepantry.test;

import net.fabricmc.fabric.api.gametest.v1.GameTest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.serving.DiningTableBlock;
import io.github.jaspeterson.pasturepantry.serving.MugBlock;
import io.github.jaspeterson.pasturepantry.serving.Seat;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

/** The dining table, chairs, and the tableware that isn't a plate or platter. */
public class DiningTest {
	private static final BlockPos TABLE = new BlockPos(3, 1, 3);
	private static final BlockPos DISH = TABLE.above();

	@GameTest
	public void tablesConnect(GameTestHelper helper) {
		helper.setBlock(TABLE, ModBlocks.DINING_TABLE);
		helper.setBlock(TABLE.east(), ModBlocks.DINING_TABLE);
		helper.assertBlockProperty(TABLE, DiningTableBlock.CONNECTED.get(Direction.EAST), true);
		helper.assertBlockProperty(TABLE.east(), DiningTableBlock.CONNECTED.get(Direction.WEST), true);
		helper.assertBlockProperty(TABLE, DiningTableBlock.CONNECTED.get(Direction.WEST), false);
		// Two of the four legs are left, one block high each.
		double legs = helper.getBlockState(TABLE).getShape(helper.getLevel(), helper.absolutePos(TABLE)).toAabbs().stream()
				.filter(box -> box.minY == 0).count();
		helper.assertTrue(legs == 2, "A table at the end should have two legs, not " + legs);

		// A plate can stand on it, and stays when the table gets longer.
		helper.setBlock(DISH, ModBlocks.PLATE);
		helper.setBlock(TABLE.west(), ModBlocks.DINING_TABLE);
		helper.assertBlockPresent(ModBlocks.PLATE, DISH);
		helper.setBlock(TABLE.east(), Blocks.AIR);
		helper.assertBlockProperty(TABLE, DiningTableBlock.CONNECTED.get(Direction.EAST), false);
		helper.succeed();
	}

	@GameTest(maxTicks = 60)
	public void chairsAreSatIn(GameTestHelper helper) {
		helper.setBlock(TABLE, ModBlocks.CHAIR);
		Visitor guest = Visitor.arrive(helper, new Vec3(1, 1, 1));
		Visitor other = Visitor.arrive(helper, new Vec3(5, 1, 5));
		Hands.click(helper, guest, TABLE);
		helper.assertTrue(guest.getVehicle() instanceof Seat, "The guest should sit");
		Hands.click(helper, other, TABLE);
		helper.assertTrue(other.getVehicle() == null, "Only one person fits in a chair");
		helper.startSequence().thenIdle(5).thenExecute(() -> {
			helper.assertTrue(guest.isPassenger(), "The guest should stay in the chair");
			guest.stopRiding();
		}).thenIdle(5).thenExecute(() -> {
			assertSeats(helper, 0);
			Hands.click(helper, guest, TABLE);
			helper.setBlock(TABLE, Blocks.AIR);
		}).thenIdle(5).thenExecute(() -> {
			helper.assertTrue(!guest.isPassenger(), "Nobody can sit in a chair that is gone");
			assertSeats(helper, 0);
			guest.leave();
			other.leave();
		}).thenSucceed();
	}

	private static void assertSeats(GameTestHelper helper, int count) {
		int seats = helper.getLevel().getEntitiesOfClass(Seat.class, new net.minecraft.world.phys.AABB(helper.absolutePos(TABLE)).inflate(2)).size();
		helper.assertValueEqual(seats, count, "seats");
	}

	@GameTest
	public void mugsHoldOneDrink(GameTestHelper helper) {
		ServingBlockEntity mug = place(helper, ModBlocks.MUG);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, Items.BREAD, 1);
		Hands.click(helper, player, DISH);
		helper.assertTrue(mug.getPile(0).isEmpty(), "Bread doesn't go in a mug");

		Hands.hold(player, ModItems.PUMPKIN_SPICE_HOT_CHOCOLATE, 1);
		Hands.click(helper, player, DISH);
		helper.assertBlockProperty(DISH, MugBlock.FILLED, true);
		helper.assertTrue(player.getMainHandItem().isEmpty(), "The drink should be poured");

		Hands.click(helper, player, DISH);
		helper.assertTrue(player.hasEffect(MobEffects.HASTE), "Drinking from the mug should work like drinking from the bottle");
		helper.assertBlockProperty(DISH, MugBlock.FILLED, false);
		helper.assertValueEqual(player.getInventory().countItem(Items.GLASS_BOTTLE), 1, "bottles given back");
		helper.succeed();
	}

	@GameTest
	public void bigDishesHoldOnePile(GameTestHelper helper) {
		pile(helper, ModBlocks.SERVING_BOWL, 16);
		pile(helper, ModBlocks.CAKE_STAND, 8);
		pile(helper, ModBlocks.ROASTING_DISH, 16);
		helper.succeed();
	}

	private static void pile(GameTestHelper helper, Block block, int size) {
		ServingBlockEntity dish = place(helper, block);
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		Hands.hold(player, ModItems.ROAST_TURKEY, size + 1);
		Hands.click(helper, player, DISH, size + 1);
		// The last click finds no room, so it takes one back.
		helper.assertValueEqual(dish.getPile(0).getCount(), size - 1, "servings on " + block);
		dish.setPile(0, ItemStack.EMPTY);
	}

	private static ServingBlockEntity place(GameTestHelper helper, Block block) {
		helper.setBlock(TABLE, ModBlocks.DINING_TABLE);
		helper.setBlock(DISH, block);
		return helper.getBlockEntity(DISH, ServingBlockEntity.class);
	}
}
