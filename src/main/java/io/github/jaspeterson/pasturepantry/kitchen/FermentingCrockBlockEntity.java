package io.github.jaspeterson.pasturepantry.kitchen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModRecipes;
import io.github.jaspeterson.pasturepantry.ModSounds;

/** A crock of food that ferments. It remembers when it was filled, so it goes on even while nobody is near or everybody sleeps. */
public class FermentingCrockBlockEntity extends CookwareBlockEntity<CrockRecipe> {
	private static final int CHECK_INTERVAL = 20;

	/** When the last ingredient went in. */
	private long since;
	private ItemStack container = ItemStack.EMPTY;

	public FermentingCrockBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.FERMENTING_CROCK_ENTITY, pos, state, ModRecipes.FERMENTING, CrockRecipe.MAX_INGREDIENTS);
	}

	/** What a serving is taken with, or empty for hands. */
	public ItemStack container() {
		return this.container;
	}

	public boolean isFermenting() {
		return this.meal.isEmpty() && this.recipe().isPresent();
	}

	/** Ticks until it is ready. */
	public long timeLeft() {
		return this.recipe().map(recipe -> this.since + recipe.time() - FoodClock.now(this.level)).orElse(0L);
	}

	/** Food can always be taken back until it is ready. */
	@Override
	protected boolean isCommitted() {
		return false;
	}

	@Override
	public void add(ItemStack stack) {
		this.since = FoodClock.now(this.level);
		super.add(stack);
	}

	@Override
	public ItemStack takeBack() {
		this.since = FoodClock.now(this.level);
		return super.takeBack();
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, FermentingCrockBlockEntity crock) {
		if ((level.getGameTime() + pos.asLong()) % CHECK_INTERVAL == 0) {
			crock.ferment((ServerLevel) level, FoodClock.now(level));
		}
	}

	/** Finishes the food if it is old enough by this time. */
	public void ferment(ServerLevel level, long now) {
		if (!this.isFermenting() || now - this.since < this.recipe().get().time()) {
			return;
		}
		CrockRecipe finished = this.recipe().get();
		this.meal = finished.assemble(new CookwareRecipe.Input(this.ingredients()));
		this.container = finished.container().map(ItemStackTemplate::create).orElse(ItemStack.EMPTY);
		this.returnRemainders();
		this.particles(level, ParticleTypes.HAPPY_VILLAGER, 6, 0.9);
		this.playSound(ModSounds.CROCK_DONE);
		this.sync();
	}

	@Override
	protected void emptied() {
		this.container = ItemStack.EMPTY;
	}

	@Override
	protected BlockState updatedState(BlockState state) {
		return state.setValue(FermentingCrockBlock.STAGE, !this.meal.isEmpty() ? FermentingCrockBlock.Stage.READY
				: this.isFermenting() ? FermentingCrockBlock.Stage.CLOSED : FermentingCrockBlock.Stage.OPEN);
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		this.since = input.getLongOr("since", 0);
		this.container = input.read("container", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.putLong("since", this.since);
		output.store("container", ItemStack.OPTIONAL_CODEC, this.container);
	}
}
