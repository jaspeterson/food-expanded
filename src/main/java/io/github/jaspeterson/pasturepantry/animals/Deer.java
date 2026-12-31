package io.github.jaspeterson.pasturepantry.animals;

import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import org.jspecify.annotations.Nullable;

/** Shy, and always wild: it runs from anyone who isn't sneaking, and nothing makes it stay or breed. */
public class Deer extends PastureAnimal {
	/** As long as the graze animation. */
	public static final int GRAZE = 80;
	private static final int GRAZE_WAIT = 300;
	private static final double SAFE_DISTANCE = 12;
	private static final EntityDimensions FAWN = EntityDimensions.scalable(0.5F, 0.8F).withEyeHeight(0.7F);
	private static final EntityDataAccessor<Boolean> BUCK = SynchedEntityData.defineId(Deer.class, EntityDataSerializers.BOOLEAN);

	public Deer(EntityType<? extends Deer> type, Level level) {
		super(type, level);
		if (!level.isClientSide()) {
			setBuck(random.nextBoolean());
		}
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 10).add(Attributes.MOVEMENT_SPEED, 0.25)
				.add(Attributes.STEP_HEIGHT, 1);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(1, new PanicGoal(this, 1.9));
		goalSelector.addGoal(2, new RunAwayGoal(this, SAFE_DISTANCE, 1.5, 1.9, ModSounds.DEER_ALARM));
		goalSelector.addGoal(3, new FollowParentGoal(this, 1.2));
		goalSelector.addGoal(4, new PoseGoal(this, GRAZE, GRAZE_WAIT, ModSounds.DEER_GRAZE, () -> onGround() && getBlockStateOn().is(BlockTags.ANIMALS_SPAWNABLE_ON)));
		goalSelector.addGoal(5, new StayTogetherGoal(this, 1));
		goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1));
		goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 16));
		goalSelector.addGoal(8, new RandomLookAroundGoal(this));
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder data) {
		super.defineSynchedData(data);
		data.define(BUCK, false);
	}

	/** Whether it is a male, which has antlers once it is grown. */
	public boolean isBuck() {
		return entityData.get(BUCK);
	}

	public void setBuck(boolean buck) {
		entityData.set(BUCK, buck);
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return false;
	}

	@Override
	public @Nullable Deer getBreedOffspring(ServerLevel level, AgeableMob partner) {
		return null;
	}

	@Override
	public EntityDimensions getDefaultDimensions(Pose pose) {
		return isBaby() ? FAWN : super.getDefaultDimensions(pose);
	}

	@Override
	public int getAmbientSoundInterval() {
		return 400;
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return isBaby() ? ModSounds.FAWN_AMBIENT : ModSounds.DEER_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return isBaby() ? ModSounds.FAWN_HURT : ModSounds.DEER_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return isBaby() ? ModSounds.FAWN_DEATH : ModSounds.DEER_DEATH;
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState block) {
		playSound(ModSounds.DEER_STEP);
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
		super.addAdditionalSaveData(output);
		output.putBoolean("Buck", isBuck());
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
		super.readAdditionalSaveData(input);
		setBuck(input.getBooleanOr("Buck", isBuck()));
	}
}
