package io.github.jaspeterson.pasturepantry.client;

import java.util.function.Function;

import com.mojang.blaze3d.vertex.PoseStack;

import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.animals.PastureAnimal;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;

/** Draws an animal whose young have a model of their own. */
public abstract class PastureRenderer<T extends PastureAnimal> extends MobRenderer<T, PastureRenderState, PastureModel> {
	private final PastureModel adult;
	private final PastureModel baby;

	/** The names are of files in {@code animals/}, without their endings. */
	protected PastureRenderer(EntityRendererProvider.Context context, String adult, Function<AnimalModel, PastureModel> adultModel,
			String baby, Function<AnimalModel, PastureModel> babyModel, float shadow) {
		super(context, adultModel.apply(AnimalModel.load(context.getResourceManager(), PasturePantry.id(adult))), shadow);
		this.adult = getModel();
		this.baby = babyModel.apply(AnimalModel.load(context.getResourceManager(), PasturePantry.id(baby)));
	}

	@Override
	public void submit(PastureRenderState state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
		model = state.isBaby ? baby : adult(state);
		super.submit(state, pose, collector, camera);
	}

	/** For animals whose males and females have different models. */
	protected PastureModel adult(PastureRenderState state) {
		return adult;
	}

	@Override
	public PastureRenderState createRenderState() {
		return new PastureRenderState();
	}

	@Override
	public void extractRenderState(T animal, PastureRenderState state, float partialTick) {
		super.extractRenderState(animal, state, partialTick);
		state.pose.copyFrom(animal.pose);
	}

	protected static Identifier texture(String name) {
		return PasturePantry.id("textures/entity/" + name + ".png");
	}
}
