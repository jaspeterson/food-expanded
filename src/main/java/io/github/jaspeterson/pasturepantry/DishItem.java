package io.github.jaspeterson.pasturepantry;

import java.util.function.Consumer;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.Level;

import io.github.jaspeterson.pasturepantry.feast.Diet;
import io.github.jaspeterson.pasturepantry.feast.TastedDishes;

/** Prepared food, which lists the effects it gives in its tooltip. */
public class DishItem extends Item {
	public DishItem(Properties properties) {
		super(properties);
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity eater) {
		if (eater instanceof ServerPlayer player) {
			TastedDishes.taste(player, this);
			Diet.eat(player, stack);
		}
		return super.finishUsingItem(stack, level, eater);
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
			Consumer<Component> lines, TooltipFlag flag) {
		super.appendHoverText(stack, context, display, lines, flag);
		Consumable consumable = stack.get(DataComponents.CONSUMABLE);
		if (consumable == null) {
			return;
		}
		consumable.onConsumeEffects().forEach(effect -> {
			if (effect instanceof ApplyStatusEffectsConsumeEffect status) {
				PotionContents.addPotionTooltip(status.effects(), lines, 1.0F, context.tickRate());
			}
		});
	}
}
