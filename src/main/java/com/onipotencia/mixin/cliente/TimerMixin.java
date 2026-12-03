package com.onipotencia.mixin.cliente;

import com.onipotencia.Relogio;
import net.minecraft.client.Timer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** A velocidade do tempo também no cliente (o jogador anda no mesmo ritmo do mundo, como na versão 1.21.1). */
@Mixin(Timer.class)
public abstract class TimerMixin {
    @Redirect(method = "advanceTime(J)I", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Timer;msPerTick:F", opcode = 180), require = 0)
    private float onipotencia$ritmo(Timer eu) {
        com.onipotencia.Vigia.conferir(); // a cada quadro (ver Vigia): os eventos do cliente também voltam
        return Relogio.msPorTiqueCliente();
    }
}
