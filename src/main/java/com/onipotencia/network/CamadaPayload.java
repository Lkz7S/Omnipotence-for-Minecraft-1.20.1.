package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Servidor -> cliente: blocos de uma camada (fatia de 4D/5D ou profundidade de 7D) desta dimensão.
 * ids = estado de bloco (-1 = o lugar volta a ser igual ao mundo de sempre). substituir = é a camada inteira.
 */
public record CamadaPayload(long chave, boolean ativa, boolean substituir, long[] pos, int[] ids) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeLong(chave);
        buf.writeBoolean(ativa);
        buf.writeBoolean(substituir);
        buf.writeLongArray(pos);
        buf.writeVarIntArray(ids);
    }

    public static CamadaPayload decode(FriendlyByteBuf buf) {
        return new CamadaPayload(buf.readLong(), buf.readBoolean(), buf.readBoolean(), buf.readLongArray(), buf.readVarIntArray());
    }
}
