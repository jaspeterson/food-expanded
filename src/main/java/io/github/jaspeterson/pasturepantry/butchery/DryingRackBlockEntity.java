package io.github.jaspeterson.pasturepantry.butchery;

import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.kitchen.SpotCookingBlockEntity;
import io.github.jaspeterson.pasturepantry.kitchen.TimedRecipe;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/** What hangs on a drying rack. Some things dry anywhere, and others need smoke. */
public class DryingRackBlockEntity extends SpotCookingBlockEntity {
	/** How far smoke rises from a campfire, through air and other racks. */
	public static final int SMOKE_HEIGHT = 4;
	/** It is slow work, so it only looks once a second. */
	private static final int CHECK_INTERVAL = 20;

	public DryingRackBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.DRYING_RACK_ENTITY, pos, state);
	}

	public static Optional<TimedRecipe> recipe(Level level, ItemStack stack) {
		return TimedRecipe.Kind.DRYING.find(level, stack).or(() -> TimedRecipe.Kind.SMOKING.find(level, stack));
	}

	public void put(int spot, ItemStack stack, TimedRecipe recipe) {
		this.put(spot, stack, recipe.assemble(new SingleRecipeInput(stack)), recipe.time());
	}

	/** A spot where something is ready, or -1. */
	public int findDone(int preferred) {
		return this.find(preferred, Piece::isDone);
	}

	public ItemStack take(int spot) {
		return this.finished(this.remove(spot));
	}

	private boolean needsSmoke(Piece piece) {
		return !piece.isDone() && TimedRecipe.Kind.SMOKING.find(this.level, piece.raw()).isPresent();
	}

	/** Whether there is a campfire close enough below, with nothing solid in the way. */
	public boolean hasSmoke() {
		for (int depth = 1; depth <= SMOKE_HEIGHT; depth++) {
			BlockState below = this.level.getBlockState(this.worldPosition.below(depth));
			if (below.is(BlockTags.CAMPFIRES)) {
				return below.getValue(BlockStateProperties.LIT);
			}
			if (!below.isAir() && !below.is(ModBlocks.DRYING_RACK)) {
				return false;
			}
		}
		return false;
	}

	public boolean isWaitingForSmoke() {
		return !this.hasSmoke() && this.pieces().anyMatch(this::needsSmoke);
	}

	/** Ticks until the next piece is ready. */
	public int timeLeft() {
		return this.pieces().filter(piece -> !piece.isDone()).mapToInt(Piece::timeLeft).min().orElse(0);
	}

	@Override
	protected boolean looksCooked(Piece piece) {
		return piece.isDone();
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, DryingRackBlockEntity rack) {
		if (level.getGameTime() % CHECK_INTERVAL == 0 && !rack.isEmpty()) {
			rack.dry((ServerLevel) level, CHECK_INTERVAL);
		}
	}

	/** Lets this much time pass for everything that can dry right now. */
	public void dry(ServerLevel level, int ticks) {
		boolean smoke = this.hasSmoke();
		boolean worked = false;
		boolean finished = false;
		for (Piece piece : this.pieces().toList()) {
			if (!piece.isDone() && (smoke || !this.needsSmoke(piece))) {
				piece.advance(ticks);
				worked = true;
				finished |= piece.isDone();
			}
		}
		if (finished) {
			this.playSound(ModSounds.DRYING_DONE);
			this.particles(level, ParticleTypes.HAPPY_VILLAGER, 6, 0.5);
			this.sync();
		} else if (worked) {
			this.setChanged();
		}
	}
}
