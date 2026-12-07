package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

/**
 * Cliente -> servidor: uma tela de morte foi aberta por código de outro mod (não pelo jogo), ou continua aberta à força.
 * "quem" é a classe que abriu.
 */
public record TelaDeMortePayload(String quem) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeUtf(quem, 1024);
    }

    public static TelaDeMortePayload decode(FriendlyByteBuf buf) {
        return new TelaDeMortePayload(buf.readUtf(1024));
    }
}
