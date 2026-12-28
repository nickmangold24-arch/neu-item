package de.nixmc.itemcontrol.mixin;

import de.nixmc.itemcontrol.ItemControlMod;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public class ItemEntityMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void itemcontrol$removeDisabledItem(CallbackInfo ci) {
        ItemEntity self = (ItemEntity) (Object) this;
        if (ItemControlMod.DISABLED_ITEMS.contains(net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(self.getItem().getItem()))) {
            self.discard();
        }
    }
}
