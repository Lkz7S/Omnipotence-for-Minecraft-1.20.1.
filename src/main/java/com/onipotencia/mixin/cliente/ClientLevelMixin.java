package com.onipotencia.mixin.cliente;

import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.world.entity.Entity;
import com.onipotencia.client.Atmosfera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** O céu e as nuvens tomam a cor da dimensão em que você está (como o céu do End ou a névoa do Nether). */
@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {
    @Inject(method = "getSkyColor(Lnet/minecraft/world/phys/Vec3;F)Lnet/minecraft/world/phys/Vec3;", at = @At("RETURN"), cancellable = true, require = 0)
    private void onipotencia$ceu(Vec3 pos, float pt, CallbackInfoReturnable<Vec3> cir) {
        cir.setReturnValue(Atmosfera.ceu(cir.getReturnValue(), 0.75F));
    }

    @Inject(method = "getCloudColor(F)Lnet/minecraft/world/phys/Vec3;", at = @At("RETURN"), cancellable = true, require = 0)
    private void onipotencia$nuvens(float pt, CallbackInfoReturnable<Vec3> cir) {
        cir.setReturnValue(Atmosfera.ceu(cir.getReturnValue(), 0.5F));
    }

    /** Tempo parado: as criaturas param também no cliente (menos os jogadores). */
    @Inject(method = "tickNonPassenger(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void onipotencia$parada(Entity e, CallbackInfo ci) {
        if (com.onipotencia.Relogio.parada(e, true)) ci.cancel();
    }
}
