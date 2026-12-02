package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;

/** Servidor -> cliente: resposta do Infinito, mostrada dentro da tela de desejos. */
public record RespostaPayload(Component mensagem) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeComponent(mensagem);
    }

    public static RespostaPayload decode(FriendlyByteBuf buf) {
        return new RespostaPayload(buf.readComponent());
    }
}
