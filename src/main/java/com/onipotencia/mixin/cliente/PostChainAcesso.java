package com.onipotencia.mixin.cliente;

import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostPass;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

/** Os passos de um efeito de tela (para mudar os números dos shaders do mod; a 1.21.1 tem PostChain#setUniform). */
@Mixin(PostChain.class)
public interface PostChainAcesso {
    @Accessor("passes")
    List<PostPass> onipotencia$passos();
}
