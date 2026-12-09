package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Servidor -> cliente: onde Azathoth dorme neste mundo. Para cada um, 13 números: x, y, z, raio, semente, o tique
 * em que nasceu, para onde ele olha, o tique em que começou a acordar (-1 = dormindo) e a velocidade (o cliente anda
 * com ela entre um pacote e outro, sem trancos).
 * Vai para todo mundo no mesmo mundo, a qualquer distância.
 */
public record AzathothPayload(double[] dados) {
    public static final int CAMPOS = 13;

    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(dados.length);
        for (double d : dados) buf.writeDouble(d);
    }

    public static AzathothPayload decode(FriendlyByteBuf buf) {
        int n = buf.readVarInt();
        double[] d = new double[n];
        for (int i = 0; i < n; i++) d[i] = buf.readDouble();
        return new AzathothPayload(d);
    }
}
