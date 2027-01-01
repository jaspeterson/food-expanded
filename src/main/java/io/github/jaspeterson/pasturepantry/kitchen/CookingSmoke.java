package io.github.jaspeterson.pasturepantry.kitchen;

import com.mojang.serialization.Codec;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;

import net.minecraft.core.Registry;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;

import io.github.jaspeterson.pasturepantry.ModItems;
import io.github.jaspeterson.pasturepantry.ModTags;
import io.github.jaspeterson.pasturepantry.PasturePantry;

/** The smoke that food makes over a fire, which looks different for each fat. */
public enum CookingSmoke implements StringRepresentable {
	/** From a pan without any fat, where the food scorches. */
	DRY("dry", 0x55504C),
	/** From a grill, where there is none either, but the food isn't in a pan. */
	GRILL("grill", 0xC9C5BE),
	OIL("oil", 0xE3E8E6),
	BUTTER("butter", 0xF2D68C),
	LARD("lard", 0xB79F8A);

	public static final Codec<CookingSmoke> CODEC = StringRepresentable.fromEnum(CookingSmoke::values);
	public static final ParticleType<ColorParticleOption> PARTICLE = Registry.register(BuiltInRegistries.PARTICLE_TYPE,
			PasturePantry.id("cooking_smoke"), FabricParticleTypes.complex(ColorParticleOption::codec, ColorParticleOption::streamCodec));

	private final String name;
	private final int color;

	CookingSmoke(String name, int color) {
		this.name = name;
		this.color = color;
	}

	/** Loads this class, which registers the particle. */
	public static void init() {
	}

	/** The smoke that a cooking fat makes. Ones from other mods count as oil. */
	static CookingSmoke of(ItemStack fat) {
		return fat.is(ModTags.BUTTER) ? BUTTER : fat.is(ModItems.LARD) ? LARD : OIL;
	}

	ParticleOptions particle() {
		return ColorParticleOption.create(PARTICLE, 0xFF000000 | this.color);
	}

	@Override
	public String getSerializedName() {
		return this.name;
	}
}
