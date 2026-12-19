package com.inf1nlty.uncannybaubles.mixin.brokenankh;

import com.inf1nlty.uncannybaubles.feature.brokenankh.BrokenAnkhEffect;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityLivingBase.class)
public abstract class EntityLivingBaseMixin {

    @WrapOperation(method = "attackEntityFromHelper", at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityLivingBase;setHealth(F)V"))
    private void protectFromLethalDamage(EntityLivingBase entity, float remainingHealth, Operation<Void> original) {
        if (remainingHealth <= 0.0F && BrokenAnkhEffect.tryProtect(entity)) {
            remainingHealth = 1.0F;
        }
        original.call(entity, remainingHealth);
    }
}
