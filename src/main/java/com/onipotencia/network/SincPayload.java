package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: poderes que o cliente precisa saber (alcance de ataque, atravessar paredes e destruição). */
public record SincPayload(double alcance, boolean atravessar, double destruicao, boolean telecinese, boolean imensuravel) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeDouble(alcance);
        buf.writeBoolean(atravessar);
        buf.writeDouble(destruicao);
        buf.writeBoolean(telecinese);
        buf.writeBoolean(imensuravel);
    }

    public static SincPayload decode(FriendlyByteBuf buf) {
        return new SincPayload(buf.readDouble(), buf.readBoolean(), buf.readDouble(), buf.readBoolean(), buf.readBoolean());
    }
}
