package io.github.jaspeterson.pasturepantry.kitchen;

import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.SyncedBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/** What everything that prepares food has in common. */
public abstract class KitchenBlockEntity extends SyncedBlockEntity {
	protected KitchenBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	/** Whether there is a fire right below. */
	protected boolean isOverFire() {
		BlockState below = this.level.getBlockState(this.worldPosition.below());
		return below.is(ModTags.HEAT_SOURCES) && below.getValueOrElse(BlockStateProperties.LIT, true);
	}

	protected void particles(ServerLevel level, ParticleOptions particle, int count, double height) {
		level.sendParticles(particle, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + height,
				this.worldPosition.getZ() + 0.5, count, 0.18, 0.02, 0.18, 0.01);
	}

	protected void playSound(SoundEvent sound, float volume, float pitch) {
		this.level.playSound(null, this.worldPosition, sound, SoundSource.BLOCKS, volume, pitch);
	}

	/** Gives back the bucket or bottle that an ingredient came in. */
	protected void returnRemainder(ItemStack ingredient) {
		ItemStackTemplate remainder = ingredient.getItem().getCraftingRemainder();
		if (remainder != null) {
			Block.popResource(this.level, this.worldPosition.above(), remainder.create());
		}
	}
}
