package io.github.jaspeterson.pasturepantry.care;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.SyncedBlockEntity;
import io.github.jaspeterson.pasturepantry.animals.Bird;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Calls the bird nearby that will lay the next egg, and keeps the egg. */
public class NestBoxBlockEntity extends SyncedBlockEntity {
	/** How many eggs fit. */
	public static final int SIZE = 12;
	/** How long before it would lay an egg a bird sets out for the nest. */
	private static final int SETS_OUT = 600;
	private static final double RANGE = 8;
	private static final double REACH = 1.1;
	private static final double WALK = 1;
	private static final int CHECK_INTERVAL = 20;
	private static final int LAY_TIME = 6000;

	private final List<ItemStack> eggs = new ArrayList<>();

	public NestBoxBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.NEST_BOX_ENTITY, pos, state);
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, NestBoxBlockEntity nest) {
		if ((level.getGameTime() + pos.asLong()) % CHECK_INTERVAL == 0 && nest.count() < SIZE) {
			nest.callBird((ServerLevel) level);
		}
	}

	private void callBird(ServerLevel level) {
		Vec3 middle = Vec3.atBottomCenterOf(worldPosition);
		level.getEntitiesOfClass(Animal.class, new AABB(worldPosition).inflate(RANGE), animal -> animal.isAlive() && Laying.timeLeft(animal) <= SETS_OUT)
				.stream().min(Comparator.comparingInt(Laying::timeLeft)).ifPresent(bird -> {
					if (bird.distanceToSqr(middle) > REACH * REACH) {
						bird.getNavigation().moveTo(middle.x, middle.y, middle.z, WALK);
					} else {
						lay(level, bird);
					}
				});
	}

	private void lay(ServerLevel level, Animal bird) {
		ResourceKey<LootTable> loot = bird instanceof Bird ours ? ours.eggLoot() : BuiltInLootTables.CHICKEN_LAY;
		bird.dropFromGiftLootTable(level, loot, (where, egg) -> add(egg));
		Laying.setTimeLeft(bird, LAY_TIME + level.getRandom().nextInt(LAY_TIME));
		ModSounds.play(level, worldPosition, ModSounds.NEST_BOX_LAY);
		sync();
	}

	private void add(ItemStack egg) {
		for (ItemStack stack : eggs) {
			if (ItemStack.isSameItemSameComponents(stack, egg) && stack.getCount() + egg.getCount() <= stack.getMaxStackSize()) {
				stack.grow(egg.getCount());
				return;
			}
		}
		eggs.add(egg.copy());
	}

	public int count() {
		return eggs.stream().mapToInt(ItemStack::getCount).sum();
	}

	public List<ItemStack> takeEggs() {
		List<ItemStack> taken = List.copyOf(eggs);
		eggs.clear();
		sync();
		return taken;
	}

	@Override
	protected BlockState updatedState(BlockState state) {
		return state.setValue(NestBoxBlock.EGGS, Math.min(3, count()));
	}

	@Override
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		super.preRemoveSideEffects(pos, state);
		if (level != null) {
			eggs.forEach(egg -> Block.popResource(level, pos, egg));
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		eggs.clear();
		eggs.addAll(input.read("eggs", ItemStack.CODEC.listOf()).orElse(List.of()));
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.store("eggs", ItemStack.CODEC.listOf(), eggs);
	}
}
