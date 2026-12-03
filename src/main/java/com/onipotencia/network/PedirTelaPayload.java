package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Cliente -> servidor: o jogador apertou a tecla do Infinito. */
public record PedirTelaPayload() {
    public static final PedirTelaPayload INSTANCE = new PedirTelaPayload();

    public void encode(FriendlyByteBuf buf) {
        // vazio
    }

    public static PedirTelaPayload decode(FriendlyByteBuf buf) {
        return new PedirTelaPayload();
    }
}
