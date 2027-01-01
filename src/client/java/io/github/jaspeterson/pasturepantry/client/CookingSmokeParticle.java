package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.BaseAshSmokeParticle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ColorParticleOption;

/** A puff of smoke in the color of the fat that the food fries in. */
public class CookingSmokeParticle extends BaseAshSmokeParticle {
	private CookingSmokeParticle(ClientLevel level, double x, double y, double z, double speedX, double speedY, double speedZ,
			ColorParticleOption smoke, SpriteSet sprites) {
		super(level, x, y, z, 0.1F, 0.1F, 0.1F, speedX, speedY, speedZ, 0.8F, sprites, 0, 10, -0.06F, true);
		// Not all puffs are equally bright.
		float shade = 0.85F + 0.15F * this.random.nextFloat();
		this.setColor(smoke.getRed() * shade, smoke.getGreen() * shade, smoke.getBlue() * shade);
	}

	static ParticleProvider<ColorParticleOption> provider(SpriteSet sprites) {
		return (smoke, level, x, y, z, speedX, speedY, speedZ, random) -> new CookingSmokeParticle(level, x, y, z, speedX, speedY, speedZ,
				smoke, sprites);
	}
}
