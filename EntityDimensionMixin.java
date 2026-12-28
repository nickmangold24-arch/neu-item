package de.nixmc.itemcontrol.mixin;

import de.nixmc.itemcontrol.ItemControlMod;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityDimensionMixin {
    @Inject(method = "changeDimension", at = @At("HEAD"), cancellable = true)
    private void itemcontrol$blockDimension(ServerLevel destination, CallbackInfoReturnable<Entity> cir) {
        if (ItemControlMod.isDimensionDisabled(destination.dimension().location())) cir.setReturnValue(null);
    }
}
