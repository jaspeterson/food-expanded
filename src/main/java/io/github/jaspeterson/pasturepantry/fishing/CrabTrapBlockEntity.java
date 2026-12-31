package io.github.jaspeterson.pasturepantry.fishing;

import java.util.ArrayList;
import java.util.List;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.SyncedBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

/** Turns bait into crabs and shrimp. It goes by the time of the world, so it keeps catching even while nobody is near. */
public class CrabTrapBlockEntity extends SyncedBlockEntity {
	/** How much bait fits, and how many catches. */
	public static final int SIZE = 4;
	private static final int SHORTEST_WAIT = 3600;
	private static final int LONGEST_WAIT = 7200;
	private static final int CHECK_INTERVAL = 20;
	private static final ResourceKey<LootTable> CATCH = ResourceKey.create(Registries.LOOT_TABLE, PasturePantry.id("gameplay/crab_trap"));

	private ItemStack bait = ItemStack.EMPTY;
	private final List<ItemStack> caught = new ArrayList<>();
	private int catches;
	/** The game time when something will next go in. */
	private long nextCatch;

	public CrabTrapBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.CRAB_TRAP_ENTITY, pos, state);
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, CrabTrapBlockEntity trap) {
		if (level.getGameTime() % CHECK_INTERVAL == 0) {
			trap.catchUp((ServerLevel) level, level.getGameTime());
		}
	}

	/** Catches everything that would have gone in by this time. */
	public void catchUp(ServerLevel level, long now) {
		if (bait.isEmpty() || catches >= SIZE) {
			return;
		}
		if (!isInWater() || !isInGoodWater()) {
			nextCatch = now + nextWait();
			return;
		}
		boolean changed = false;
		while (!bait.isEmpty() && catches < SIZE && now >= nextCatch) {
			LootParams params = new LootParams.Builder(level).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(worldPosition))
					.create(LootContextParamSets.CHEST);
			caught.addAll(level.getServer().reloadableRegistries().getLootTable(CATCH).getRandomItems(params));
			bait.shrink(1);
			catches++;
			nextCatch += nextWait();
			changed = true;
		}
		if (changed) {
			ModSounds.play(level, worldPosition, ModSounds.CRAB_TRAP_CATCH);
			sync();
		}
	}

	private int nextWait() {
		return level.getRandom().nextIntBetweenInclusive(SHORTEST_WAIT, LONGEST_WAIT);
	}

	public boolean isInWater() {
		return getBlockState().getValue(CrabTrapBlock.WATERLOGGED);
	}

	/** Whether crabs and shrimp live here. */
	public boolean isInGoodWater() {
		return level.getBiome(worldPosition).is(ModTags.HAS_CRABS);
	}

	public ItemStack bait() {
		return bait;
	}

	public boolean hasCatch() {
		return catches > 0;
	}

	public int catches() {
		return catches;
	}

	/** Whether this fits in with the bait that is already there. */
	public boolean hasRoomFor(ItemStack stack) {
		return bait.isEmpty() || bait.getCount() < SIZE && ItemStack.isSameItemSameComponents(bait, stack);
	}

	public void addBait(ItemStack stack) {
		if (bait.isEmpty()) {
			bait = stack.copyWithCount(1);
			nextCatch = level.getGameTime() + nextWait();
		} else {
			bait.grow(1);
		}
		sync();
	}

	public ItemStack takeBait() {
		ItemStack taken = bait;
		bait = ItemStack.EMPTY;
		sync();
		return taken;
	}

	public List<ItemStack> takeCatch() {
		List<ItemStack> taken = List.copyOf(caught);
		if (catches >= SIZE) {
			// It was too full to catch anything, so the wait starts now.
			nextCatch = level.getGameTime() + nextWait();
		}
		caught.clear();
		catches = 0;
		sync();
		return taken;
	}

	@Override
	protected BlockState updatedState(BlockState state) {
		return state.setValue(CrabTrapBlock.CONTENTS, hasCatch() ? CrabTrapBlock.Contents.CATCH
				: bait.isEmpty() ? CrabTrapBlock.Contents.EMPTY : CrabTrapBlock.Contents.BAIT);
	}

	@Override
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		super.preRemoveSideEffects(pos, state);
		if (level != null) {
			caught.forEach(stack -> Block.popResource(level, pos, stack));
			Block.popResource(level, pos, bait);
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		bait = input.read("bait", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY);
		caught.clear();
		caught.addAll(input.read("caught", ItemStack.CODEC.listOf()).orElse(List.of()));
		catches = input.getIntOr("catches", 0);
		nextCatch = input.getLongOr("next_catch", 0);
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.store("bait", ItemStack.OPTIONAL_CODEC, bait);
		output.store("caught", ItemStack.CODEC.listOf(), caught);
		output.putInt("catches", catches);
		output.putLong("next_catch", nextCatch);
	}
}
