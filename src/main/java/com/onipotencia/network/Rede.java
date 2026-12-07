package com.onipotencia.network;

import com.onipotencia.AzathothControle;
import com.onipotencia.Desejos;
import com.onipotencia.EstadoOnipotente;
import com.onipotencia.Golpe;
import com.onipotencia.Hiperespaco;
import com.onipotencia.Leis;
import com.onipotencia.Mira;
import com.onipotencia.ModAttachments;
import com.onipotencia.Onipotencia;
import com.onipotencia.Raios;
import com.onipotencia.Telecinese;
import com.onipotencia.Velocidades;
import com.onipotencia.client.ClientHooks;
import com.onipotencia.item.InfinitoItem;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * A rede do mod (Forge 1.20.1: um SimpleChannel). Os pacotes são os mesmos da versão 1.21.1, com os mesmos dados; aqui
 * ficam o registro, quem trata cada um e os jeitos de mandar (para um jogador, para quem vê uma entidade, para uma
 * dimensão, para quem está perto, para o servidor).
 */
public final class Rede {
    private Rede() {}

    private static final String VERSAO = "16";
    public static final SimpleChannel CANAL = NetworkRegistry.newSimpleChannel(new ResourceLocation(Onipotencia.MODID, "rede"),
            () -> VERSAO, VERSAO::equals, VERSAO::equals);
    private static int proximo = 0;

    private static <M> void paraServidor(Class<M> tipo, BiConsumer<M, FriendlyByteBuf> codificar, Function<FriendlyByteBuf, M> ler,
                                         BiConsumer<M, ServerPlayer> tratar) {
        CANAL.messageBuilder(tipo, proximo++, NetworkDirection.PLAY_TO_SERVER).encoder(codificar).decoder(ler)
                .consumerMainThread((m, ctx) -> {
                    ServerPlayer sp = ctx.get().getSender();
                    if (sp != null) tratar.accept(m, sp);
                }).add();
    }

    private static <M> void paraCliente(Class<M> tipo, BiConsumer<M, FriendlyByteBuf> codificar, Function<FriendlyByteBuf, M> ler,
                                        Consumer<M> tratar) {
        CANAL.messageBuilder(tipo, proximo++, NetworkDirection.PLAY_TO_CLIENT).encoder(codificar).decoder(ler)
                .consumerMainThread((m, ctx) -> tratar.accept(m)).add();
    }

