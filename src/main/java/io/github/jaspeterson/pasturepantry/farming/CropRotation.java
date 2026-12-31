package io.github.jaspeterson.pasturepantry.farming;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mojang.serialization.Codec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;

import io.github.jaspeterson.pasturepantry.PasturePantry;

/** Farmland remembers the last crop harvested from it, and gives one extra when the next is a different one. */
public final class CropRotation {
	/** For each chunk, the last crop harvested from each block of farmland. */
	private static final AttachmentType<Map<Long, Block>> LAST_CROPS = AttachmentRegistry.createPersistent(PasturePantry.id("last_crops"),
			Codec.unboundedMap(Codec.STRING.xmap(Long::parseLong, String::valueOf), BuiltInRegistries.BLOCK.byNameCodec()));

	private CropRotation() {
	}

	public static void init() {
		PlayerBlockBreakEvents.AFTER.register(CropRotation::afterBreaking);
	}

	private static void afterBreaking(Level level, Player player, BlockPos pos, BlockState state, BlockEntity entity) {
		if (level instanceof ServerLevel server && !player.isCreative() && isRipe(state)) {
			boolean upper = state.getBlock() instanceof TallCropBlock && state.getValue(TallCropBlock.HALF) == DoubleBlockHalf.UPPER;
			BlockPos crop = upper ? pos.below() : pos;
			BlockState harvested = upper ? state.setValue(TallCropBlock.HALF, DoubleBlockHalf.LOWER) : state;
			reward(server, player, crop, state.getBlock(), best(Block.getDrops(harvested, server, crop, entity, player, player.getMainHandItem())));
		}
	}

	private static boolean isRipe(BlockState state) {
		return state.getBlock() instanceof CropBlock crop ? crop.isMaxAge(state)
				: state.getBlock() instanceof TallCropBlock && state.getValue(TallCropBlock.AGE) == TallCropBlock.MAX_AGE;
	}

	/** The harvest itself and not its seeds, if there is both. */
	private static ItemStack best(List<ItemStack> drops) {
		return drops.stream().filter(drop -> !drop.is(ConventionalItemTags.SEEDS)).findFirst()
				.orElse(drops.isEmpty() ? ItemStack.EMPTY : drops.getFirst());
	}

	/** Remembers this harvest, and drops one extra of this item if the last crop here was a different one. */
	static void reward(ServerLevel level, Player player, BlockPos pos, Block crop, ItemStack harvest) {
		BlockPos soil = pos.below();
		if (!level.getBlockState(soil).is(BlockTags.SUPPORTS_CROPS)) {
			return;
		}
		var chunk = level.getChunkAt(soil);
		Map<Long, Block> crops = new HashMap<>(chunk.getAttachedOrElse(LAST_CROPS, Map.of()));
		Block last = crops.put(soil.asLong(), crop);
		if (last == crop) {
			return;
		}
		chunk.setAttached(LAST_CROPS, Map.copyOf(crops));
		if (last != null && !harvest.isEmpty()) {
			Block.popResource(level, pos, harvest.copyWithCount(1));
			level.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 0.4, pos.getZ() + 0.5, 5, 0.3, 0.2, 0.3, 0);
			player.sendOverlayMessage(Component.translatable("message.pasture_pantry.crop_rotation.rested"));
		}
	}
}
