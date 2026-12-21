package com.cogworks.weaponsdivision.mixin;

import com.cogworks.weaponsdivision.items.*;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Mixin(CrossbowItem.class)
public abstract class CrossbowItemMixin {

    @Inject(method = "getSupportedHeldProjectiles", at = @At("RETURN"), cancellable = true)
    private void allowOffhandCustomAmmo(CallbackInfoReturnable<Predicate<ItemStack>> cir) {
        Predicate<ItemStack> original = cir.getReturnValue();
        cir.setReturnValue(original.or(stack ->
                stack.getItem() instanceof MilkCartonItem ||
                stack.getItem() instanceof SubZeroFlashEmitterItem ||
                stack.getItem() instanceof BrimstoneBoltItem
        ));
    }
}
