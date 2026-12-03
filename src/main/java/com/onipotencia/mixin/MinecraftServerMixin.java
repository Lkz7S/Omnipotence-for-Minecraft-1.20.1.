package com.onipotencia.mixin;

import com.onipotencia.Fim;
import com.onipotencia.Metapotencia;
import com.onipotencia.Relogio;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

/**
 * A velocidade do tempo: o laço do servidor espera 50 ms entre um tique e outro (20 por segundo); aqui a espera passa a
 * ser a do relógio do mod (Relogio), como o "tick rate" da versão 1.21.1.
 *
 * E o começo de cada tique do servidor, direto (sem passar pelo barramento de eventos do Forge, que o Metapotent
 * Flashfur do Omni-Mobs sequestra): é por aqui que Azathoth alcança o Flashfur.
 */
@Mixin(MinecraftServer.class)
public abstract class MinecraftServerMixin {
    @ModifyConstant(method = "runServer()V", constant = @Constant(longValue = 50L), require = 0)
    private long onipotencia$tique(long ms) {
        // gancho que nenhum "arrancador de @Inject" tira: aqui o vigia devolve os eventos da Onipotência se outro mod tirou
        com.onipotencia.Vigia.conferir();
        return Relogio.msPorTique();
    }

    @Inject(method = "tickServer(Ljava/util/function/BooleanSupplier;)V", at = @At("HEAD"), require = 0)
    private void onipotencia$comecoDoTique(BooleanSupplier temTempo, CallbackInfo ci) {
        Fim.comecoDoTique((MinecraftServer) (Object) this);
        Metapotencia.tick((MinecraftServer) (Object) this);
    }
}
