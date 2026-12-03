package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Cliente -> servidor: o texto que o jogador escreveu e o idioma do jogo dele (ex: pt_br, en_us, es_es). */
public record DesejoPayload(String texto, String idioma) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeUtf(texto, 262144);
        buf.writeUtf(idioma, 262144);
    }

    public static DesejoPayload decode(FriendlyByteBuf buf) {
        return new DesejoPayload(buf.readUtf(262144), buf.readUtf(262144));
    }
}
