package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Cliente -> servidor: quebrar, colocar ou colapsar um bloco na camada da realidade onde você está
 * (noutra fatia, profundidade ou na superposição da 9ª dimensão).
 */
public record AcaoCamadaPayload(int acao, long pos, int face, boolean principal, int estado) {
    public static final int QUEBRAR = 0, COLOCAR = 1, COLAPSAR = 2;

    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(acao);
        buf.writeLong(pos);
        buf.writeInt(face);
        buf.writeBoolean(principal);
        buf.writeInt(estado);
    }

    public static AcaoCamadaPayload decode(FriendlyByteBuf buf) {
        return new AcaoCamadaPayload(buf.readInt(), buf.readLong(), buf.readInt(), buf.readBoolean(), buf.readInt());
    }
}
