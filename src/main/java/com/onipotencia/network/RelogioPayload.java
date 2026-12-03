package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: o tempo está parado? Quantos tiques por segundo? */
public record RelogioPayload(boolean congelado, float tps) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeBoolean(congelado);
        buf.writeFloat(tps);
    }

    public static RelogioPayload decode(FriendlyByteBuf buf) {
        return new RelogioPayload(buf.readBoolean(), buf.readFloat());
    }
}
