package io.github.jaspeterson.pasturepantry.animals;

import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import org.jspecify.annotations.Nullable;

/** What all of our animals share: a pose of their own that they strike now and then, such as a duck's dabble. */
public abstract class PastureAnimal extends Animal {
	private static final EntityDataAccessor<Boolean> POSING = SynchedEntityData.defineId(PastureAnimal.class, EntityDataSerializers.BOOLEAN);

	/** Only used to draw the animal. */
	public final AnimationState pose = new AnimationState();

	protected PastureAnimal(EntityType<? extends PastureAnimal> type, Level level) {
		super(type, level);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder data) {
		super.defineSynchedData(data);
		data.define(POSING, false);
	}

	@Override
	public void tick() {
		super.tick();
		if (level().isClientSide()) {
			pose.animateWhen(isPosing(), tickCount);
		}
	}

	public boolean isPosing() {
		return entityData.get(POSING);
	}

	public void setPosing(boolean posing) {
		entityData.set(POSING, posing);
	}

	/** Shy animals only let people come close who sneak up on them or bring food. */
	public boolean isScaredOf(Player player) {
		return !player.isCreative() && !player.isSpectator() && !player.isDiscrete() && !player.isHolding(this::isFood);
	}

	/** The nearest player that it is scared of. */
	@Nullable Player findScaryPlayer(double distance) {
		return level().getNearestPlayer(getX(), getY(), getZ(), distance, entity -> entity instanceof Player player && isScaredOf(player));
	}

	/** Young animals have sounds of their own, so they don't need a raised pitch. */
	@Override
	public float getVoicePitch() {
		return ModSounds.pitch(random);
	}
}
