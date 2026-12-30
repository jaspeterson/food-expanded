package io.github.jaspeterson.pasturepantry.test;

import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.serving.ServingBlock;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/** Lays a table in a real client and takes pictures of it, saved in build/run/clientGameTest/screenshots. */
public class TablePhotoTest implements FabricClientGameTest {
	private static final int Y = -60;

	@Override
	public void runTest(ClientGameTestContext context) {
		try (TestSingleplayerContext game = context.worldBuilder().create()) {
			List<Item> dishes = List.of(ModItems.REEF_PAELLA, ModItems.CRIMSON_CURRY, ModItems.CACTUS_BEEF_WRAP,
					Items.CAKE, ModItems.CHORUS_SORBET);
			List<Item> shared = List.of(ModItems.REEF_PAELLA, Items.BREAD, Items.APPLE, Items.COOKIE,
					Items.COOKED_CHICKEN, Items.CARVED_PUMPKIN, Items.SWEET_BERRIES, Items.DIAMOND);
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
			game.getServer().runCommand("gamerule send_command_feedback false");
			game.getServer().runCommand("time set noon");
			game.getServer().runCommand("gamemode spectator @a");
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
	}

	private static ServingBlockEntity put(ServerLevel level, int x, int z, Block block) {
		BlockPos pos = new BlockPos(x, Y + 1, z);
		// Facing the camera, as if the player had placed it.
		level.setBlockAndUpdate(pos, block.defaultBlockState().setValue(ServingBlock.FACING, Direction.SOUTH));
		return (ServingBlockEntity) level.getBlockEntity(pos);
	}
}
