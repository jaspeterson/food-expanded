package io.github.jaspeterson.pasturepantry.animals;

import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;

import org.jspecify.annotations.Nullable;

/** Scuttles sideways along the beach and the bottom of the sea, and snaps its claws at people who come too close. */
public class Crab extends PastureAnimal {
	/** As long as the snap animation. */
	public static final int SNAP = 40;
	private static final int SNAP_WAIT = 40;
	private static final double WARNING_DISTANCE = 5;
	private static final double SAFE_DISTANCE = 3;

	public Crab(EntityType<? extends Crab> type, Level level) {
		super(type, level);
		setPathfindingMalus(PathType.WATER, 0);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 6).add(Attributes.ARMOR, 4)
				.add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.WATER_MOVEMENT_EFFICIENCY, 1);
	}

	public static boolean canSpawn(EntityType<Crab> type, LevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
		return level.getBlockState(pos.below()).is(BlockTags.SAND)
				&& (EntitySpawnReason.ignoresLightRequirements(reason) || isBrightEnoughToSpawn(level, pos));
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new PanicGoal(this, 1.6));
		goalSelector.addGoal(1, new PoseGoal(this, SNAP, SNAP_WAIT, ModSounds.CRAB_SNAP, this::isBothered));
		goalSelector.addGoal(2, new RunAwayGoal(this, SAFE_DISTANCE, 1.2, 1.4, null));
		goalSelector.addGoal(3, new FollowParentGoal(this, 1.1));
		goalSelector.addGoal(4, new RandomStrollGoal(this, 1, 80));
	}

	private boolean isBothered() {
		return onGround() && findScaryPlayer(WARNING_DISTANCE) != null;
	}

	@Override
	public boolean isPushedByFluid() {
		return false;
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return false;
	}

	@Override
	public @Nullable Crab getBreedOffspring(ServerLevel level, AgeableMob partner) {
		return null;
	}

	@Override
	public int getAmbientSoundInterval() {
		return 240;
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return ModSounds.CRAB_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return ModSounds.CRAB_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.CRAB_DEATH;
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState block) {
		playSound(ModSounds.CRAB_STEP);
	}
}
