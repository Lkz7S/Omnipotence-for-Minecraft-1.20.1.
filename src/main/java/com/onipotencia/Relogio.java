package com.onipotencia;

import com.onipotencia.network.Rede;
import com.onipotencia.network.RelogioPayload;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * O relógio do mundo: parar o tempo e mudar a velocidade dele. O Minecraft 1.21.1 tem isso pronto (o "tick rate manager",
 * o mesmo do comando /tick); no 1.20.1 o mod faz a mesma coisa com mixins (MinecraftServerMixin, ServerLevelMixin,
 * LevelMixin, ClientLevelMixin e TimerMixin) e manda o estado para os jogadores.
 *
 * Congelado: as criaturas (menos os jogadores e o que eles montam), os blocos, a água, o fogo, as plantas, as máquinas e
 * o dia param. Velocidade: quantos tiques por segundo o mundo roda (20 = normal).
 */
public final class Relogio {
    private Relogio() {}

    private static volatile boolean congelado;
    private static volatile float tps = 20.0F;

    /** O que o servidor mandou para este cliente. */
    public static volatile boolean congeladoCliente;
    public static volatile float tpsCliente = 20.0F;

    public static boolean congelado() {
        return congelado;
    }

    public static float tps() {
        return tps;
    }

    public static void congelar(MinecraftServer server, boolean sim) {
        if (congelado == sim) return;
        congelado = sim;
        enviar(server);
    }

    public static void definirTps(MinecraftServer server, float novo) {
        tps = Math.max(1.0F, Math.min(novo, 10000.0F));
        enviar(server);
    }

    /** Milissegundos entre um tique e outro do servidor (o jogo não conta menos de 1 ms). */
    public static long msPorTique() {
        return Math.max(1L, Math.round(1000.0 / tps));
    }

    /** No cliente: milissegundos por tique (o normal são 50). */
    public static float msPorTiqueCliente() {
        return 1000.0F / Math.max(1.0F, tpsCliente);
    }

    /** O que fica parado quando o tempo para: tudo menos os jogadores e o que carrega um jogador. */
    public static boolean parada(Entity e, boolean cliente) {
        if (!(cliente ? congeladoCliente : congelado)) return false;
        if (e instanceof Player) return false;
        if (e.getVehicle() instanceof Player) return false;
        for (Entity p : e.getIndirectPassengers()) if (p instanceof Player) return false;
        return true;
    }

    private static void enviar(MinecraftServer server) {
        if (server == null) return;
        Rede.sendToAllPlayers(new RelogioPayload(congelado, tps));
    }

    @SubscribeEvent
    public static void aoEntrar(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer p) Rede.sendToPlayer(p, new RelogioPayload(congelado, tps));
    }

    @SubscribeEvent
    public static void aoParar(ServerStoppedEvent event) {
        congelado = false;
        tps = 20.0F;
        congeladoCliente = false;
        tpsCliente = 20.0F;
    }
}
