package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.jaspeterson.pasturepantry.ModTags;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Something that cooks over a fire. Holds the ingredients, how far along they are, and then the finished food.
 *
 * <p>Nothing in it is ever lost: it waits for the player as long as it takes, stops when the fire goes out, and drops
 * what it holds when broken.
 */
public abstract class CookwareBlockEntity<R extends CookwareRecipe> extends BlockEntity {
	/** What went in. Kept until the food is taken, so that it can still be drawn. */
	private final NonNullList<ItemStack> ingredients;
	private final RecipeType<R> recipeType;
	private Optional<R> recipe = Optional.empty();
	private boolean recipeIsCurrent;

	/** Ticks spent cooking. */
	protected int progress;
	/** Ticks since it started asking for the player. */
	protected int waited;
	/** The finished food, one for each serving left. */
	protected ItemStack meal = ItemStack.EMPTY;

	protected CookwareBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, RecipeType<R> recipeType, int size) {
		super(type, pos, state);
		this.recipeType = recipeType;
		this.ingredients = NonNullList.withSize(size, ItemStack.EMPTY);
	}

	public List<ItemStack> ingredients() {
		return this.ingredients.stream().filter(stack -> !stack.isEmpty()).toList();
	}

	public ItemStack meal() {
		return this.meal;
	}

	/** What the current ingredients make. */
	protected Optional<R> recipe() {
		if (!this.recipeIsCurrent && this.level != null) {
			this.recipe = CookwareRecipe.find(this.level, this.recipeType, this.ingredients());
			this.recipeIsCurrent = true;
		}
		return this.recipe;
	}

	protected boolean isHeated() {
		BlockState below = this.level.getBlockState(this.worldPosition.below());
		return below.is(ModTags.HEAT_SOURCES) && below.getValueOrElse(BlockStateProperties.LIT, true);
	}

	/** Whether it is too late to change what is in it. */
	protected abstract boolean isCommitted();

	/** Whether this would lead to a dish along with what is already in it. */
	public boolean accepts(ItemStack stack) {
		List<ItemStack> together = new ArrayList<>(this.ingredients());
		together.add(stack);
		return this.meal.isEmpty() && !this.isCommitted() && together.size() <= this.ingredients.size()
				&& CookwareRecipe.leadsSomewhere(this.level, this.recipeType, together);
	}

	public void add(ItemStack stack) {
		this.ingredients.set(this.ingredients().size(), stack.copyWithCount(1));
		this.contentsChanged();
	}

	/** Takes back the last ingredient, or returns empty once it is too late. */
	public ItemStack takeBack() {
		int last = this.ingredients().size() - 1;
		if (last < 0 || this.isCommitted() || !this.meal.isEmpty()) {
			return ItemStack.EMPTY;
		}
		ItemStack taken = this.ingredients.set(last, ItemStack.EMPTY);
		this.contentsChanged();
		return taken;
	}

	/** Takes up to this many servings of the finished food. */
	public ItemStack serve(int count) {
		ItemStack serving = this.meal.split(count);
		if (this.meal.isEmpty()) {
			this.ingredients.clear();
			this.emptied();
			this.contentsChanged();
		} else {
			this.sync();
		}
		return serving;
	}

	/** Gets it ready for the next dish, after the last serving is taken. */
	protected abstract void emptied();

	private void contentsChanged() {
		this.progress = 0;
		this.waited = 0;
		this.recipeIsCurrent = false;
		this.sync();
	}

	/** Gives back buckets and bottles once their contents are in the food. */
	protected void returnRemainders() {
		for (ItemStack ingredient : this.ingredients()) {
			ItemStackTemplate remainder = ingredient.getItem().getCraftingRemainder();
			if (remainder != null) {
				Block.popResource(this.level, this.worldPosition.above(), remainder.create());
			}
		}
	}

	protected void particles(ServerLevel level, ParticleOptions particle, int count, double height) {
		level.sendParticles(particle, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + height,
				this.worldPosition.getZ() + 0.5, count, 0.18, 0.02, 0.18, 0.01);
	}

	/** The block state that shows what is in it now. */
	protected abstract BlockState updatedState(BlockState state);

	/** Saves it and shows the change to everyone nearby. */
	protected void sync() {
		this.setChanged();
		if (this.level == null) {
			return;
		}
		BlockState state = this.getBlockState();
		BlockState updated = this.updatedState(state);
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
		this.meal = input.read("meal", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
		this.recipeIsCurrent = false;
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		ContainerHelper.saveAllItems(output, this.ingredients);
		output.putInt("progress", this.progress);
		output.putInt("waited", this.waited);
		output.store("meal", ItemStack.OPTIONAL_CODEC, this.meal);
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
