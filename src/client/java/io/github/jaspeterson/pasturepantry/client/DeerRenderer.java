package io.github.jaspeterson.pasturepantry.client;

import io.github.jaspeterson.pasturepantry.animals.Deer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class DeerRenderer extends PastureRenderer<Deer> {
	// A shorn sheep with antlers stands in until Astra's deer is accepted.
	private static final Identifier ADULT = vanilla("sheep/sheep");
	private static final Identifier FAWN = vanilla("sheep/sheep");

	public DeerRenderer(EntityRendererProvider.Context context) {
		super(context, "placeholder/deer", DeerModel::new, "placeholder/fawn", DeerModel::new, 0.6F);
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
