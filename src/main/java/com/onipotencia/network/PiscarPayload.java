package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Cliente -> servidor: com velocidade imensurável, apertou W/A/S/D (frente e lado: -1, 0 ou 1). */
public record PiscarPayload(int frente, int lado) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(frente);
        buf.writeInt(lado);
    }

    public static PiscarPayload decode(FriendlyByteBuf buf) {
        return new PiscarPayload(buf.readInt(), buf.readInt());
    }
}
