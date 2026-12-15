package com.sajmonoriginal.betterwithhands.mixin;

import net.minecraft.core.player.inventory.menu.MenuAbstract;
import net.minecraft.core.player.inventory.menu.MenuInventory;
import net.minecraft.core.player.inventory.menu.MenuInventoryCreative;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MenuAbstract.class, remap = false)
public abstract class MenuAbstractMixin {
    @Inject(method = "getHotbarSlotId", at = @At("HEAD"), cancellable = true)
    private void betterWithHands$getHotbarSlotId(int number, CallbackInfoReturnable<Integer> cir) {
        if ((Object) this instanceof MenuInventory && !((Object) this instanceof MenuInventoryCreative)) {
            MenuInventory menu = (MenuInventory) (Object) this;
            int armorSize = (menu.inventory != null && menu.inventory.armorInventory != null)
                ? menu.inventory.armorInventory.length
                : 4;
            cir.setReturnValue(5 + armorSize + 27 + number - 1);
        }
    }
}
