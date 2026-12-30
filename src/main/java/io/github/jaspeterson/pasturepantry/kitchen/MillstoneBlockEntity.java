package io.github.jaspeterson.pasturepantry.kitchen;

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

/**
 * A millstone, and the animal that turns it. Tying the animal up is all vanilla's leads, so nothing about it is saved
 * here. While there is something to grind, the animal is led around in a circle, and the stone turns only as far as
 * the animal really walks.
 */
public class MillstoneBlockEntity extends MachineBlockEntity {
	private static final int SEARCH_INTERVAL = 20;
	/** How far ahead on the circle the animal is led, in radians. */
	private static final float LEAD_ANGLE = 0.6F;
	private static final float QUARTER_TURN = Mth.HALF_PI;

	private Animal animal;
	private float lastAngle;
	/** How far the animal has walked since the stone last moved, in radians. */
	private float walked;

	public MillstoneBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.MILLSTONE_ENTITY, pos, state);
	}

	private List<Animal> tiedAnimals() {
		return LeashFenceKnotEntity.getKnot(this.level, this.worldPosition).map(knot -> Leashable.leashableLeashedTo(knot).stream()
				.filter(Animal.class::isInstance).map(Animal.class::cast).filter(animal -> !animal.isBaby()).toList()).orElse(List.of());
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
