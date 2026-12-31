package io.github.jaspeterson.pasturepantry.serving;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import io.github.jaspeterson.pasturepantry.ModEntities;

/** What somebody in a chair really sits on. It can't be seen, and is gone as soon as they get up. */
public class Seat extends Entity {
	private static final double HEIGHT = 9 / 16.0;

	public Seat(EntityType<? extends Seat> type, Level level) {
		super(type, level);
		this.noPhysics = true;
	}

	/** Returns whether the chair was free. */
	static boolean sit(ServerLevel level, BlockPos chair, Direction facing, Player player) {
		if (!level.getEntitiesOfClass(Seat.class, new AABB(chair)).isEmpty()) {
			return false;
		}
		Seat seat = new Seat(ModEntities.SEAT, level);
		seat.snapTo(chair.getX() + 0.5, chair.getY() + HEIGHT, chair.getZ() + 0.5, facing.toYRot(), 0);
		level.addFreshEntity(seat);
		player.setYRot(facing.toYRot());
		return player.startRiding(seat);
	}

	@Override
	public void tick() {
		if (!this.level().isClientSide() && (this.getPassengers().isEmpty()
				|| !(this.level().getBlockState(this.blockPosition()).getBlock() instanceof ChairBlock))) {
			this.ejectPassengers();
			this.discard();
		}
	}

	/** Gets up onto the chair, which is never inside of the table. */
	@Override
	public Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
		return this.position();
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
	}

	@Override
	public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
		return false;
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
	}
}
