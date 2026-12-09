package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Servidor -> cliente: raios do Cetro para desenhar. Para cada raio, 9 números:
 * de onde (x, y, z), para onde (x, y, z), a semente (o mesmo raio em todos os clientes), o estilo e a espessura.
 * Estilos: 0 do céu ao chão (clarão e trovão), 1 arco entre dois pontos (corrente), 2 descarga saindo do cetro.
 */
public record RaioPayload(double[] dados) {
    public static final int CAMPOS = 9;
    public static final int CEU = 0, ARCO = 1, DESCARGA = 2;

    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(dados.length);
        for (double d : dados) buf.writeDouble(d);
    }

    public static RaioPayload decode(FriendlyByteBuf buf) {
        int n = buf.readVarInt();
        double[] d = new double[n];
        for (int i = 0; i < n; i++) d[i] = buf.readDouble();
        return new RaioPayload(d);
    }
}
