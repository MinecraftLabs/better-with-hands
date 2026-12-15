package com.sajmonoriginal.betterwithhands.mixin.client;

import com.sajmonoriginal.betterwithhands.option.BetterWithHandsOptions;
import com.sajmonoriginal.betterwithhands.util.DualWieldHelper;
import com.sajmonoriginal.betterwithhands.util.DynamicPriorityHelper;
import com.sajmonoriginal.betterwithhands.util.OffhandCapable;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.util.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(value = Minecraft.class, remap = false)
public abstract class MinecraftMixin {

    @Inject(method = "clickMouse", at = @At("HEAD"), cancellable = true)
    private void onClickWithDualSwords(int button, boolean state, boolean hitBlock, CallbackInfo ci) {
        Minecraft mc = Minecraft.getMinecraft();
        Player player = mc.thePlayer;

        if (!state || player == null || player.getHeldObject() != null) {
            return;
        }

        ItemStack mainHand = player.inventory.getCurrentItem();
        ItemStack offHand = ((OffhandCapable) player.inventory).betterWithHands$getOffhandItem();

        if (!DynamicPriorityHelper.isDualWieldingSwords(mainHand, offHand)) {
            return;
        }

        boolean leftHandMode = mc.gameSettings != null
            && ((BetterWithHandsOptions) mc.gameSettings).betterWithHands$getLeftHandMode().value;
        HitResult hit = mc.objectMouseOver;

        if (button == 0) {
            if (hit != null && hit.hitType == HitResult.HitType.ENTITY && hit.entity != null) {
                DualWieldHelper.setUseOffhandForAttack(!leftHandMode);
            }
        } else if (button == 1) {
            if (hit != null && hit.hitType == HitResult.HitType.ENTITY && hit.entity != null) {
                if (mc.playerController.interact(player, hit.entity)) {
                    ci.cancel();
                    return;
                }
                DualWieldHelper.setUseOffhandForAttack(leftHandMode);
                mc.playerController.swingItem(true);
                player.attackTargetEntityWithCurrentItem(hit.entity);
                ci.cancel();
            } else if (hit != null && hit.hitType == HitResult.HitType.TILE) {
                // Allow normal block/container/anchor interaction when right-clicking blocks with dual swords
                return;
            } else {
                mc.playerController.swingItem(false);
                ci.cancel();
            }
        }
    }
}
