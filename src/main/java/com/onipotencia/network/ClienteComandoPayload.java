package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Servidor -> cliente: um aviso para a tela (abrir o Observatório da 11ª dimensão, a lista de entidades e de versões,
 * se a existência está pausada, recarregar o jogo no hot-swap).
 */
public record ClienteComandoPayload(String acao, String dados) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeUtf(acao, 262144);
        buf.writeUtf(dados, 262144);
    }

    public static ClienteComandoPayload decode(FriendlyByteBuf buf) {
        return new ClienteComandoPayload(buf.readUtf(262144), buf.readUtf(262144));
    }
}
