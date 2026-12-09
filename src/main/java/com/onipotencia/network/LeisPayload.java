package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: as leis do mundo (o cliente precisa delas para prever a física e não mostrar o que não pode). */
public record LeisPayload(int regras, float gravidade, int modo, double cx, double cy, double cz, double raio, boolean isento, boolean observador, int[] proibidos) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(regras);
        buf.writeFloat(gravidade);
        buf.writeInt(modo);
        buf.writeDouble(cx);
        buf.writeDouble(cy);
        buf.writeDouble(cz);
        buf.writeDouble(raio);
        buf.writeBoolean(isento);
        buf.writeBoolean(observador);
        buf.writeVarIntArray(proibidos);
    }

    public static LeisPayload decode(FriendlyByteBuf buf) {
        return new LeisPayload(buf.readInt(), buf.readFloat(), buf.readInt(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readBoolean(), buf.readBoolean(), buf.readVarIntArray());
    }
}
