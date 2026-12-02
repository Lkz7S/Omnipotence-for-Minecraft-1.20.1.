package com.onipotencia.client;

import com.onipotencia.Atributos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/**
 * O tamanho das criaturas no desenho (o atributo de escala do mod). Na 1.21.1 o jogo faz isso sozinho com o atributo
 * "scale"; no 1.20.1 o desenho é aumentado ou diminuído aqui, a partir dos pés.
 */
public final class EscalaCliente {
    private EscalaCliente() {}

    private static final Set<LivingEntity> ESCALADAS = Collections.newSetFromMap(new IdentityHashMap<>());

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void antes(RenderLivingEvent.Pre<?, ?> event) {
        LivingEntity e = event.getEntity();
        float s = (float) Atributos.escala(e);
        if (Math.abs(s - 1.0F) < 1.0e-4F) return;
        event.getPoseStack().pushPose();
        event.getPoseStack().scale(s, s, s);
        ESCALADAS.add(e);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void depois(RenderLivingEvent.Post<?, ?> event) {
        if (ESCALADAS.remove(event.getEntity())) event.getPoseStack().popPose();
    }
}
