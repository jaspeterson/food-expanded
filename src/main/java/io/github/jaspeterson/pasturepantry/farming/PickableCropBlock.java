package io.github.jaspeterson.pasturepantry.farming;

import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** A crop that is picked by hand when ripe. The plant stays and grows more. */
public class PickableCropBlock extends PantryCropBlock {
	private static final int AGE_AFTER_PICKING = 4;

	private final Supplier<Item> fruit;

	public PickableCropBlock(Properties properties, Supplier<Item> seed, Supplier<Item> fruit) {
		super(properties, seed);
		this.fruit = fruit;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
			BlockHitResult hit) {
		if (!this.isMaxAge(state)) {
			return InteractionResult.PASS;
		}
		if (!level.isClientSide()) {
			popResource(level, pos, new ItemStack(this.fruit.get(), 1 + level.getRandom().nextInt(2)));
			level.setBlock(pos, this.getStateForAge(AGE_AFTER_PICKING), Block.UPDATE_CLIENTS);
			level.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0F, 1.0F);
		}
		return InteractionResult.SUCCESS;
	}
}
