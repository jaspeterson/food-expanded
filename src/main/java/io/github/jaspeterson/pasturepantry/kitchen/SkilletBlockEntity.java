package io.github.jaspeterson.pasturepantry.kitchen;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModRecipes;
import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** A pan of food. One side cooks, it waits for a flip, and then the other side cooks. */
public class SkilletBlockEntity extends CookwareBlockEntity<SkilletRecipe> {
	/** Flipping this soon after the food asks for it browns it, if the pan is greased. */
	public static final int BONUS_WINDOW = 80;
	private static final double SURFACE = 0.2;

	public enum Stage {
		EMPTY, NEEDS_MORE, NO_HEAT, SIZZLING, NEEDS_FLIP, READY
	}

	private boolean flipped;
	private boolean golden;
	private int greasedRounds;
	/** From the fat that the pan was greased with. */
	private CookingSmoke smoke = CookingSmoke.DRY;
	/** When the flip was seen, on the client only, for the animation. */
	private long flipSeenAt = Long.MIN_VALUE;

	public SkilletBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.SKILLET_ENTITY, pos, state, ModRecipes.SKILLET, SkilletRecipe.MAX_INGREDIENTS);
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
		return !this.flipped && this.progress >= this.recipe().get().time() ? Stage.NEEDS_FLIP : Stage.SIZZLING;
	}

	@Override
	protected boolean isCommitted() {
		return this.flipped;
	}

	/** Greases the pan with this fat for some rounds of food, or returns false if it is already good for as many. */
	public boolean grease(ItemStack fat, int rounds) {
		if (this.greasedRounds >= rounds) {
			return false;
		}
		this.greasedRounds = rounds;
		this.smoke = CookingSmoke.of(fat);
		this.sync();
		return true;
	}

	public boolean isGreased() {
		return this.greasedRounds > 0;
	}

	public CookingSmoke smoke() {
		return this.isGreased() ? this.smoke : CookingSmoke.DRY;
	}

	/** Returns whether it was in time to brown the food. */
	public boolean flip() {
		this.flipped = true;
		this.golden = this.waited <= BONUS_WINDOW && this.isGreased();
		this.sync();
		return this.golden;
	}

	/** What to draw in the pan: the ingredients until the flip shows their cooked side. */
	public ItemStack cookedSide() {
		if (!this.meal.isEmpty() || !this.flipped) {
			return this.meal;
		}
		return this.recipe().map(recipe -> recipe.assemble(new CookwareRecipe.Input(this.ingredients()))).orElse(ItemStack.EMPTY);
	}

	/** Ticks since the flip was seen, or a very large number if it wasn't. For the client. */
	public float ticksSinceFlip(float partialTick) {
		return this.level == null || this.flipSeenAt == Long.MIN_VALUE ? Float.MAX_VALUE
				: this.level.getGameTime() - this.flipSeenAt + partialTick;
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, SkilletBlockEntity pan) {
		ServerLevel server = (ServerLevel) level;
		long time = level.getGameTime();
		switch (pan.stage()) {
			case SIZZLING -> {
				pan.progress++;
				pan.setChanged();
				if (time % 12 == 0) {
					pan.particles(server, pan.smoke().particle(), 1, SURFACE);
				}
				if (time % 30 == 0) {
					pan.playSound(ModSounds.SKILLET_SIZZLE);
				}
				if (pan.progress >= pan.recipe().get().time() * 2) {
					pan.finish();
				} else if (pan.stage() == Stage.NEEDS_FLIP) {
					// The client and comparators need to know.
					pan.sync();
				}
			}
			case NEEDS_FLIP -> {
				// Spitting and smoking, easy to tell from a gentle sizzle.
				if (pan.waited % 10 == 0) {
					pan.playSound(ModSounds.SKILLET_SPIT);
				}
				if (time % 3 == 0) {
					pan.particles(server, pan.smoke().particle(), 3, SURFACE);
				}
				pan.waited++;
				pan.setChanged();
			}
			default -> {
			}
		}
	}

	void celebrate(ServerLevel level) {
		this.playSound(ModSounds.PERFECT);
		this.particles(level, ParticleTypes.HAPPY_VILLAGER, 6, SURFACE + 0.2);
	}

	private void finish() {
		this.meal = this.recipe().get().assemble(new CookwareRecipe.Input(this.ingredients()));
		if (this.golden) {
			CookingBonus.GOLDEN_BROWN.apply(this.meal);
		}
		this.greasedRounds = Math.max(0, this.greasedRounds - 1);
		this.returnRemainders();
		this.playSound(ModSounds.SKILLET_DONE);
		this.sync();
	}

	@Override
	protected void emptied() {
		this.flipped = false;
		this.golden = false;
	}

	@Override
	protected BlockState updatedState(BlockState state) {
		return state.setValue(SkilletBlock.GREASED, this.isGreased());
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		boolean wasFlipped = this.flipped;
		this.flipped = input.getBooleanOr("flipped", false);
		this.golden = input.getBooleanOr("golden", false);
		this.greasedRounds = input.getIntOr("greased_rounds", 0);
		this.smoke = input.read("smoke", CookingSmoke.CODEC).orElse(CookingSmoke.OIL);
		if (this.flipped && !wasFlipped && this.level != null && this.level.isClientSide()) {
			this.flipSeenAt = this.level.getGameTime();
		}
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.putBoolean("flipped", this.flipped);
		output.putBoolean("golden", this.golden);
		output.putInt("greased_rounds", this.greasedRounds);
		output.store("smoke", CookingSmoke.CODEC, this.smoke);
	}
}
