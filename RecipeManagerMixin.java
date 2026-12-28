package de.nixmc.itemcontrol.mixin;

import de.nixmc.itemcontrol.ItemControlMod;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import java.util.Optional;

@Mixin(RecipeManager.class)
public class RecipeManagerMixin {
    @Inject(method = "getRecipeFor", at = @At("RETURN"), cancellable = true)
    private <I extends net.minecraft.world.item.crafting.RecipeInput, T extends Recipe<I>> void itemcontrol$blockRecipe(
            net.minecraft.world.item.crafting.RecipeType<T> type, I input, net.minecraft.world.level.Level level,
            CallbackInfoReturnable<Optional<RecipeHolder<T>>> cir) {
        Optional<RecipeHolder<T>> result = cir.getReturnValue();
        if (result.isEmpty()) return;
        ItemStack output = result.get().value().getResultItem(level.registryAccess());
        ResourceLocation id = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(output.getItem());
        if (ItemControlMod.DISABLED_ITEMS.contains(id)) cir.setReturnValue(Optional.empty());
    }
}