    public static void registrar() {
        // ---- Cliente -> servidor ----
        paraServidor(DesejoPayload.class, DesejoPayload::encode, DesejoPayload::decode,
                (p, sp) -> Desejos.processar(sp, p.texto(), p.idioma()));
        paraServidor(PedirTelaPayload.class, PedirTelaPayload::encode, PedirTelaPayload::decode, (p, sp) -> InfinitoItem.tentarAbrir(sp));
        paraServidor(PiscarPayload.class, PiscarPayload::encode, PiscarPayload::decode, (p, sp) -> Velocidades.piscar(sp, p.frente(), p.lado()));
        paraServidor(AcaoCamadaPayload.class, AcaoCamadaPayload::encode, AcaoCamadaPayload::decode, (p, sp) -> Hiperespaco.acao(sp, p));
        paraServidor(MiraPayload.class, MiraPayload::encode, MiraPayload::decode, (p, sp) -> Mira.disparar(sp, p));
        paraServidor(AzathothAcaoPayload.class, AzathothAcaoPayload::encode, AzathothAcaoPayload::decode, (p, sp) -> AzathothControle.acao(sp, p));
        paraServidor(CetroModoPayload.class, CetroModoPayload::encode, CetroModoPayload::decode, (p, sp) -> Raios.trocarModo(sp));
        paraServidor(TelecinesePayload.class, TelecinesePayload::encode, TelecinesePayload::decode, (p, sp) -> Telecinese.clique(sp, p.agachado()));
        paraServidor(GolpePayload.class, GolpePayload::encode, GolpePayload::decode, (p, sp) -> Golpe.golpear(sp));
        paraServidor(AtacarPayload.class, AtacarPayload::encode, AtacarPayload::decode, (p, sp) -> {
            EstadoOnipotente e = ModAttachments.get(sp);
            if (!e.onipotente() || e.alcance() <= 0) return;
            Entity alvo = sp.serverLevel().getEntity(p.entidade());
            if (alvo == null || alvo == sp || !alvo.isAlive()) return;
            if (sp.distanceTo(alvo) > e.alcance() + 8.0) return;
            sp.attack(alvo);
            sp.swing(InteractionHand.MAIN_HAND, true);
        });

        // ---- Servidor -> cliente (só executam no cliente) ----
        paraCliente(TranscendenciaPayload.class, TranscendenciaPayload::encode, TranscendenciaPayload::decode,
                p -> ClientHooks.transcendencia(p.entidade(), p.leis()));
        paraCliente(CoordenadasPayload.class, CoordenadasPayload::encode, CoordenadasPayload::decode,
                p -> com.onipotencia.client.ClienteHiper.coordenadas(p));
        paraCliente(CamadaPayload.class, CamadaPayload::encode, CamadaPayload::decode, p -> com.onipotencia.client.ClienteHiper.camada(p));
        paraCliente(VisaoPayload.class, VisaoPayload::encode, VisaoPayload::decode, p -> com.onipotencia.client.ClienteHiper.visao(p));
        paraCliente(RepresentacoesPayload.class, RepresentacoesPayload::encode, RepresentacoesPayload::decode,
                p -> com.onipotencia.client.ClienteHiper.representacoes(p));
        paraCliente(AzathothPayload.class, AzathothPayload::encode, AzathothPayload::decode, p -> com.onipotencia.client.AzathothCliente.receber(p));
        paraCliente(AzathothGolpesPayload.class, AzathothGolpesPayload::encode, AzathothGolpesPayload::decode,
                p -> com.onipotencia.client.AzathothCliente.receberGolpes(p));
        paraCliente(AzathothControlePayload.class, AzathothControlePayload::encode, AzathothControlePayload::decode,
                p -> com.onipotencia.client.ControleCliente.definir(p.ativo()));
        paraCliente(RaioPayload.class, RaioPayload::encode, RaioPayload::decode, p -> com.onipotencia.client.RaiosCliente.receber(p));
        paraCliente(AxiomasPayload.class, AxiomasPayload::encode, AxiomasPayload::decode, p -> com.onipotencia.client.ClienteHiper.axiomas(p));
        paraCliente(ClienteComandoPayload.class, ClienteComandoPayload::encode, ClienteComandoPayload::decode,
                p -> com.onipotencia.client.TelaObservatorio.receber(p));
        paraCliente(LeisPayload.class, LeisPayload::encode, LeisPayload::decode, Leis::receber);
        paraCliente(AbrirTelaPayload.class, AbrirTelaPayload::encode, AbrirTelaPayload::decode, p -> ClientHooks.abrirTela());
        paraCliente(RelogioPayload.class, RelogioPayload::encode, RelogioPayload::decode, p -> {
            com.onipotencia.Relogio.congeladoCliente = p.congelado();
            com.onipotencia.Relogio.tpsCliente = p.tps();
        });
        paraCliente(RespostaPayload.class, RespostaPayload::encode, RespostaPayload::decode, p -> ClientHooks.receber(p.mensagem()));
        paraCliente(SincPayload.class, SincPayload::encode, SincPayload::decode,
                p -> ClientHooks.sincronizar(p.alcance(), p.atravessar(), p.destruicao(), p.telecinese(), p.imensuravel()));
        paraCliente(HitboxPayload.class, HitboxPayload::encode, HitboxPayload::decode,
                p -> ClientHooks.definirHitbox(p.entidade(), p.multiplicador(), p.altura()));

        // ---- Yog-Sothoth e o Ultimate Abyss ----
        paraServidor(TelaDeMortePayload.class, TelaDeMortePayload::encode, TelaDeMortePayload::decode,
                (p, sp) -> com.onipotencia.MorteContinua.telaForcada(sp, p.quem()));
        paraCliente(AbismoPayload.class, AbismoPayload::encode, AbismoPayload::decode, p -> com.onipotencia.client.AbismoCliente.receber(p));
        paraCliente(ApagadasPayload.class, ApagadasPayload::encode, ApagadasPayload::decode,
                p -> com.onipotencia.client.AbismoCliente.apagadas(p.lista()));
    }

    // =====================================================================
    // Mandar
    // =====================================================================

    public static void sendToPlayer(ServerPlayer p, Object m) {
        CANAL.send(PacketDistributor.PLAYER.with(() -> p), m);
    }

    public static void sendToServer(Object m) {
        CANAL.sendToServer(m);
    }

    public static void sendToPlayersInDimension(ServerLevel nivel, Object m) {
        CANAL.send(PacketDistributor.DIMENSION.with(nivel::dimension), m);
    }

    public static void sendToPlayersTrackingEntityAndSelf(Entity e, Object m) {
        CANAL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> e), m);
    }

    public static void sendToPlayersNear(ServerLevel nivel, ServerPlayer excluido, double x, double y, double z, double raio, Object m) {
        CANAL.send(PacketDistributor.NEAR.with(() -> new PacketDistributor.TargetPoint(excluido, x, y, z, raio, nivel.dimension())), m);
    }

    public static void sendToAllPlayers(Object m) {
        CANAL.send(PacketDistributor.ALL.noArg(), m);
    }
}
