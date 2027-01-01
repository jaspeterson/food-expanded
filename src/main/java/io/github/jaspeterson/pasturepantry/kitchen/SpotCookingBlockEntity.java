package io.github.jaspeterson.pasturepantry.kitchen;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;

/** Holds up to four pieces of food that each cook on their own. */
public abstract class SpotCookingBlockEntity extends KitchenBlockEntity {
	public static final int SPOTS = 4;

	/** One piece of food. What it turns into is decided when it goes in. */
	protected static final class Piece {
		private static final Codec<List<Piece>> LIST_CODEC = RecordCodecBuilder.<Piece>create(instance -> instance.group(
				Codec.intRange(0, SPOTS - 1).fieldOf("spot").forGetter(piece -> piece.spot),
				ItemStack.CODEC.fieldOf("raw").forGetter(piece -> piece.raw),
				ItemStack.CODEC.fieldOf("cooked").forGetter(piece -> piece.cooked),
				Codec.INT.fieldOf("time").forGetter(piece -> piece.time),
				Codec.INT.fieldOf("progress").forGetter(piece -> piece.progress),
				Codec.INT.fieldOf("waited").forGetter(piece -> piece.waited),
				Codec.BOOL.fieldOf("flipped").forGetter(piece -> piece.flipped),
				Codec.BOOL.fieldOf("bonus").forGetter(piece -> piece.bonus)
		).apply(instance, Piece::new)).listOf();

		final int spot;
		final ItemStack raw;
		final ItemStack cooked;
		/** Ticks it needs in all. */
		final int time;
		int progress;
		/** Ticks since it started asking for the player. */
		int waited;
		boolean flipped;
		boolean bonus;

		private Piece(int spot, ItemStack raw, ItemStack cooked, int time, int progress, int waited, boolean flipped, boolean bonus) {
			this.spot = spot;
			this.raw = raw;
			this.cooked = cooked;
			this.time = time;
			this.progress = progress;
			this.waited = waited;
			this.flipped = flipped;
			this.bonus = bonus;
		}

		public ItemStack raw() {
			return this.raw;
		}

		public boolean isDone() {
			return this.progress >= this.time;
		}

		public int timeLeft() {
			return this.time - this.progress;
		}

		public void advance(int ticks) {
			this.progress += ticks;
		}
	}

	private final Piece[] pieces = new Piece[SPOTS];
	/** When each piece was seen turning cooked side up, on the client only, for the animation. */
	private final long[] turnedAt = new long[SPOTS];

	protected SpotCookingBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
		Arrays.fill(this.turnedAt, Long.MIN_VALUE);
	}

	/** The spot nearest to a click. */
	public static int spotAt(BlockHitResult hit, BlockPos pos) {
		return (hit.getLocation().x - pos.getX() >= 0.5 ? 1 : 0) + (hit.getLocation().z - pos.getZ() >= 0.5 ? 2 : 0);
	}

	protected Stream<Piece> pieces() {
		return Arrays.stream(this.pieces).filter(Objects::nonNull);
	}

	public boolean isEmpty() {
		return this.pieces().findAny().isEmpty();
	}

	/** The preferred spot if it is empty, otherwise the first that is, or -1. */
	public int findRoom(int preferred) {
		if (this.pieces[preferred] == null) {
			return preferred;
		}
		return Arrays.asList(this.pieces).indexOf(null);
	}

	/** Whether there is a piece in this spot that passes. */
	protected boolean has(int spot, Predicate<Piece> test) {
		return this.pieces[spot] != null && test.test(this.pieces[spot]);
	}

	public boolean hasFood(int spot) {
		return this.pieces[spot] != null;
	}

	/** Whether the food in this spot is ready. */
	public boolean isDone(int spot) {
		return this.has(spot, Piece::isDone);
	}

	/** Whether any of the food is ready. */
	public boolean hasDone() {
		return this.pieces().anyMatch(Piece::isDone);
	}

	protected Piece piece(int spot) {
		return this.pieces[spot];
	}

	/** Puts one of this food on an empty spot. */
	protected void put(int spot, ItemStack raw, ItemStack cooked, int time) {
		this.pieces[spot] = new Piece(spot, raw.copyWithCount(1), cooked, time, 0, 0, false, false);
		this.sync();
	}

	protected Piece remove(int spot) {
		Piece piece = this.pieces[spot];
		this.pieces[spot] = null;
		this.sync();
		return piece;
	}

	/** Takes back the piece in this spot, or returns empty if there is none or it has cooked enough to show. */
	public ItemStack takeRaw(int spot) {
		return this.has(spot, piece -> !this.looksCooked(piece)) ? this.remove(spot).raw : ItemStack.EMPTY;
	}

	/** Whether to draw the piece cooked. From then on it can't be taken back raw. */
	protected abstract boolean looksCooked(Piece piece);

	/** The food that a finished piece gives. */
	protected ItemStack finished(Piece piece) {
		return piece.cooked;
	}

	/** What to draw in a spot. */
	public ItemStack shown(int spot) {
		Piece piece = this.pieces[spot];
		return piece == null ? ItemStack.EMPTY : this.looksCooked(piece) ? piece.cooked : piece.raw;
	}

	/** Ticks since a piece was seen turning over, or a very large number if it wasn't. For the client. */
	public float ticksSinceTurned(int spot, float partialTick) {
		return this.level == null || this.turnedAt[spot] == Long.MIN_VALUE ? Float.MAX_VALUE
				: this.level.getGameTime() - this.turnedAt[spot] + partialTick;
	}

	@Override
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		super.preRemoveSideEffects(pos, state);
		if (this.level != null) {
			NonNullList<ItemStack> contents = NonNullList.create();
			this.pieces().forEach(piece -> contents.add(piece.isDone() ? piece.cooked : piece.raw));
			Containers.dropContents(this.level, pos, contents);
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		boolean watching = this.level != null && this.level.isClientSide();
		Piece[] before = this.pieces.clone();
		Arrays.fill(this.pieces, null);
		input.read("pieces", Piece.LIST_CODEC).orElse(List.of()).forEach(piece -> this.pieces[piece.spot] = piece);
		for (int spot = 0; spot < SPOTS; spot++) {
			Piece piece = this.pieces[spot];
			if (piece == null || !this.looksCooked(piece)) {
				this.turnedAt[spot] = Long.MIN_VALUE;
			} else if (watching && before[spot] != null && !this.looksCooked(before[spot])) {
				this.turnedAt[spot] = this.level.getGameTime();
			}
		}
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.store("pieces", Piece.LIST_CODEC, this.pieces().toList());
	}
}
