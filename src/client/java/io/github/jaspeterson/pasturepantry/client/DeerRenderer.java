package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.PasturePantry;
import io.github.jaspeterson.pasturepantry.animals.Deer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class DeerRenderer extends PastureRenderer<Deer> {
	private static final Identifier BUCK = texture("deer");
	private static final Identifier DOE = texture("doe");
	private static final Identifier FAWN = texture("fawn");

	private final PastureModel doe;

	public DeerRenderer(EntityRendererProvider.Context context) {
		super(context, "deer", DeerRenderer::model, "fawn", DeerRenderer::model, 0.6F);
		doe = model(AnimalModel.load(context.getResourceManager(), PasturePantry.id("doe")));
	}

	private static PastureModel model(AnimalModel model) {
		return new PastureModel(model, "graze");
	}

	@Override
	protected PastureModel adult(PastureRenderState state) {
		return state.showy ? super.adult(state) : doe;
	}

	@Override
	public Identifier getTextureLocation(PastureRenderState state) {
		return state.isBaby ? FAWN : state.showy ? BUCK : DOE;
	}

	@Override
	public void extractRenderState(Deer deer, PastureRenderState state, float partialTick) {
		super.extractRenderState(deer, state, partialTick);
		state.showy = deer.isBuck();
	}
}
