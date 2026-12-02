package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Cliente -> servidor: o Onipotente clicou (botão de atacar) com a destruição ligada. */
public record GolpePayload() {
    public static final GolpePayload INSTANCE = new GolpePayload();

    public void encode(FriendlyByteBuf buf) {
        // vazio
    }

    public static GolpePayload decode(FriendlyByteBuf buf) {
        return new GolpePayload();
    }
}
