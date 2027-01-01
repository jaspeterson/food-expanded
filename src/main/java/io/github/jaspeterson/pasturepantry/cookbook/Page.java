package io.github.jaspeterson.pasturepantry.cookbook;

import java.util.List;
import java.util.Optional;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;

/** One food in the cookbook, and every way to make it. A page with no ways is for food that the reader hasn't made yet. */
public record Page(Holder<Item> food, List<Way> ways) {
	/**
	 * @param count     how many it makes
	 * @param container what each serving is taken with, if anything
	 */
	public record Way(Place place, List<Ingredient> ingredients, int count, Optional<ItemStackTemplate> container) {
		static final StreamCodec<RegistryFriendlyByteBuf, Way> STREAM_CODEC = StreamCodec.composite(
				ByteBufCodecs.VAR_INT.map(index -> Place.values()[index], Place::ordinal), Way::place,
				Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), Way::ingredients,
				ByteBufCodecs.VAR_INT, Way::count,
				ItemStackTemplate.STREAM_CODEC.apply(ByteBufCodecs::optional), Way::container,
				Way::new);
	}

	public boolean isDiscovered() {
		return !this.ways.isEmpty();
	}

	static final StreamCodec<RegistryFriendlyByteBuf, Page> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.holderRegistry(Registries.ITEM), Page::food,
			Way.STREAM_CODEC.apply(ByteBufCodecs.list()), Page::ways,
			Page::new);
}
