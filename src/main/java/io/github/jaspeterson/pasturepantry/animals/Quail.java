package io.github.jaspeterson.pasturepantry.animals;

import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

import org.jspecify.annotations.Nullable;

/** Tiny and quick. Wild ones burst into the air when startled, but once one has been fed, it stays calm for good. */
public class Quail extends Bird {
	private static final EntityDimensions CHICK = EntityDimensions.scalable(0.2F, 0.25F).withEyeHeight(0.2F);
	private static final double COVEY = 6;
	/** How long others take to react, at most. */
	private static final int REACTION = 10;

	private boolean calm;
	private @Nullable Vec3 alarm;
	private int alarmTick;

	public Quail(EntityType<? extends Quail> type, Level level) {
		super(type, level, Eggs.of("quail_lay", ModSounds.QUAIL_LAY_EGG));
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 4).add(Attributes.MOVEMENT_SPEED, 0.28);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(1, new FlushGoal(this));
		goalSelector.addGoal(2, new PanicGoal(this, 1.5));
		goalSelector.addGoal(3, new BreedGoal(this, 1));
		goalSelector.addGoal(4, new TemptGoal(this, 1, food -> food.is(ModTags.QUAIL_FOOD), false));
		goalSelector.addGoal(5, new FollowParentGoal(this, 1.1));
		goalSelector.addGoal(6, new StayTogetherGoal(this, 1.2));
		goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1));
		goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 6));
		goalSelector.addGoal(9, new RandomLookAroundGoal(this));
	}

	/** Whether it trusts people, because it was fed or hatched on a farm. */
	public boolean isCalm() {
		return calm;
	}

	public void setCalm(boolean calm) {
		this.calm = calm;
	}

	/** Startles the quail nearby, which take off a moment later. */
	void alarmOthers(Vec3 danger) {
		for (Quail other : level().getEntitiesOfClass(Quail.class, getBoundingBox().inflate(COVEY), other -> other != this && other.alarm == null)) {
			other.alarm = danger;
			other.alarmTick = other.tickCount + 1 + random.nextInt(REACTION);
		}
	}

	/** Where the danger is that another quail warned it of, once it has had time to react. */
	@Nullable Vec3 takeAlarm() {
		if (alarm == null || tickCount < alarmTick) {
			return null;
		}
		Vec3 danger = tickCount > alarmTick + REACTION ? null : alarm;
		alarm = null;
		return danger;
	}

	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		boolean food = isFood(player.getItemInHand(hand));
		InteractionResult result = super.mobInteract(player, hand);
		if (food && result.consumesAction()) {
			calm = true;
		}
		return result;
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return stack.is(ModTags.QUAIL_FOOD);
	}

	@Override
	public @Nullable Quail getBreedOffspring(ServerLevel level, AgeableMob partner) {
		Quail chick = ModEntities.QUAIL.create(level, EntitySpawnReason.BREEDING);
		if (chick != null) {
			chick.calm = true;
		}
		return chick;
	}

	@Override
	public EntityDimensions getDefaultDimensions(Pose pose) {
		return isBaby() ? CHICK : super.getDefaultDimensions(pose);
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return isBaby() ? ModSounds.QUAIL_CHICK_AMBIENT : ModSounds.QUAIL_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return isBaby() ? ModSounds.QUAIL_CHICK_HURT : ModSounds.QUAIL_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return isBaby() ? ModSounds.QUAIL_CHICK_DEATH : ModSounds.QUAIL_DEATH;
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState block) {
		playSound(ModSounds.QUAIL_STEP);
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putBoolean("Calm", calm);
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
		super.readAdditionalSaveData(input);
		calm = input.getBooleanOr("Calm", false);
	}
}
