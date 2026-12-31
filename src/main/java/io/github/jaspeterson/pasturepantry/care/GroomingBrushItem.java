package io.github.jaspeterson.pasturepantry.care;

import com.mojang.serialization.Codec;

import io.github.jaspeterson.pasturepantry.ModSounds;
import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.PasturePantry;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** Once a day, brushing an animal heals it and halves whatever it is waiting for: to grow up, to have young, or to lay an egg. */
public class GroomingBrushItem extends Item {
	private static final int DAY = 24000;
	private static final float HEALING = 4;
	private static final AttachmentType<Long> LAST_BRUSHED = AttachmentRegistry.createPersistent(PasturePantry.id("last_brushed"), Codec.LONG);

	public GroomingBrushItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand hand) {
		if (!(entity instanceof Animal animal) || !animal.isAlive() || animal.is(ModTags.CANNOT_BE_BRUSHED)) {
			return InteractionResult.PASS;
		}
		if (animal.level() instanceof ServerLevel level) {
			long now = level.getGameTime();
			Long last = animal.getAttached(LAST_BRUSHED);
			if (last != null && now - last < DAY) {
				player.sendOverlayMessage(Component.translatable("message.pasture_pantry.grooming_brush.already", animal.getDisplayName()));
				return InteractionResult.CONSUME;
			}
			animal.setAttached(LAST_BRUSHED, now);
			brush(animal);
			level.sendParticles(ParticleTypes.HEART, animal.getX(), animal.getY(0.8), animal.getZ(), 4, animal.getBbWidth() / 2, 0.2, animal.getBbWidth() / 2, 0);
			animal.playSound(ModSounds.GROOMING_BRUSH_USE);
			stack.hurtAndBreak(1, player, hand.asEquipmentSlot());
		}
		return InteractionResult.SUCCESS;
	}

	private static void brush(Animal animal) {
		animal.heal(HEALING);
		// Below zero it is growing up, and above zero it is resting until it can have young again.
		animal.setAge(animal.getAge() / 2);
		int egg = Laying.timeLeft(animal);
		if (egg != Laying.NEVER) {
			Laying.setTimeLeft(animal, egg / 2);
		}
	}
}
