package io.github.jaspeterson.pasturepantry.animals;

import io.github.jaspeterson.pasturepantry.PasturePantry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootTable;

import org.jspecify.annotations.Nullable;

/** Flutters down from heights, and may lay eggs. Birds also belong in the {@code fall_damage_immune} tag. */
public abstract class Bird extends PastureAnimal {
	private static final int LAY_TIME = 6000;
	/** How fast the client blends into and out of a movement, each tick. */
	protected static final float BLEND = 0.2F;

	private final @Nullable Eggs eggs;
	private int eggTime;
	private float flap;
	private float oldFlap;

	/** What a bird lays, and the sound it makes. */
	protected record Eggs(ResourceKey<LootTable> loot, SoundEvent sound) {
		static Eggs of(String loot, SoundEvent sound) {
			return new Eggs(ResourceKey.create(Registries.LOOT_TABLE, PasturePantry.id("gameplay/" + loot)), sound);
		}
	}

	protected Bird(EntityType<? extends Bird> type, Level level, @Nullable Eggs eggs) {
		super(type, level);
		this.eggs = eggs;
		eggTime = nextEggTime();
	}

	@Override
	public void aiStep() {
		super.aiStep();
		if (isInAir() && getDeltaMovement().y < 0) {
			setDeltaMovement(getDeltaMovement().multiply(1, 0.6, 1));
		}
		if (eggs != null && level() instanceof ServerLevel level && isAlive() && !isBaby() && --eggTime <= 0) {
			lay(level, eggs);
		}
	}

	private void lay(ServerLevel level, Eggs eggs) {
		if (dropFromGiftLootTable(level, eggs.loot, this::spawnAtLocation)) {
			playSound(eggs.sound);
			gameEvent(GameEvent.ENTITY_PLACE);
		}
		eggTime = nextEggTime();
	}

	private int nextEggTime() {
		return LAY_TIME + random.nextInt(LAY_TIME);
	}

	public boolean laysEggs() {
		return eggs != null;
	}

	/** Ticks until the next egg. */
	public int eggTime() {
		return eggTime;
	}

	public void setEggTime(int ticks) {
		eggTime = ticks;
	}

	/** Only for birds that lay eggs. */
	public ResourceKey<LootTable> eggLoot() {
		return eggs.loot;
	}

	private boolean isInAir() {
		return !onGround() && !isInWater();
	}

	@Override
	public void tick() {
		super.tick();
		if (level().isClientSide()) {
			oldFlap = flap;
			flap = Mth.approach(flap, isInAir() ? 1 : 0, BLEND);
		}
	}

	/** From 0 when supported to 1 in the air. */
	public float flap(float partialTick) {
		return Mth.lerp(partialTick, oldFlap, flap);
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
		super.addAdditionalSaveData(output);
		if (eggs != null) {
			output.putInt("EggLayTime", eggTime);
		}
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
		super.readAdditionalSaveData(input);
		eggTime = input.getIntOr("EggLayTime", eggTime);
	}
}
