package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: o que uma entidade transcendeu (bits de Transcendencia), para o cliente desenhar e agir certo. */
public record TranscendenciaPayload(int entidade, int leis) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(entidade);
        buf.writeInt(leis);
    }

    public static TranscendenciaPayload decode(FriendlyByteBuf buf) {
        return new TranscendenciaPayload(buf.readInt(), buf.readInt());
    }
}
