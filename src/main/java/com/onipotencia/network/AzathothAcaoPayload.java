package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Cliente -> servidor: o que o Onipotente quer que Azathoth faça.
 * acao: 0 controlar/soltar (tecla), 1 mover (frente, lado, subir de -1 a 1; correr), 2 devorar ao acaso, 3 acordar, 4 soltar.
 */
public record AzathothAcaoPayload(int acao, float frente, float lado, float subir, boolean correr) {

    public static AzathothAcaoPayload so(int acao) {
        return new AzathothAcaoPayload(acao, 0, 0, 0, false);
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(acao);
        buf.writeFloat(frente);
        buf.writeFloat(lado);
        buf.writeFloat(subir);
        buf.writeBoolean(correr);
    }

    public static AzathothAcaoPayload decode(FriendlyByteBuf buf) {
        return new AzathothAcaoPayload(buf.readInt(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readBoolean());
    }
}
