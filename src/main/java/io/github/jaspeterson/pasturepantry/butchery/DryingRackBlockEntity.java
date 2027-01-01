package io.github.jaspeterson.pasturepantry.butchery;

import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.kitchen.FoodClock;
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
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * What hangs on a drying rack. Some things dry anywhere, and others need smoke. It catches up on the time that passed while
 * nobody was near or everybody slept.
 */
public class DryingRackBlockEntity extends SpotCookingBlockEntity {
	/** How far smoke rises from a campfire, through air and other racks. */
	public static final int SMOKE_HEIGHT = 4;
	/** It is slow work, so it only looks once a second. */
	private static final int CHECK_INTERVAL = 20;

	/** The time up to which everything has dried, or 0 if it never looked. */
	private long driedUntil;

	public DryingRackBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.DRYING_RACK_ENTITY, pos, state);
	}

	public static Optional<TimedRecipe> recipe(Level level, ItemStack stack) {
		return TimedRecipe.Kind.DRYING.find(level, stack).or(() -> TimedRecipe.Kind.SMOKING.find(level, stack));
	}

	public void put(int spot, ItemStack stack, TimedRecipe recipe) {
		if (this.level instanceof ServerLevel server) {
			this.catchUp(server);
		}
		this.put(spot, stack, recipe.assemble(new SingleRecipeInput(stack)), recipe.time());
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

	public boolean isWaitingForSmoke(int spot) {
		return !this.hasSmoke() && this.has(spot, this::needsSmoke);
	}

	/** Ticks until the piece in this spot is ready. */
	public int timeLeft(int spot) {
		return this.hasFood(spot) ? this.piece(spot).timeLeft() : 0;
	}

	@Override
	protected boolean looksCooked(Piece piece) {
		return piece.isDone();
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, DryingRackBlockEntity rack) {
		if (level.getGameTime() % CHECK_INTERVAL == 0) {
			rack.catchUp((ServerLevel) level);
		}
	}

	/** Dries everything for as long as it has been since the last time. Whether there is smoke now counts for all of it. */
	public void catchUp(ServerLevel level) {
		long now = FoodClock.now(level);
		long passed = this.driedUntil == 0 ? 0 : now - this.driedUntil;
		this.driedUntil = now;
		if (passed > 0 && !this.isEmpty()) {
			this.dry(level, (int) Math.min(passed, Integer.MAX_VALUE / 2));
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		this.driedUntil = input.getLongOr("dried_until", 0);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.putLong("dried_until", this.driedUntil);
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
