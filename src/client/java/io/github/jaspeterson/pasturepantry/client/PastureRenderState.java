package io.github.jaspeterson.pasturepantry.client;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

/** What our animals' models need to know. Each animal only uses what applies to it. */
public class PastureRenderState extends LivingEntityRenderState {
	/** The pose it strikes now and then. */
	public final AnimationState pose = new AnimationState();
	/** From 0 when supported to 1 in the air. */
	public float flap;
	/** From 0 on land to 1 on water. */
	public float swim;
	/** Whether it is the showier of two kinds, such as a tom turkey. */
	public boolean showy;
}
