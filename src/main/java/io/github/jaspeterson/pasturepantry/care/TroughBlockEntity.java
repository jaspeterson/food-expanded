package io.github.jaspeterson.pasturepantry.care;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.SyncedBlockEntity;
import io.github.jaspeterson.pasturepantry.animals.Quail;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.ticks.ContainerSingleItem;

/**
 * Calls the animals nearby when they need something. Hurt ones eat to heal, and grown ones eat to have young, two of a
 * kind at a time, until there are enough of them. Hoppers can fill it, but not empty it.
 */
public class TroughBlockEntity extends SyncedBlockEntity implements WorldlyContainer, ContainerSingleItem {
	/** How much feed fits. */
	public static final int SIZE = 64;
	/** With this many of a kind around it, they stop having young. */
	public static final int HERD = 10;
	private static final double RANGE = 8;
	private static final double REACH = 1.8;
	private static final double WALK = 1.1;
	private static final int CHECK_INTERVAL = 20;
	private static final float HEALING = 4;

	private static final int[] SLOTS = {0};

	private ItemStack feed = ItemStack.EMPTY;

	public TroughBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.TROUGH_ENTITY, pos, state);
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, TroughBlockEntity trough) {
		if ((level.getGameTime() + pos.asLong()) % CHECK_INTERVAL == 0 && !trough.feed.isEmpty()) {
			trough.callAnimals((ServerLevel) level);
		}
	}

	private void callAnimals(ServerLevel level) {
		Vec3 middle = Vec3.atBottomCenterOf(worldPosition);
		Map<EntityType<?>, List<Animal>> herds = level.getEntitiesOfClass(Animal.class, new AABB(worldPosition).inflate(RANGE), animal -> animal.isAlive() && animal.isFood(feed))
				.stream().sorted(Comparator.comparingDouble(animal -> animal.distanceToSqr(middle))).collect(Collectors.groupingBy(Animal::getType));
		for (List<Animal> herd : herds.values()) {
			herd.stream().filter(animal -> animal.getHealth() < animal.getMaxHealth()).forEach(animal -> callOrFeed(level, animal, middle));
			long inLove = herd.stream().filter(Animal::isInLove).count();
			List<Animal> ready = herd.stream().filter(animal -> animal.getAge() == 0 && animal.canFallInLove() && !animal.isInLove()).toList();
			if (herd.size() < HERD && inLove + ready.size() >= 2) {
				ready.stream().limit(Math.max(0, 2 - inLove)).forEach(animal -> callOrFeed(level, animal, middle));
			}
		}
	}

	private void callOrFeed(ServerLevel level, Animal animal, Vec3 middle) {
		if (feed.isEmpty()) {
			return;
		}
		double reach = REACH + animal.getBbWidth() / 2;
		if (animal.distanceToSqr(middle) > reach * reach) {
			animal.getNavigation().moveTo(middle.x, middle.y, middle.z, WALK);
			return;
		}
		animal.getLookControl().setLookAt(middle);
		if (animal.getHealth() < animal.getMaxHealth()) {
			animal.heal(HEALING);
		} else {
			animal.setInLove(null);
		}
		if (animal instanceof Quail quail) {
			quail.setCalm(true);
		}
		feed.shrink(1);
		ModSounds.play(level, worldPosition, ModSounds.TROUGH_EAT);
		sync();
	}

	public ItemStack feed() {
		return feed;
	}

	/** How much of this stack would fit. Different feed doesn't mix. */
	public int roomFor(ItemStack stack) {
		return feed.isEmpty() || ItemStack.isSameItemSameComponents(feed, stack) ? Math.min(stack.getCount(), SIZE - feed.getCount()) : 0;
	}

	public void add(ItemStack stack, int count) {
		feed = stack.copyWithCount(feed.getCount() + count);
		sync();
	}

	public ItemStack takeAll() {
		ItemStack taken = feed;
		feed = ItemStack.EMPTY;
		sync();
		return taken;
	}

	@Override
	protected BlockState updatedState(BlockState state) {
		return state.setValue(TroughBlock.FILL, feed.isEmpty() ? 0 : 1 + Math.min(2, feed.getCount() * 3 / SIZE));
	}

	// For hoppers

	/** Hoppers add to what is there and then call this, so it has to show how full it is. */
	@Override
	public void setChanged() {
		super.setChanged();
		if (level != null && updatedState(getBlockState()) != getBlockState()) {
			level.setBlockAndUpdate(worldPosition, updatedState(getBlockState()));
		}
	}

	@Override
	public ItemStack getTheItem() {
		return feed;
	}

	@Override
	public void setTheItem(ItemStack stack) {
		feed = stack;
		sync();
	}

	@Override
	public ItemStack splitTheItem(int count) {
		ItemStack taken = feed.split(count);
		sync();
		return taken;
	}

	@Override
	public boolean canPlaceItem(int slot, ItemStack stack) {
		return stack.is(ModTags.TROUGH_FEED);
	}

	@Override
	public int[] getSlotsForFace(Direction side) {
		return SLOTS;
	}

	@Override
	public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction side) {
		return canPlaceItem(slot, stack);
	}

	@Override
	public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) {
		return false;
	}

	@Override
	public boolean stillValid(Player player) {
		return Container.stillValidBlockEntity(this, player);
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		feed = input.read("feed", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.store("feed", ItemStack.OPTIONAL_CODEC, feed);
	}
}
