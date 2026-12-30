package io.github.jaspeterson.pasturepantry.kitchen;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModRecipes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** A pot of food. It simmers, waits at the halfway point for a stir, simmers again, and is then served. */
public class StockpotBlockEntity extends CookwareBlockEntity<StockpotRecipe> {
	/** Stirring this soon after the pot asks for it earns the bonus servings. */
	public static final int BONUS_WINDOW = 100;
	private static final double SURFACE = 0.65;

	public enum Stage {
		EMPTY, NEEDS_MORE, NO_HEAT, SIMMERING, NEEDS_STIR, READY
	}

	private boolean stirred;
	private boolean bonus;
	private ItemStack container = ItemStack.EMPTY;

	public StockpotBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.STOCKPOT_ENTITY, pos, state, ModRecipes.STOCKPOT, StockpotRecipe.MAX_INGREDIENTS);
	}

	/** What a serving is taken with, or empty for hands. */
	public ItemStack container() {
		return this.container;
	}

	public Stage stage() {
		if (!this.meal.isEmpty()) {
			return Stage.READY;
		}
		if (this.ingredients().isEmpty()) {
			return Stage.EMPTY;
		}
		if (this.recipe().isEmpty()) {
			return Stage.NEEDS_MORE;
		}
		if (!this.isOverFire()) {
			return Stage.NO_HEAT;
		}
		return !this.stirred && this.progress >= this.recipe().get().time() / 2 ? Stage.NEEDS_STIR : Stage.SIMMERING;
	}

	@Override
	protected boolean isCommitted() {
		return this.stirred;
	}

	/** Returns whether it was in time for the bonus. */
	public boolean stir() {
		this.stirred = true;
		this.bonus = this.waited <= BONUS_WINDOW;
		this.setChanged();
		return this.bonus;
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, StockpotBlockEntity pot) {
		ServerLevel server = (ServerLevel) level;
		long time = level.getGameTime();
		switch (pot.stage()) {
			case SIMMERING -> {
				pot.progress++;
				pot.setChanged();
				if (time % 8 == 0) {
					pot.particles(server, ParticleTypes.BUBBLE_POP, 1, SURFACE);
				}
				if (time % 60 == 0) {
					level.playSound(null, pos, SoundEvents.BUBBLE_COLUMN_UPWARDS_AMBIENT, SoundSource.BLOCKS, 0.4F, 0.8F);
				}
				if (pot.progress >= pot.recipe().get().time()) {
					pot.finish();
				}
			}
			case NEEDS_STIR -> {
				// A rolling boil and steam, easy to tell from a simmer.
				if (pot.waited % 20 == 0) {
					level.playSound(null, pos, SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, SoundSource.BLOCKS, 1.0F, 0.6F);
				}
				if (time % 3 == 0) {
					pot.particles(server, ParticleTypes.BUBBLE_POP, 4, SURFACE);
					pot.particles(server, ParticleTypes.WHITE_SMOKE, 1, SURFACE);
				}
				pot.waited++;
				pot.setChanged();
			}
			case READY -> {
				if (time % 30 == 0 && pot.isOverFire()) {
					pot.particles(server, ParticleTypes.WHITE_SMOKE, 1, SURFACE);
				}
			}
			default -> {
			}
		}
	}

	void celebrate(ServerLevel level) {
		this.particles(level, ParticleTypes.HAPPY_VILLAGER, 6, SURFACE);
	}

	private void finish() {
		StockpotRecipe finished = this.recipe().get();
		this.meal = finished.assemble(new CookwareRecipe.Input(this.ingredients()));
		if (this.bonus) {
			this.meal.grow(finished.bonus());
		}
		this.container = finished.container().map(ItemStackTemplate::create).orElse(ItemStack.EMPTY);
		this.returnRemainders();
		this.level.playSound(null, this.worldPosition, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 1.0F, 1.2F);
		this.sync();
	}

	@Override
	protected void emptied() {
		this.stirred = false;
		this.bonus = false;
		this.container = ItemStack.EMPTY;
	}

	@Override
	protected BlockState updatedState(BlockState state) {
		return state.setValue(StockpotBlock.FILLED, !this.ingredients().isEmpty());
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		this.stirred = input.getBooleanOr("stirred", false);
		this.bonus = input.getBooleanOr("bonus", false);
		this.container = input.read("container", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.putBoolean("stirred", this.stirred);
		output.putBoolean("bonus", this.bonus);
		output.store("container", ItemStack.OPTIONAL_CODEC, this.container);
	}
}
