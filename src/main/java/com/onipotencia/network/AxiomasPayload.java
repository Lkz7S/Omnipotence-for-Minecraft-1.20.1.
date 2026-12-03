package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: os axiomas da 10ª dimensão (leis físicas, sentido da gravidade, o que não existe). */
public record AxiomasPayload(int bits, int sentido, String naoExistem) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(bits);
        buf.writeInt(sentido);
        buf.writeUtf(naoExistem, 262144);
    }

    public static AxiomasPayload decode(FriendlyByteBuf buf) {
        return new AxiomasPayload(buf.readInt(), buf.readInt(), buf.readUtf(262144));
    }
}
