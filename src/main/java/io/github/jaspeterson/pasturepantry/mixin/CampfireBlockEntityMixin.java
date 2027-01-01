package io.github.jaspeterson.pasturepantry.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import org.spongepowered.asm.mixin.Mixin;

import io.github.jaspeterson.pasturepantry.cookbook.Discoveries;

/** A campfire forgets who put the food on it, so it goes into their cookbook right away. */
@Mixin(CampfireBlockEntity.class)
abstract class CampfireBlockEntityMixin {
	@WrapMethod(method = "placeFood")
	private boolean pasturePantry$discover(ServerLevel level, LivingEntity cook, ItemStack food, Operation<Boolean> original) {
		SingleRecipeInput input = new SingleRecipeInput(food.copyWithCount(1));
		boolean placed = original.call(level, cook, food);
		if (placed && cook instanceof Player player) {
			level.recipeAccess().getRecipeFor(RecipeType.CAMPFIRE_COOKING, input, level)
					.ifPresent(recipe -> Discoveries.made(player, recipe.value().assemble(input)));
		}
		return placed;
	}
}
