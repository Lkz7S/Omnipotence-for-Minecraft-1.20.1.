package com.onipotencia.client;

import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.common.MinecraftForge;

/**
 * Esconder um pedaço da tela (corações, mira...) sem deixar o "Pre" sem o "Post".
 *
 * O Forge, quando um RenderGuiOverlayEvent.Pre é cancelado, não manda o Post daquele pedaço. O pig2mod (Pig2) conta os Pre
 * e os Post; quando sobram mais de 10 Pre sem Post, ele acha que "um mod ruim está falhando" e desliga TODOS os eventos dos
 * outros mods no Forge (a tecla I, o dano das armas, tudo da Onipotência). Os corações viram o ESTADO quando você é
 * inclassificável (o "transcender tudo"), e isso cancelava o Pre a cada quadro.
 *
 * Aqui o pedaço é cancelado e o Post é mandado mesmo assim (o nosso desenho fez o papel dele), então as contas fecham.
 */
public final class Hud {
    private Hud() {}

    public static void esconder(RenderGuiOverlayEvent.Pre event) {
        event.setCanceled(true);
        try {
            MinecraftForge.EVENT_BUS.post(new RenderGuiOverlayEvent.Post(event.getWindow(), event.getGuiGraphics(),
                    event.getPartialTick(), event.getOverlay()));
        } catch (Throwable ignored) {
            // nunca derrubar o desenho da tela por causa disto
        }
    }
}
