package io.github.jaspeterson.pasturepantry.farming;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import io.github.jaspeterson.pasturepantry.ModSounds;

/** A twig from a fruit tree. Grafted onto any sapling, it makes that grow into the same kind of tree. */
public class CuttingItem extends Item {
	private final Block sapling;

	public CuttingItem(Block sapling, Properties properties) {
		super(properties);
		this.sapling = sapling;
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		BlockPos pos = context.getClickedPos();
		BlockState state = level.getBlockState(pos);
		BlockState grafted = this.sapling.defaultBlockState();
		if (!state.is(BlockTags.SAPLINGS) || state.is(this.sapling) || !grafted.canSurvive(level, pos)) {
			return InteractionResult.PASS;
		}
		if (level instanceof ServerLevel server) {
			level.setBlockAndUpdate(pos, grafted);
			context.getItemInHand().consume(1, context.getPlayer());
			server.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 6, 0.3, 0.3, 0.3, 0);
			ModSounds.play(level, pos, ModSounds.TREE_GRAFT);
		}
		return InteractionResult.SUCCESS;
	}
}
