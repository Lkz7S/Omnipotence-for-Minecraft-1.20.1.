package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Servidor -> cliente: o Yog-Sothoth chamou você.
 * RENASCER = a tela de morte fecha e o jogo pede para voltar à vida (o resto acontece quando você volta);
 * CHEGOU = você chegou ao domínio dele (qualquer tela de morte que sobrou fecha).
 */
public record AbismoPayload(byte acao) {
    public static final byte RENASCER = 0;
    public static final byte CHEGOU = 1;

    public void encode(FriendlyByteBuf buf) {
        buf.writeByte(acao);
    }

    public static AbismoPayload decode(FriendlyByteBuf buf) {
        return new AbismoPayload(buf.readByte());
    }
}
