package io.github.jaspeterson.pasturepantry.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.farming.SprinklerBlock;

/** While the player holds a sprinkler, shows what it would water where they are looking. */
final class SprinklerPreview {
	private static final int INTERVAL = 6;

	private SprinklerPreview() {
	}

	static void init() {
		ClientTickEvents.END_CLIENT_TICK.register(SprinklerPreview::tick);
	}

	private static void tick(Minecraft game) {
		if (game.level == null || game.player == null || game.isPaused() || game.level.getGameTime() % INTERVAL != 0
				|| !game.player.isHolding(ModBlocks.SPRINKLER.asItem())
				|| !(game.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) {
			return;
		}
		BlockPos pos = hit.getBlockPos();
		boolean shown = game.level.getBlockState(pos).is(ModBlocks.SPRINKLER) || game.level.getBlockState(pos).canBeReplaced();
		SprinklerBlock.markEdge(game.level, shown ? pos : pos.relative(hit.getDirection()));
	}
}
