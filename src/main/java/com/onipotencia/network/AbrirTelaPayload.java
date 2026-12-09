package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: "pode abrir a tela de desejos" (só se o jogador for onipotente). */
public record AbrirTelaPayload() {
    public static final AbrirTelaPayload INSTANCE = new AbrirTelaPayload();

    public void encode(FriendlyByteBuf buf) {
        // vazio
    }

    public static AbrirTelaPayload decode(FriendlyByteBuf buf) {
        return new AbrirTelaPayload();
    }
}
