package io.github.jaspeterson.pasturepantry;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public final class ModEffects {
	/** Given by a proper meal: two extra hearts for as long as it lasts, and two more for each level above the first. */
	public static final Holder<MobEffect> HEARTY = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,
			PasturePantry.id("hearty"), new MobEffect(MobEffectCategory.BENEFICIAL, 0xC9562F) {
			}.addAttributeModifier(Attributes.MAX_HEALTH, PasturePantry.id("effect.hearty"), 4.0,
					AttributeModifier.Operation.ADD_VALUE));

	/** Given by a varied diet: one extra heart for as long as it lasts, and one more for each level above the first. */
	public static final Holder<MobEffect> WHOLESOME = Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,
			PasturePantry.id("wholesome"), new MobEffect(MobEffectCategory.BENEFICIAL, 0x7FA650) {
			}.addAttributeModifier(Attributes.MAX_HEALTH, PasturePantry.id("effect.wholesome"), 2.0,
					AttributeModifier.Operation.ADD_VALUE));

	private ModEffects() {
	}

	public static void init() {
	}
}
