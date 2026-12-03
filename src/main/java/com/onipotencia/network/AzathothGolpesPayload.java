package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Servidor -> cliente: tentáculos que saíram de Azathoth atrás de comida. Para cada um, 5 números:
 * o ponto (x, y, z), o raio da mordida e o tique em que ele chega lá.
 */
public record AzathothGolpesPayload(double[] dados) {
    public static final int CAMPOS = 5;

    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(dados.length);
        for (double d : dados) buf.writeDouble(d);
    }

    public static AzathothGolpesPayload decode(FriendlyByteBuf buf) {
        int n = buf.readVarInt();
        double[] d = new double[n];
        for (int i = 0; i < n; i++) d[i] = buf.readDouble();
        return new AzathothGolpesPayload(d);
    }
}
