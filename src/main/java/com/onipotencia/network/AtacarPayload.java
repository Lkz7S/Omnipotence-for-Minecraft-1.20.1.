package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Cliente -> servidor: o Onipotente bateu numa criatura longe demais para o alcance normal. */
public record AtacarPayload(int entidade) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(entidade);
    }

    public static AtacarPayload decode(FriendlyByteBuf buf) {
        return new AtacarPayload(buf.readInt());
    }
}
