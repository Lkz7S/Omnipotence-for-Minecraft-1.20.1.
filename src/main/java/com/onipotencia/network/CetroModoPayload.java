package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Cliente -> servidor: a tecla do Cetro foi apertada (troca o jeito de mandar raios). */
public record CetroModoPayload() {
    public static final CetroModoPayload INSTANCE = new CetroModoPayload();

    public void encode(FriendlyByteBuf buf) {
        // vazio
    }

    public static CetroModoPayload decode(FriendlyByteBuf buf) {
        return new CetroModoPayload();
    }
}
