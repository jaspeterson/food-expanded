package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class DuckRenderState extends LivingEntityRenderState {
	public final AnimationState dabble = new AnimationState();
	/** From 0 on land to 1 on water. */
	public float swim;
	/** From 0 when supported to 1 in the air. */
	public float flap;
}
