package io.github.jaspeterson.pasturepantry.client;

import com.mojang.blaze3d.vertex.PoseStack;

import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.animals.Duck;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;

public class DuckRenderer extends MobRenderer<Duck, DuckRenderState, DuckModel> {
	// Vanilla's chicken stands in until Astra's duck is accepted. Then these become "duck", "duckling", and our own textures.
	private static final Identifier ADULT = PasturePantry.id("placeholder/duck");
	private static final Identifier BABY = PasturePantry.id("placeholder/duckling");
	private static final Identifier ADULT_TEXTURE = Identifier.withDefaultNamespace("textures/entity/chicken/chicken_temperate.png");
	private static final Identifier BABY_TEXTURE = Identifier.withDefaultNamespace("textures/entity/chicken/chicken_temperate_baby.png");
	private static final float SHADOW = 0.3F;

	private final DuckModel adult;
	private final DuckModel baby;

	public DuckRenderer(EntityRendererProvider.Context context) {
		super(context, new DuckModel(AnimalModel.load(context.getResourceManager(), ADULT)), SHADOW);
		adult = getModel();
		baby = new DuckModel(AnimalModel.load(context.getResourceManager(), BABY));
	}

	@Override
	public void submit(DuckRenderState state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
		model = state.isBaby ? baby : adult;
		super.submit(state, pose, collector, camera);
	}

	@Override
	public Identifier getTextureLocation(DuckRenderState state) {
		return state.isBaby ? BABY_TEXTURE : ADULT_TEXTURE;
	}

	@Override
	public DuckRenderState createRenderState() {
		return new DuckRenderState();
	}

	@Override
	public void extractRenderState(Duck duck, DuckRenderState state, float partialTick) {
		super.extractRenderState(duck, state, partialTick);
		state.swim = duck.swim(partialTick);
		state.flap = duck.flap(partialTick);
		state.dabble.copyFrom(duck.dabble);
	}
}
