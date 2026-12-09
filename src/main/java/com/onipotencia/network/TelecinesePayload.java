package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Cliente -> servidor: clique de atacar com a telecinese ligada (pegar, arremessar ou, agachado, soltar devagar). */
public record TelecinesePayload(boolean agachado) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeBoolean(agachado);
    }

    public static TelecinesePayload decode(FriendlyByteBuf buf) {
        return new TelecinesePayload(buf.readBoolean());
    }
}
