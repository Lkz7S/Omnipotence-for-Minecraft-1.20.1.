package com.onipotencia.mixin;

import com.onipotencia.Onze;
import com.onipotencia.Relogio;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.ticks.LevelTicks;
import org.spongepowered.asm.mixin.injection.Redirect;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;

import com.onipotencia.Camadas;
import com.onipotencia.Versoes;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ProgressListener;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * A 6ª dimensão grava a história: cada bloco que muda (o que era, o que virou, quando).
 * A 11ª duplica o mundo: logo depois que uma dimensão termina de salvar, os arquivos dela são copiados para a versão nova.
 */
@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {
    /** 11ª dimensão: enquanto a existência está pausada, cada dimensão continua congelada. */
    @Inject(method = "tick(Ljava/util/function/BooleanSupplier;)V", at = @At("HEAD"), require = 0)
    private void onipotencia$existencia(BooleanSupplier temTempo, CallbackInfo ci) {
        if (Onze.pausado) Onze.manterPausado((ServerLevel) (Object) this);
    }

    // ---- Tempo parado (o relógio do mod; na 1.21.1 é o "tick rate manager" do jogo) ----

    @Inject(method = "tickNonPassenger(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void onipotencia$entidadeParada(Entity e, CallbackInfo ci) {
        if (Relogio.parada(e, false)) ci.cancel();
    }

    /** Os tiques marcados dos blocos e da água esperam na fila (não se perdem). */
    @SuppressWarnings({"rawtypes", "unchecked"})
    @Redirect(method = "tick(Ljava/util/function/BooleanSupplier;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/ticks/LevelTicks;tick(JILjava/util/function/BiConsumer;)V"), require = 0)
    private void onipotencia$tiquesMarcados(LevelTicks fila, long tempo, int maximo, BiConsumer acao) {
        if (!Relogio.congelado()) fila.tick(tempo, maximo, acao);
    }

    @Inject(method = "tickTime()V", at = @At("HEAD"), cancellable = true, require = 0)
    private void onipotencia$diaParado(CallbackInfo ci) {
        if (Relogio.congelado()) ci.cancel();
    }

    @Inject(method = "tickChunk(Lnet/minecraft/world/level/chunk/LevelChunk;I)V", at = @At("HEAD"), cancellable = true, require = 0)
    private void onipotencia$pedacoParado(LevelChunk pedaco, int tiquesAleatorios, CallbackInfo ci) {
        if (Relogio.congelado()) ci.cancel();
    }

    @Inject(method = "advanceWeatherCycle()V", at = @At("HEAD"), cancellable = true, require = 0)
    private void onipotencia$climaParado(CallbackInfo ci) {
        if (Relogio.congelado()) ci.cancel();
    }

    @Inject(method = "onBlockStateChange(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)V",
            at = @At("HEAD"), require = 0)
    private void onipotencia$historia(BlockPos pos, BlockState velho, BlockState novo, CallbackInfo ci) {
        try {
            ServerLevel eu = (ServerLevel) (Object) this;
            Camadas c = Camadas.seCarregada(eu);
            if (c != null) c.registrar(pos, velho, novo, eu.getGameTime());
        } catch (Throwable ignored) {
            // nunca atrapalhar a troca de bloco
        }
    }

    @Inject(method = "save(Lnet/minecraft/util/ProgressListener;ZZ)V", at = @At("RETURN"), require = 0)
    private void onipotencia$duplicar(ProgressListener progresso, boolean descarregar, boolean pular, CallbackInfo ci) {
        Versoes.aposSalvar((ServerLevel) (Object) this);
    }
}
