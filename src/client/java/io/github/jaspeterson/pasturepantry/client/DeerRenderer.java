package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.animals.Deer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class DeerRenderer extends PastureRenderer<Deer> {
	// Does are bucks without antlers until Astra's doe, ART-084, is accepted.
	private static final Identifier ADULT = texture("deer");
	private static final Identifier FAWN = texture("fawn");

	public DeerRenderer(EntityRendererProvider.Context context) {
		super(context, "deer", DeerModel::new, "fawn", DeerModel::new, 0.6F);
	}

	@Override
	public Identifier getTextureLocation(PastureRenderState state) {
		return state.isBaby ? FAWN : ADULT;
	}

	@Override
	public void extractRenderState(Deer deer, PastureRenderState state, float partialTick) {
		super.extractRenderState(deer, state, partialTick);
		state.showy = deer.isBuck();
	}
}
