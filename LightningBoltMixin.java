package com.example.nolightningfire.mixin;

import net.minecraft.world.entity.LightningBolt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightningBolt.class)
public abstract class LightningBoltMixin {
    // spawnFire is the only place a vanilla lightning bolt creates fire blocks.
    @Inject(method = "spawnFire", at = @At("HEAD"), cancellable = true)
    private void nolightningfire$preventFire(int extraIgnitions, CallbackInfo ci) {
        ci.cancel();
    }
}
