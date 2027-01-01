package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.List;
import java.util.stream.IntStream;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** A wood fire with a shelf above it. Food bakes while the fire burns, and is best taken out when it turns golden. */
public class BrickOvenBlockEntity extends SpotCookingBlockEntity {
	/** Food taken out this soon after it is done earns the bonus. */
	public static final int BONUS_WINDOW = 120;
	/** How long each log burns: two minutes, which is enough for six batches. */
	public static final int LOG_TIME = 2400;

	/** Logs that haven't caught fire yet. */
	private final NonNullList<ItemStack> logs = NonNullList.withSize(BrickOvenBlock.MAX_WOOD, ItemStack.EMPTY);
	/** What is left of the burning log, in ticks. */
	private int burning;
	private boolean lit;

	public BrickOvenBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.BRICK_OVEN_ENTITY, pos, state);
	}

	private long spareLogs() {
		return this.logs.stream().filter(log -> !log.isEmpty()).count();
	}

	/** How many logs to show, counting the one on fire. */
	public int wood() {
		return (int) this.spareLogs() + (this.burning > 0 ? 1 : 0);
	}

	public boolean isLit() {
		return this.lit;
	}

	/** Adds one log, or returns false if there is no room. */
	public boolean addWood(ItemStack log) {
		if (this.wood() >= BrickOvenBlock.MAX_WOOD) {
			return false;
		}
		this.logs.set((int) this.spareLogs(), log.copyWithCount(1));
		this.sync();
		return true;
	}

	/** Lights the wood, or returns false if there is none. */
	public boolean light() {
		if (this.wood() == 0) {
			return false;
		}
		this.lit = true;
		this.sync();
		return true;
	}

	public void put(int spot, ItemStack stack, TimedRecipe recipe) {
		this.put(spot, stack, recipe.assemble(new SingleRecipeInput(stack)), recipe.time());
	}

	private static boolean isGolden(Piece piece) {
		return piece.isDone() && piece.waited <= BONUS_WINDOW;
	}

	/** Whether some of the food is at its best right now. */
	public boolean hasGolden() {
		return this.pieces().anyMatch(BrickOvenBlockEntity::isGolden);
	}

	/** Takes back the first piece that isn't done, or returns empty if there is none. */
	public ItemStack takeRaw() {
		return IntStream.range(0, SPOTS).mapToObj(this::takeRaw).filter(taken -> !taken.isEmpty()).findFirst().orElse(ItemStack.EMPTY);
	}

	/** Takes out everything that is done. */
	public List<ItemStack> takeDone() {
		return this.pieces().filter(Piece::isDone).toList().stream().map(piece -> {
			this.remove(piece.spot);
			if (isGolden(piece)) {
				CookingBonus.GOLDEN_BROWN.apply(piece.cooked);
			}
			return piece.cooked;
		}).toList();
	}

	@Override
	protected boolean looksCooked(Piece piece) {
		return piece.isDone();
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, BrickOvenBlockEntity oven) {
		if (!oven.lit) {
			return;
		}
		ServerLevel server = (ServerLevel) level;
		boolean changed = oven.burn();
		for (Piece piece : oven.pieces().toList()) {
			if (piece.isDone()) {
				piece.waited++;
				continue;
			}
			piece.progress++;
			if (piece.isDone()) {
				oven.playSound(ModSounds.OVEN_DONE);
				changed = true;
			}
		}
		if (changed) {
			oven.sync();
		} else {
			oven.setChanged();
		}

		long time = level.getGameTime();
		if (time % 25 == 0) {
			oven.playSound(ModSounds.OVEN_CRACKLE);
			oven.particles(server, ParticleTypes.CAMPFIRE_COSY_SMOKE, 1, 1.05);
		}
		if (time % 4 == 0 && oven.hasGolden()) {
			// Sparkles say to take it out now.
			oven.atOpening(server, ParticleTypes.WAX_ON, 1);
		} else if (time % 10 == 0 && !oven.isEmpty()) {
			oven.atOpening(server, ParticleTypes.WHITE_SMOKE, 1);
		}
	}

	/** Burns the wood for one tick. Returns whether the next log caught or the fire went out. */
	private boolean burn() {
		if (this.burning > 0 && --this.burning > 0) {
			return false;
		}
		int last = (int) this.spareLogs() - 1;
		if (last < 0) {
			this.lit = false;
			this.playSound(ModSounds.OVEN_GO_OUT);
		} else {
			this.logs.set(last, ItemStack.EMPTY);
			this.burning = LOG_TIME;
		}
		return true;
	}

	private void atOpening(ServerLevel level, ParticleOptions particle, int count) {
		Direction front = this.getBlockState().getValue(BrickOvenBlock.FACING);
		level.sendParticles(particle, this.worldPosition.getX() + 0.5 + front.getStepX() * 0.55, this.worldPosition.getY() + 0.65,
				this.worldPosition.getZ() + 0.5 + front.getStepZ() * 0.55, count, 0.15, 0.08, 0.15, 0.01);
	}

	@Override
	protected BlockState updatedState(BlockState state) {
		return state.setValue(BrickOvenBlock.LIT, this.lit).setValue(BrickOvenBlock.WOOD, this.wood());
	}

	@Override
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		super.preRemoveSideEffects(pos, state);
		if (this.level != null) {
			Containers.dropContents(this.level, pos, this.logs);
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		this.logs.clear();
		ContainerHelper.loadAllItems(input, this.logs);
		this.burning = input.getIntOr("burning", 0);
		this.lit = input.getBooleanOr("lit", false);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		ContainerHelper.saveAllItems(output, this.logs);
		output.putInt("burning", this.burning);
		output.putBoolean("lit", this.lit);
	}
}
