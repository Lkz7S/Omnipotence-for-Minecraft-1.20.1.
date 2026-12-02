package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: você está (ou não) controlando Azathoth. Controlando, a tela fica preta: ele é cego. */
public record AzathothControlePayload(boolean ativo) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeBoolean(ativo);
    }

    public static AzathothControlePayload decode(FriendlyByteBuf buf) {
        return new AzathothControlePayload(buf.readBoolean());
    }
}
