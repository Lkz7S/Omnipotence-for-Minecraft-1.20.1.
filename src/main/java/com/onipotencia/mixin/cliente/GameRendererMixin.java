package com.onipotencia.mixin.cliente;

import com.onipotencia.client.Cameras;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 0ª dimensão: o mundo não é desenhado (não há espaço; a tela fica preta com um pixel, desenhado por Cameras).
 * 1ª e 2ª: projeção sem perspectiva (ortográfica), de lado ou de cima.
 * Azathoth: o alcance da câmera cresce enquanto ele existe.
 */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(method = "renderLevel", at = @At("HEAD"), cancellable = true, require = 0)
    private void onipotencia$ponto(CallbackInfo ci) {
        if (Cameras.ponto() || com.onipotencia.client.ControleCliente.cego()) ci.cancel(); // um ponto, ou cego (controlando Azathoth): nada a desenhar
    }

    /** Azathoth: a câmera enxerga longe o bastante para desenhar ele inteiro no lugar de verdade. */
    @Inject(method = "getDepthFar()F", at = @At("RETURN"), cancellable = true, require = 0)
    private void onipotencia$longe(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(Math.max(cir.getReturnValue(), com.onipotencia.client.AzathothCliente.longeNecessario()));
    }

    @Inject(method = "getProjectionMatrix(D)Lorg/joml/Matrix4f;", at = @At("RETURN"), cancellable = true, require = 0)
    private void onipotencia$ortografica(double fov, CallbackInfoReturnable<Matrix4f> cir) {
        // a 1ª e a 2ª dimensões sem perspectiva; e o alcance da câmera até onde Azathoth precisa
        cir.setReturnValue(com.onipotencia.client.AzathothCliente.estender(Cameras.projecao(cir.getReturnValue())));
    }
}
