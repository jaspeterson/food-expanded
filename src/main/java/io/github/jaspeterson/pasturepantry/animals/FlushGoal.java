package io.github.jaspeterson.pasturepantry.animals;

import java.util.EnumSet;

import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import org.jspecify.annotations.Nullable;

/** Bursts into the air when somebody comes too close, startles the quail around it, and flutters down farther away. */
public class FlushGoal extends Goal {
	private static final double TOO_CLOSE = 4;
	private static final double LEAP_UP = 0.7;
	private static final double LEAP_AWAY = 0.35;
	/** Keeps it going forward against the drag of the air. */
	private static final double GLIDE = 0.025;
	private static final int LONGEST = 80;
	/** Ticks on the ground before it can take off again. */
	private static final int REST = 40;
	private static final double RUN_ON = 5;
	private static final double RUN_SPEED = 1.3;

	private final Quail quail;
	private @Nullable Vec3 danger;
	private Vec3 away = Vec3.ZERO;
	private int ticks;
	private int restUntil;

	public FlushGoal(Quail quail) {
		this.quail = quail;
		setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
	}

	@Override
	public boolean canUse() {
		if (quail.isCalm() || quail.isBaby() || !quail.onGround() || quail.tickCount < restUntil) {
			return false;
		}
		danger = quail.takeAlarm();
		if (danger == null) {
			Player player = quail.level().getNearestPlayer(quail.getX(), quail.getY(), quail.getZ(), TOO_CLOSE,
					entity -> entity instanceof Player someone && quail.isScaredOf(someone));
			danger = player == null ? null : player.position();
		}
		return danger != null;
	}

	@Override
	public boolean canContinueToUse() {
		return ticks < LONGEST && (ticks < 5 || !quail.onGround() && !quail.isInWater());
	}

	@Override
	public boolean requiresUpdateEveryTick() {
		return true;
	}

	@Override
	public void start() {
		ticks = 0;
		Vec3 apart = quail.position().subtract(danger).horizontal();
		// Each one picks its own way, so that they scatter.
		away = (apart.lengthSqr() < 0.01 ? new Vec3(1, 0, 0) : apart.normalize()).yRot((quail.getRandom().nextFloat() - 0.5F) * 1.5F);
		quail.getNavigation().stop();
		quail.setDeltaMovement(away.x * LEAP_AWAY, LEAP_UP, away.z * LEAP_AWAY);
		quail.needsSync = true;
		quail.playSound(ModSounds.QUAIL_FLUSH);
		quail.alarmOthers(danger);
	}

	@Override
	public void tick() {
		ticks++;
		if (!quail.onGround()) {
			quail.setDeltaMovement(quail.getDeltaMovement().add(away.scale(GLIDE)));
		}
		quail.getLookControl().setLookAt(quail.getEyePosition().add(away));
	}

	@Override
	public void stop() {
		restUntil = quail.tickCount + REST;
		Vec3 goal = quail.position().add(away.scale(RUN_ON));
		quail.getNavigation().moveTo(goal.x, goal.y, goal.z, RUN_SPEED);
	}
}
