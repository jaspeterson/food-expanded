package io.github.jaspeterson.pasturepantry.test;

import java.util.UUID;

import com.mojang.authlib.GameProfile;

import io.netty.channel.embedded.EmbeddedChannel;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;

/** A player who is really in the world, so that animals notice them. The helper's own is always in creative, which animals ignore. */
final class Visitor extends ServerPlayer {
	private boolean asleep;

	private Visitor(GameTestHelper helper, CommonListenerCookie cookie) {
		super(helper.getLevel().getServer(), helper.getLevel(), cookie.gameProfile(), cookie.clientInformation());
	}

	static Visitor arrive(GameTestHelper helper, Vec3 pos) {
		CommonListenerCookie cookie = CommonListenerCookie.createInitial(new GameProfile(UUID.randomUUID(), "visitor"), false);
		Visitor visitor = new Visitor(helper, cookie);
		var connection = new net.minecraft.network.Connection(PacketFlow.SERVERBOUND);
		new EmbeddedChannel(connection);
		helper.getLevel().getServer().getPlayerList().placeNewPlayer(connection, visitor, cookie);
		GameType.SURVIVAL.updatePlayerAbilities(visitor.getAbilities());
		visitor.snapTo(helper.absoluteVec(pos));
		return visitor;
	}

	/** Sleeps as if the night had been spent in this bed already. */
	void fallAsleep(BlockPos bed) {
		this.asleep = true;
		if (!this.startSleeping(bed)) {
			throw new IllegalStateException("There is no bed");
		}
		this.level().updateSleepingPlayerList();
	}

	@Override
	public boolean isSleepingLongEnough() {
		return this.asleep || super.isSleepingLongEnough();
	}

	/** Has to be called at the end of a test, or the visitor stays for the others. */
	void leave() {
		level().getServer().getPlayerList().remove(this);
	}

	@Override
	public GameType gameMode() {
		return GameType.SURVIVAL;
	}
}
