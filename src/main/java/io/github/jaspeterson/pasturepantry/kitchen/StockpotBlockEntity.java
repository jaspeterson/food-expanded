package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * A pot of food. It simmers, waits at the halfway point for a stir, simmers again, and is then served.
 *
 * <p>Nothing in a pot is ever lost: it waits for a stir as long as it takes, stops when the fire goes out, and
 * drops what it holds when broken.
 */
public class StockpotBlockEntity extends BlockEntity {
	/** Stirring this soon after the pot asks for it earns the bonus servings. */
	public static final int BONUS_WINDOW = 100;

	public enum Stage {
		EMPTY, NEEDS_MORE, NO_HEAT, SIMMERING, NEEDS_STIR, READY
	}

	/** What went in. Kept until the food is served, so that it can be seen in the pot. */
	private final NonNullList<ItemStack> ingredients = NonNullList.withSize(StockpotRecipe.MAX_INGREDIENTS, ItemStack.EMPTY);
	private int progress;
	private int waited;
	private boolean stirred;
	private boolean bonus;
	/** The finished food, one for each serving left. */
	private ItemStack meal = ItemStack.EMPTY;
	private ItemStack container = ItemStack.EMPTY;

	private Optional<StockpotRecipe> recipe = Optional.empty();
	private boolean recipeIsCurrent;

