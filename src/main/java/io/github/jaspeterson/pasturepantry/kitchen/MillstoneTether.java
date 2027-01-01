package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModEntities;

import net.fabricmc.fabric.api.event.player.UseEntityCallback;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.decoration.LeashFenceKnotEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Holds the leads of the animals that turn a millstone, at the end of its arm. It can't be seen or clicked. Being a kind
 * of knot, its leads are saved in the same way as those on a fence, and after loading they come back on a plain knot,
 * which the millstone then replaces with this.
 */
public class MillstoneTether extends LeashFenceKnotEntity {
	public MillstoneTether(EntityType<? extends MillstoneTether> type, Level level) {
		super(type, level);
	}

	/** Clicking an animal that is tied to a millstone with an empty hand gives its lead back. */
	public static void init() {
		UseEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
			if (player.isSpectator() || hand != InteractionHand.MAIN_HAND || !player.getItemInHand(hand).isEmpty()
					|| !(entity instanceof Leashable animal) || !(animal.getLeashHolder() instanceof MillstoneTether)) {
				return InteractionResult.PASS;
			}
			if (!level.isClientSide()) {
				animal.setLeashedTo(player, true);
			}
			return InteractionResult.SUCCESS;
		});
	}

	/** The one at this millstone, which is made if there is none yet. */
	private static MillstoneTether at(Level level, BlockPos millstone) {
		return level.getEntitiesOfClass(MillstoneTether.class, new AABB(millstone).inflate(1), tether -> tether.getPos().equals(millstone))
				.stream().findFirst().orElseGet(() -> {
					MillstoneTether tether = new MillstoneTether(ModEntities.MILLSTONE_TETHER, level);
					tether.setPos(millstone.getX(), millstone.getY(), millstone.getZ());
					level.addFreshEntity(tether);
					return tether;
				});
	}

	/** Ties up every animal the player is leading, or returns false if there is none that can be. */
	static boolean tie(Level level, BlockPos millstone, Player player) {
		List<Leashable> led = Leashable.leashableInArea(level, Vec3.atCenterOf(millstone), animal -> animal.getLeashHolder() == player);
		if (led.isEmpty()) {
			return false;
		}
		MillstoneTether tether = at(level, millstone);
		List<Leashable> able = led.stream().filter(animal -> animal.canHaveALeashAttachedTo(tether)).toList();
		able.forEach(animal -> animal.setLeashedTo(tether, true));
		if (!able.isEmpty()) {
			level.gameEvent(GameEvent.BLOCK_ATTACH, millstone, GameEvent.Context.of(player));
			tether.playPlacementSound();
		} else if (Leashable.leashableLeashedTo(tether).isEmpty()) {
			tether.discard();
		}
		return !able.isEmpty();
	}

	/** Takes over the animals from a plain knot. */
	static void replace(LeashFenceKnotEntity knot) {
		MillstoneTether tether = at(knot.level(), knot.getPos());
		Leashable.leashableLeashedTo(knot).forEach(animal -> animal.setLeashedTo(tether, true));
		knot.discard();
	}

	@Override
	public boolean survives() {
		return this.level().getBlockState(this.getPos()).is(ModBlocks.MILLSTONE);
	}

	/** Clicks go to the millstone instead. */
	@Override
	public boolean isPickable() {
		return false;
	}

	@Override
	public Vec3 getRopeHoldPosition(float partialTick) {
		return this.level().isClientSide() && this.level().getBlockEntity(this.getPos()) instanceof MillstoneBlockEntity millstone
				&& millstone.isPulled() ? millstone.endOfArm(partialTick) : super.getRopeHoldPosition(partialTick);
	}
}
