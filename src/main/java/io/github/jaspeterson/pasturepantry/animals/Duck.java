package io.github.jaspeterson.pasturepantry.animals;

import io.github.jaspeterson.pasturepantry.ModEntities;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;

import org.jspecify.annotations.Nullable;

/** At home on land and on water. Floats high instead of bobbing like other animals, and lays eggs. */
public class Duck extends Bird {
	/** As long as the dabble animation. */
	public static final int DABBLE = 60;
	private static final int DABBLE_WAIT = 300;
	private static final EntityDimensions DUCKLING = EntityDimensions.scalable(0.3F, 0.4F).withEyeHeight(0.3F);
	/** How much of the body is under water while floating. */
	private static final double DRAFT = 0.25;
	private static final double DUCKLING_DRAFT = 0.125;
	private float swim;
	private float oldSwim;

	public Duck(EntityType<? extends Duck> type, Level level) {
		super(type, level, Eggs.of("duck_lay", ModSounds.DUCK_LAY_EGG));
		setPathfindingMalus(PathType.WATER, 0);
		getNavigation().setCanFloat(true);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 6).add(Attributes.MOVEMENT_SPEED, 0.25)
				.add(Attributes.WATER_MOVEMENT_EFFICIENCY, 0.6);
	}

	/** Ducks appear on the water itself as well as on its banks. */
	public static boolean canSpawn(EntityType<Duck> type, LevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
		BlockState below = level.getBlockState(pos.below());
		return (below.is(BlockTags.ANIMALS_SPAWNABLE_ON) || below.getFluidState().is(FluidTags.WATER))
				&& level.getBlockState(pos).isAir()
				&& (EntitySpawnReason.ignoresLightRequirements(reason) || isBrightEnoughToSpawn(level, pos));
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new PanicGoal(this, 1.5));
		goalSelector.addGoal(1, new BreedGoal(this, 1));
		goalSelector.addGoal(2, new TemptGoal(this, 1, food -> food.is(ModTags.DUCK_FOOD), false));
		goalSelector.addGoal(3, new FollowParentGoal(this, 1.2));
		goalSelector.addGoal(4, new PoseGoal(this, DABBLE, DABBLE_WAIT, ModSounds.DUCK_DABBLE, () -> isInWater() && !onGround()));
		goalSelector.addGoal(5, new DuckStrollGoal(this, 1));
		goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6));
		goalSelector.addGoal(7, new RandomLookAroundGoal(this));
	}

	@Override
	public void aiStep() {
		if (isEffectiveAi() && isInWater()) {
			floatUp();
		}
		super.aiStep();
	}

	/** Rises to the surface and settles there, and climbs out when it swims against the shore. */
	private void floatUp() {
		Vec3 movement = getDeltaMovement();
		if (horizontalCollision && getNavigation().isInProgress()) {
			setDeltaMovement(movement.x, 0.3, movement.z);
			return;
		}
		double tooDeep = getFluidHeight(FluidTags.WATER) - (isBaby() ? DUCKLING_DRAFT : DRAFT);
		setDeltaMovement(movement.x, movement.y * 0.5 + Math.clamp(tooDeep * 0.2, -0.04, 0.12), movement.z);
	}

	@Override
	public void tick() {
		super.tick();
		if (level().isClientSide()) {
			oldSwim = swim;
			swim = Mth.approach(swim, isInWater() ? 1 : 0, BLEND);
		}
	}

	/** From 0 on land to 1 on water. */
	public float swim(float partialTick) {
		return Mth.lerp(partialTick, oldSwim, swim);
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return stack.is(ModTags.DUCK_FOOD);
	}

	@Override
	public @Nullable Duck getBreedOffspring(ServerLevel level, AgeableMob partner) {
		return ModEntities.DUCK.create(level, EntitySpawnReason.BREEDING);
	}

	@Override
	public EntityDimensions getDefaultDimensions(Pose pose) {
		return isBaby() ? DUCKLING : super.getDefaultDimensions(pose);
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return isBaby() ? ModSounds.DUCKLING_AMBIENT : ModSounds.DUCK_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return isBaby() ? ModSounds.DUCKLING_HURT : ModSounds.DUCK_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return isBaby() ? ModSounds.DUCKLING_DEATH : ModSounds.DUCK_DEATH;
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState block) {
		playSound(ModSounds.DUCK_STEP);
	}
}