	public StockpotBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.STOCKPOT_ENTITY, pos, state);
	}

	public List<ItemStack> ingredients() {
		return this.ingredients.stream().filter(stack -> !stack.isEmpty()).toList();
	}

	public ItemStack meal() {
		return this.meal;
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
		if (!this.isHeated()) {
			return Stage.NO_HEAT;
		}
		return this.isWaitingForStir() ? Stage.NEEDS_STIR : Stage.SIMMERING;
	}

	private Optional<StockpotRecipe> recipe() {
		if (!this.recipeIsCurrent && this.level != null) {
			this.recipe = StockpotRecipe.find(this.level, this.ingredients());
			this.recipeIsCurrent = true;
		}
		return this.recipe;
	}

	private boolean isWaitingForStir() {
		return !this.stirred && this.recipe().isPresent() && this.progress >= this.recipe().get().time() / 2;
	}

	private boolean isHeated() {
		BlockState below = this.level.getBlockState(this.worldPosition.below());
		return below.is(ModTags.HEAT_SOURCES) && below.getValueOrElse(BlockStateProperties.LIT, true);
	}

	/** Whether this would lead to a dish along with what is already in the pot. */
	public boolean accepts(ItemStack stack) {
		List<ItemStack> together = new ArrayList<>(this.ingredients());
		together.add(stack);
		return this.meal.isEmpty() && !this.stirred && together.size() <= StockpotRecipe.MAX_INGREDIENTS
				&& StockpotRecipe.leadsSomewhere(this.level, together);
	}

	public void add(ItemStack stack) {
		this.ingredients.set(this.ingredients().size(), stack.copyWithCount(1));
		this.contentsChanged();
	}

	/** Takes back the last ingredient, or returns empty once the pot has been stirred. */
	public ItemStack takeBack() {
		int last = this.ingredients().size() - 1;
		if (last < 0 || this.stirred || !this.meal.isEmpty()) {
			return ItemStack.EMPTY;
		}
		ItemStack taken = this.ingredients.set(last, ItemStack.EMPTY);
		this.contentsChanged();
		return taken;
	}

	private void contentsChanged() {
		this.progress = 0;
		this.waited = 0;
		this.recipeIsCurrent = false;
		this.sync();
	}

	/** Returns whether it was in time for the bonus. */
	public boolean stir() {
		this.stirred = true;
		this.bonus = this.waited <= BONUS_WINDOW;
		this.setChanged();
		return this.bonus;
	}

	public ItemStack serve() {
		ItemStack serving = this.meal.split(1);
		if (this.meal.isEmpty()) {
			this.ingredients.clear();
			this.container = ItemStack.EMPTY;
			this.stirred = false;
			this.contentsChanged();
		} else {
			this.sync();
		}
		return serving;
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, StockpotBlockEntity pot) {
		ServerLevel server = (ServerLevel) level;
		long time = level.getGameTime();
		switch (pot.stage()) {
			case SIMMERING -> {
				pot.progress++;
				pot.setChanged();
				if (time % 8 == 0) {
					pot.particles(server, ParticleTypes.BUBBLE_POP, 1);
				}
				if (time % 60 == 0) {
					level.playSound(null, pos, SoundEvents.BUBBLE_COLUMN_UPWARDS_AMBIENT, SoundSource.BLOCKS, 0.4F, 0.8F);
				}
				if (pot.progress >= pot.recipe().get().time()) {
					pot.finish(server);
				}
			}
			case NEEDS_STIR -> {
				// A rolling boil and steam, easy to tell from a simmer.
				if (pot.waited % 20 == 0) {
					level.playSound(null, pos, SoundEvents.BUBBLE_COLUMN_BUBBLE_POP, SoundSource.BLOCKS, 1.0F, 0.6F);
				}
				if (time % 3 == 0) {
					pot.particles(server, ParticleTypes.BUBBLE_POP, 4);
					pot.particles(server, ParticleTypes.WHITE_SMOKE, 1);
				}
				pot.waited++;
				pot.setChanged();
			}
			case READY -> {
				if (time % 30 == 0 && pot.isHeated()) {
					pot.particles(server, ParticleTypes.WHITE_SMOKE, 1);
				}
			}
			default -> {
			}
		}
	}

	private void finish(ServerLevel level) {
		StockpotRecipe finished = this.recipe().get();
		this.meal = finished.assemble(new StockpotRecipe.Input(this.ingredients()));
		if (this.bonus) {
			this.meal.grow(finished.bonus());
		}
		this.container = finished.container().map(ItemStackTemplate::create).orElse(ItemStack.EMPTY);
		// Buckets and bottles come back once their contents are in the food.
		for (ItemStack ingredient : this.ingredients()) {
			ItemStackTemplate remainder = ingredient.getItem().getCraftingRemainder();
			if (remainder != null) {
				Block.popResource(level, this.worldPosition.above(), remainder.create());
			}
		}
		level.playSound(null, this.worldPosition, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 1.0F, 1.2F);
		this.bonus = false;
		this.sync();
	}

	void particles(ServerLevel level, ParticleOptions particle, int count) {
		level.sendParticles(particle, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.65,
				this.worldPosition.getZ() + 0.5, count, 0.18, 0.02, 0.18, 0.01);
	}

	private void sync() {
		this.setChanged();
		if (this.level == null) {
			return;
		}
		BlockState state = this.getBlockState();
		BlockState updated = state.setValue(StockpotBlock.FILLED, !this.ingredients().isEmpty());
		if (updated != state) {
			this.level.setBlockAndUpdate(this.worldPosition, updated);
		}
		this.level.sendBlockUpdated(this.worldPosition, updated, updated, Block.UPDATE_ALL);
		this.level.updateNeighbourForOutputSignal(this.worldPosition, updated.getBlock());
	}

	@Override
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		super.preRemoveSideEffects(pos, state);
		if (this.level != null) {
			Containers.dropContents(this.level, pos, this.meal.isEmpty() ? this.ingredients : NonNullList.of(ItemStack.EMPTY, this.meal));
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		this.ingredients.clear();
		ContainerHelper.loadAllItems(input, this.ingredients);
		this.progress = input.getIntOr("progress", 0);
		this.waited = input.getIntOr("waited", 0);
		this.stirred = input.getBooleanOr("stirred", false);
		this.bonus = input.getBooleanOr("bonus", false);
		this.meal = input.read("meal", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
		this.container = input.read("container", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
		this.recipeIsCurrent = false;
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		ContainerHelper.saveAllItems(output, this.ingredients);
		output.putInt("progress", this.progress);
		output.putInt("waited", this.waited);
		output.putBoolean("stirred", this.stirred);
		output.putBoolean("bonus", this.bonus);
		output.store("meal", ItemStack.OPTIONAL_CODEC, this.meal);
		output.store("container", ItemStack.OPTIONAL_CODEC, this.container);
	}

	@Override
	public Packet<ClientGamePacketListener> getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}

	@Override
	public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
		return this.saveCustomOnly(registries);
	}
}
