package com.onipotencia.mixin;

import com.onipotencia.Relogio;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * A velocidade do tempo: o laço do servidor espera 50 ms entre um tique e outro (20 por segundo); aqui a espera passa a
 * ser a do relógio do mod (Relogio), como o "tick rate" da versão 1.21.1.
 */
@Mixin(MinecraftServer.class)
public abstract class MinecraftServerMixin {
    @ModifyConstant(method = "runServer()V", constant = @Constant(longValue = 50L), require = 0)
    private long onipotencia$tique(long ms) {
        return Relogio.msPorTique();
    }
}
