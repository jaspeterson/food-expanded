package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Food on a grate. Each piece cooks on one side, waits for its own flip, and then cooks on the other. */
public class GrillBlockEntity extends SpotCookingBlockEntity {
	/** Flipping a piece this soon after it asks for it earns the bonus. */
	public static final int BONUS_WINDOW = 80;
	private static final double SURFACE = 0.2;

	public GrillBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.GRILL_ENTITY, pos, state);
	}

	/** Anything that cooks on a campfire can be grilled, whichever mod it is from. */
	public static Optional<CampfireCookingRecipe> recipe(Level level, ItemStack stack) {
		SingleRecipeInput input = new SingleRecipeInput(stack);
		return HandRecipe.all(level, RecipeType.CAMPFIRE_COOKING).filter(recipe -> recipe.matches(input, level)).findFirst();
	}

	/** Puts one of this food down. It takes half as long as on a campfire. */
	public void put(int spot, ItemStack stack, CampfireCookingRecipe recipe) {
		this.put(spot, stack, recipe.assemble(new SingleRecipeInput(stack)), Math.max(2, recipe.cookingTime() / 2));
	}

	private static boolean needsFlip(Piece piece) {
		return !piece.flipped && piece.progress >= piece.time / 2;
	}

	/** Whether the food in this spot is waiting to be flipped. */
	public boolean needsFlip(int spot) {
		return this.isOverFire() && this.has(spot, GrillBlockEntity::needsFlip);
	}

	/** Whether any of the food is waiting to be flipped. */
	public boolean needsFlip() {
		return this.isOverFire() && this.pieces().anyMatch(GrillBlockEntity::needsFlip);
	}

	/** Returns whether it was in time for the bonus. */
	public boolean flip(int spot) {
		Piece piece = this.piece(spot);
		piece.flipped = true;
		piece.bonus = piece.waited <= BONUS_WINDOW;
		if (piece.bonus) {
			CookingBonus.FLAME_GRILLED.apply(piece.cooked);
		}
		this.sync();
		return piece.bonus;
	}

	public ItemStack take(int spot) {
		return this.remove(spot).cooked;
	}

	@Override
	protected boolean looksCooked(Piece piece) {
		return piece.flipped;
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, GrillBlockEntity grill) {
		if (grill.isEmpty() || !grill.isOverFire()) {
			return;
		}
		ServerLevel server = (ServerLevel) level;
		boolean cooking = false;
		boolean waiting = false;
		boolean changed = false;
		for (Piece piece : grill.pieces().toList()) {
			if (needsFlip(piece)) {
				piece.waited++;
				waiting = true;
			} else if (!piece.isDone()) {
				piece.progress++;
				cooking = true;
				changed |= needsFlip(piece) || piece.isDone();
			}
		}
		if (changed) {
			grill.sync();
		} else if (cooking || waiting) {
			grill.setChanged();
		}

		long time = level.getGameTime();
		if (waiting) {
			if (time % 10 == 0) {
				grill.playSound(ModSounds.GRILL_FLARE);
			}
			if (time % 3 == 0) {
				grill.particles(server, CookingSmoke.GRILL.particle(), 3, SURFACE);
			}
		} else if (cooking) {
			if (time % 30 == 0) {
				grill.playSound(ModSounds.GRILL_SIZZLE);
			}
			if (time % 12 == 0) {
				grill.particles(server, ParticleTypes.SMALL_FLAME, 1, 0.05);
				grill.particles(server, CookingSmoke.GRILL.particle(), 1, SURFACE);
			}
		}
	}

	void celebrate(ServerLevel level) {
		this.playSound(ModSounds.PERFECT);
		this.particles(level, ParticleTypes.HAPPY_VILLAGER, 6, SURFACE + 0.2);
	}
}
