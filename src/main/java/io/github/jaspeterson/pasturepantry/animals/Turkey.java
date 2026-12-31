package io.github.jaspeterson.pasturepantry.animals;

import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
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

import org.jspecify.annotations.Nullable;

/** Roams the forest in small flocks. The toms puff up and fan their tails when somebody is there to see it. */
public class Turkey extends Bird {
	/** As long as the display animation. */
	public static final int DISPLAY = 80;
	private static final int DISPLAY_WAIT = 400;
	private static final double AUDIENCE = 8;
	private static final EntityDimensions POULT = EntityDimensions.scalable(0.4F, 0.5F).withEyeHeight(0.4F);
	private static final EntityDataAccessor<Boolean> TOM = SynchedEntityData.defineId(Turkey.class, EntityDataSerializers.BOOLEAN);

	public Turkey(EntityType<? extends Turkey> type, Level level) {
		super(type, level, null);
		if (!level.isClientSide()) {
			setTom(random.nextBoolean());
		}
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 10).add(Attributes.MOVEMENT_SPEED, 0.25);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(1, new PanicGoal(this, 1.5));
		goalSelector.addGoal(2, new BreedGoal(this, 1));
		goalSelector.addGoal(3, new TemptGoal(this, 1, food -> food.is(ModTags.TURKEY_FOOD), false));
		goalSelector.addGoal(4, new FollowParentGoal(this, 1.1));
		goalSelector.addGoal(5, new PoseGoal(this, DISPLAY, DISPLAY_WAIT, ModSounds.TURKEY_GOBBLE, this::wantsToDisplay));
		goalSelector.addGoal(6, new StayTogetherGoal(this, 1));
		goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1));
		goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 6));
		goalSelector.addGoal(9, new RandomLookAroundGoal(this));
	}

	private boolean wantsToDisplay() {
		return isTom() && !isBaby() && onGround() && !isInWater() && !level().getEntitiesOfClass(LivingEntity.class,
				getBoundingBox().inflate(AUDIENCE), other -> other != this && (other instanceof Turkey || other instanceof Player)).isEmpty();
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder data) {
		super.defineSynchedData(data);
		data.define(TOM, false);
	}

	/** Whether it is a male, which has the colors and the tail to show off. */
	public boolean isTom() {
		return entityData.get(TOM);
	}

	public void setTom(boolean tom) {
		entityData.set(TOM, tom);
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return stack.is(ModTags.TURKEY_FOOD);
	}

	@Override
	public @Nullable Turkey getBreedOffspring(ServerLevel level, AgeableMob partner) {
		return ModEntities.TURKEY.create(level, EntitySpawnReason.BREEDING);
	}

	@Override
	public EntityDimensions getDefaultDimensions(Pose pose) {
		return isBaby() ? POULT : super.getDefaultDimensions(pose);
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return isBaby() ? ModSounds.POULT_AMBIENT : ModSounds.TURKEY_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return isBaby() ? ModSounds.POULT_HURT : ModSounds.TURKEY_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return isBaby() ? ModSounds.POULT_DEATH : ModSounds.TURKEY_DEATH;
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState block) {
		playSound(ModSounds.TURKEY_STEP);
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putBoolean("Tom", isTom());
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
		super.readAdditionalSaveData(input);
		setTom(input.getBooleanOr("Tom", isTom()));
	}
}
