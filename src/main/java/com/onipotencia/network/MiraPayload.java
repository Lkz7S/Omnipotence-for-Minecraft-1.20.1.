package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Cliente -> servidor: o Onipotente mirou e clicou. tipo: 0 meteoro, 1 chuva de meteoros, 2 buraco negro.
 * tamanho: o diâmetro do meteoro (ou o raio do buraco negro); destruicao: o raio da cratera (ou o alcance da gravidade);
 * area: até onde o fogo vai; quantidade: quantos meteoros na chuva.
 */
public record MiraPayload(int tipo, double x, double y, double z, double tamanho, double destruicao, double area, int quantidade) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(tipo);
        buf.writeDouble(x);
        buf.writeDouble(y);
        buf.writeDouble(z);
        buf.writeDouble(tamanho);
        buf.writeDouble(destruicao);
        buf.writeDouble(area);
        buf.writeInt(quantidade);
    }

    public static MiraPayload decode(FriendlyByteBuf buf) {
        return new MiraPayload(buf.readInt(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readInt());
    }
}
