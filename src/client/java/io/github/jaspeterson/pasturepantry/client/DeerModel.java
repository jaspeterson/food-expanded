package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.model.geom.ModelPart;

import org.jspecify.annotations.Nullable;

/** A bone called antlers only shows on bucks. */
public class DeerModel extends PastureModel {
	private final @Nullable ModelPart antlers;

	public DeerModel(AnimalModel model) {
		super(model, "graze");
		antlers = model.root().createPartLookup().apply("antlers");
	}

	@Override
	public void setupAnim(PastureRenderState state) {
		super.setupAnim(state);
		if (antlers != null) {
			antlers.visible = state.showy;
		}
	}
}
