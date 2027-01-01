package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * A millstone, and the animal that turns it. The animal's lead remembers where it is tied, so nothing about it is saved
 * here. While there is something to grind, the animal is led around in a circle, and the stone turns only as far as
 * the animal really walks.
 */
public class MillstoneBlockEntity extends MachineBlockEntity {
	private static final int SEARCH_INTERVAL = 20;
	/** How far ahead on the circle the animal is led, in radians. */
	private static final float LEAD_ANGLE = 0.6F;
	private static final float QUARTER_TURN = Mth.HALF_PI;

	/** How far the arm sticks out from the middle, and how high it is, in blocks. */
	private static final float ARM_LENGTH = 17 / 16F;
	private static final float ARM_HEIGHT = 13 / 16F;
	/** How quickly an animal drags the arm along at most, in quarter turns for each tick. */
	private static final float DRAG_SPEED = 0.1F;

	private Animal animal;
	private float lastAngle;
	/** How far the animal has walked since the stone last moved, in radians. */
	private float walked;

	/** How far the animal has dragged the stone beyond its strokes, in quarter turns. For the client. */
	private float dragged;
	private float draggedBefore;

	public MillstoneBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.MILLSTONE_ENTITY, pos, state);
	}

	private List<Animal> tiedAnimals() {
		return LeashFenceKnotEntity.getKnot(this.level, this.worldPosition).map(knot -> Leashable.leashableLeashedTo(knot).stream()
				.filter(Animal.class::isInstance).map(Animal.class::cast).filter(animal -> !animal.isBaby())
				.sorted(Comparator.comparingInt(Animal::getId)).toList()).orElse(List.of());
	}

	/** Gives the player back the leads of everything tied to it, or returns false if nothing is. */
	public boolean untie(Player player) {
		Optional<LeashFenceKnotEntity> knot = LeashFenceKnotEntity.getKnot(this.level, this.worldPosition);
		List<Leashable> tied = knot.map(Leashable::leashableLeashedTo).orElse(List.of());
		tied.forEach(leashed -> leashed.setLeashedTo(player, true));
		this.animal = null;
		return !tied.isEmpty();
	}

	private boolean isStillTied(Animal animal) {
		return animal.isAlive() && animal.getLeashHolder() instanceof LeashFenceKnotEntity knot && knot.getPos().equals(this.worldPosition);
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, MillstoneBlockEntity millstone) {
		if (level.getGameTime() % SEARCH_INTERVAL == 0) {
			// Leads come back on a plain knot when the game loads them.
			LeashFenceKnotEntity.getKnot(level, pos).filter(knot -> !(knot instanceof MillstoneTether)).ifPresent(MillstoneTether::replace);
		}
		boolean tied = millstone.animal != null && millstone.isStillTied(millstone.animal);
		if (!tied) {
			millstone.animal = null;
			if (level.getGameTime() % SEARCH_INTERVAL != 0) {
				return;
			}
		}
		if (!millstone.canWork()) {
			return;
		}
		if (!tied) {
			millstone.animal = millstone.tiedAnimals().stream().findFirst().orElse(null);
			if (millstone.animal == null) {
				return;
			}
			millstone.lastAngle = millstone.angleOf(millstone.animal);
		}
		millstone.lead((ServerLevel) level);
	}

	/** Makes the stone and its arm follow the animal smoothly, whether or not there is anything to grind. */
	public static void clientTick(Level level, BlockPos pos, BlockState state, MillstoneBlockEntity millstone) {
		if (millstone.animal != null && !millstone.isStillTied(millstone.animal)) {
			millstone.animal = null;
		}
		if (millstone.animal == null && level.getGameTime() % SEARCH_INTERVAL == 0) {
			millstone.animal = millstone.tiedAnimals().stream().findFirst().orElse(null);
		}
		millstone.draggedBefore = millstone.dragged;
		if (millstone.animal != null) {
			float behind = (millstone.angleOf(millstone.animal) * Mth.RAD_TO_DEG + millstone.restingAngle()) / 90
					- millstone.position(1) - millstone.dragged;
			// The short way around.
			behind -= 4 * Math.round(behind / 4);
			millstone.dragged += Math.clamp(behind, -DRAG_SPEED, DRAG_SPEED);
		}
	}

	/** How the block is turned, in degrees. */
	private float restingAngle() {
		return 180 - this.getBlockState().getValue(CookwareBlock.FACING).toYRot();
	}

	/** Whether an animal is tied to it. For the client. */
	public boolean isPulled() {
		return this.animal != null;
	}

	@Override
	public float turned(float partialTick) {
		return super.turned(partialTick) + Mth.lerp(partialTick, this.draggedBefore, this.dragged);
	}

	/** Where the leads are tied. For the client. */
	Vec3 endOfArm(float partialTick) {
		float angle = (90 * this.turned(partialTick) - this.restingAngle()) * Mth.DEG_TO_RAD;
		return Vec3.atBottomCenterOf(this.worldPosition).add(Mth.cos(angle) * ARM_LENGTH, ARM_HEIGHT, Mth.sin(angle) * ARM_LENGTH);
	}

	/** Gives back the leads before the millstone is gone. */
	@Override
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		super.preRemoveSideEffects(pos, state);
		if (this.level != null) {
			LeashFenceKnotEntity.getKnot(this.level, pos).ifPresent(LeashFenceKnotEntity::discard);
		}
	}

	private float angleOf(Animal animal) {
		return (float) Mth.atan2(animal.getZ() - this.worldPosition.getZ() - 0.5, animal.getX() - this.worldPosition.getX() - 0.5);
	}

	private void lead(ServerLevel level) {
		float angle = this.angleOf(this.animal);
		float moved = Mth.wrapDegrees((angle - this.lastAngle) * Mth.RAD_TO_DEG) * Mth.DEG_TO_RAD;
		this.lastAngle = angle;
		this.walked = Math.max(0, this.walked + moved);
		if (this.walked >= QUARTER_TURN) {
			this.walked -= QUARTER_TURN;
			((MillstoneBlock) this.getBlockState().getBlock()).showWork(level, this.worldPosition, this.input());
			this.workHard();
		}

		// Set directly, since leads also steer the animal every tick and would cancel a path.
		float radius = 1.5F + this.animal.getBbWidth() / 2;
		float next = angle + LEAD_ANGLE;
		this.animal.getMoveControl().setWantedPosition(this.worldPosition.getX() + 0.5 + Mth.cos(next) * radius,
				this.animal.getY(), this.worldPosition.getZ() + 0.5 + Mth.sin(next) * radius, 1.0);
	}
}
