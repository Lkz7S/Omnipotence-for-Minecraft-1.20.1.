package com.onipotencia.client;

import com.onipotencia.mixin.cliente.PostChainAcesso;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostPass;

/** Efeitos de tela (shaders) do mod: muda um número em todos os passos do efeito. */
public final class Efeitos {
    private Efeitos() {}

    public static void uniforme(PostChain pc, String nome, float valor) {
        if (pc == null) return;
        try {
            for (PostPass passo : ((PostChainAcesso) pc).onipotencia$passos()) passo.getEffect().safeGetUniform(nome).set(valor);
        } catch (RuntimeException ignorado) {
            // um efeito de outro mod ou do jogo: não mexe
        }
    }
}
