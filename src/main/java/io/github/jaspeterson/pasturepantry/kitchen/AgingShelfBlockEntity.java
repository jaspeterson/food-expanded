package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalLong;

import com.mojang.serialization.Codec;

import io.github.jaspeterson.pasturepantry.ModBlocks;
import io.github.jaspeterson.pasturepantry.serving.ServingBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** Food that gets better with time. It remembers when each piece was put down, so it ages even while nobody is near or everybody sleeps. */
public class AgingShelfBlockEntity extends ServingBlockEntity {
	private static final int CHECK_INTERVAL = 20;

	private final long[] since = new long[this.layout().piles()];

	public AgingShelfBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlocks.AGING_SHELF_ENTITY, pos, state);
	}

	@Override
	public void setPile(int pile, ItemStack stack) {
		this.since[pile] = this.level == null ? 0 : FoodClock.now(this.level);
		super.setPile(pile, stack);
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, AgingShelfBlockEntity shelf) {
		if (level.getGameTime() % CHECK_INTERVAL == 0) {
			shelf.age((ServerLevel) level, FoodClock.now(level));
		}
	}

	/** Ticks until the food in this pile has aged, or empty if it doesn't age any more. */
	public OptionalLong timeLeft(int pile) {
		return TimedRecipe.Kind.AGING.find(this.level, this.getPile(pile)).stream()
				.mapToLong(aging -> this.since[pile] + aging.time() - FoodClock.now(this.level)).findFirst();
	}

	/** Finishes everything that is old enough by this time. */
	public void age(ServerLevel level, long now) {
		for (int pile = 0; pile < this.since.length; pile++) {
			ItemStack food = this.getPile(pile);
			long age = now - this.since[pile];
			var recipe = TimedRecipe.Kind.AGING.find(level, food).filter(aging -> age >= aging.time());
			if (recipe.isPresent()) {
				this.setPile(pile, recipe.get().assemble(new SingleRecipeInput(food)));
				level.sendParticles(ParticleTypes.HAPPY_VILLAGER, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.5,
						this.worldPosition.getZ() + 0.5, 6, 0.3, 0.1, 0.3, 0.01);
			}
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		List<Long> saved = input.read("since", Codec.LONG.listOf()).orElse(List.of());
		for (int pile = 0; pile < this.since.length; pile++) {
			this.since[pile] = pile < saved.size() ? saved.get(pile) : 0;
		}
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.store("since", Codec.LONG.listOf(), Arrays.stream(this.since).boxed().toList());
	}
}
