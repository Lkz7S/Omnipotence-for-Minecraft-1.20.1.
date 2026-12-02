package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Servidor -> cliente: a tabela da 8ª dimensão. tipos = ids de bloco; pos = lugares desta dimensão.
 * dados = 5 números por representação (aparência, som, colisão, drop, número).
 */
public record RepresentacoesPayload(int[] tipos, int[] dadosTipos, long[] pos, int[] dadosPos) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeVarIntArray(tipos);
        buf.writeVarIntArray(dadosTipos);
        buf.writeLongArray(pos);
        buf.writeVarIntArray(dadosPos);
    }

    public static RepresentacoesPayload decode(FriendlyByteBuf buf) {
        return new RepresentacoesPayload(buf.readVarIntArray(), buf.readVarIntArray(), buf.readLongArray(), buf.readVarIntArray());
    }
}
