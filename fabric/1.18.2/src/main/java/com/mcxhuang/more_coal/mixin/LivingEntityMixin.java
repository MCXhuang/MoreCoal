package com.mcxhuang.more_coal.mixin;

import com.mcxhuang.more_coal.events.TorchFireHandler;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "hurt", at = @At("RETURN"))
    private void moreCoal$afterHurt(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ()) {
            TorchFireHandler.onHurt((LivingEntity) (Object) this, source);
        }
    }

    @Inject(method = "die", at = @At("HEAD"))
    private void moreCoal$beforeDeath(DamageSource source, CallbackInfo ci) {
        TorchFireHandler.onDeath((LivingEntity) (Object) this, source);
    }
}
