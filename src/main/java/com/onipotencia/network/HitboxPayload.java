package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: a hitbox de uma entidade foi multiplicada (1 = normal) e a altura dela (1 = normal). */
public record HitboxPayload(int entidade, float multiplicador, float altura) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(entidade);
        buf.writeFloat(multiplicador);
        buf.writeFloat(altura);
    }

    public static HitboxPayload decode(FriendlyByteBuf buf) {
        return new HitboxPayload(buf.readInt(), buf.readFloat(), buf.readFloat());
    }
}
