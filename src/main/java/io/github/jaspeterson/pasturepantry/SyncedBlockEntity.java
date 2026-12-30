package io.github.jaspeterson.pasturepantry;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/** A block entity whose contents everyone nearby can see. */
public abstract class SyncedBlockEntity extends BlockEntity {
	protected SyncedBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	/** The block state that shows what is in it now. */
	protected BlockState updatedState(BlockState state) {
		return state;
	}

	/** Saves it and shows the change to everyone nearby. */
	protected void sync() {
		if (this.level == null) {
			return;
		}
		BlockState state = this.getBlockState();
		BlockState updated = this.updatedState(state);
		if (updated != state) {
			this.level.setBlockAndUpdate(this.worldPosition, updated);
		}
		// Also updates comparators.
		this.setChanged();
		this.level.sendBlockUpdated(this.worldPosition, updated, updated, Block.UPDATE_ALL);
	}

	@Override
	public Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}

	@Override
	public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
		return this.saveCustomOnly(registries);
	}
}
