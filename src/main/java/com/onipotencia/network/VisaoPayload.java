package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: como o lugar era no ponto do círculo da 6ª dimensão onde você está (vazio = presente). */
public record VisaoPayload(long[] pos, int[] ids) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeLongArray(pos);
        buf.writeVarIntArray(ids);
    }

    public static VisaoPayload decode(FriendlyByteBuf buf) {
        return new VisaoPayload(buf.readLongArray(), buf.readVarIntArray());
    }
}
