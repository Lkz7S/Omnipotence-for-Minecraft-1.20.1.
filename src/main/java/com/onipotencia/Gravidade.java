package com.onipotencia;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.UUID;

/**
 * A gravidade das leis do mundo e dos axiomas da 10ª dimensão. Na 1.21.1 o mod muda Entity#getGravity, que vale para
 * tudo; o Minecraft 1.20.1 não tem esse método. Aqui:
 * - criaturas e jogadores: o atributo de gravidade do Forge (ENTITY_GRAVITY) ganha um modificador com a gravidade nova
 *   (o jogo manda para o cliente, que prevê o movimento do jogador);
 * - itens, bolinhas de experiência, blocos caindo, flechas, barcos...: a diferença é somada na velocidade a cada tique.
 */
public final class Gravidade {
    private Gravidade() {}

    private static final UUID ID = Atributos.id("gravidade");

    private static boolean axioma(Entity e) {
        if (Axiomas.sentido == Axiomas.BAIXO) return false;
        if (Mundos.ehDez(e.level())) return true;
        Coordenadas c = Hiperespaco.de(e);
        return c != null && c.dez;
    }

    private static boolean leis() {
        return Leis.gravidade != 1.0F || Leis.modo != Leis.GRAV_NORMAL;
    }

    /** A gravidade que a entidade deve sentir, partindo da gravidade normal dela (g). */
    public static double desejada(Entity e, double g) {
        boolean leis = leis(), ax = axioma(e);
        if (leis) g = Leis.gravidade(e, g);
        if (ax) g = Axiomas.gravidade(e, g);
        return g;
    }

    private static boolean ativa(Entity e) {
        return leis() || axioma(e);
    }

    /** O valor do atributo sem o modificador do mod. */
    private static double semONosso(AttributeInstance a) {
        double base = a.getBaseValue();
        for (AttributeModifier m : a.getModifiers(AttributeModifier.Operation.ADDITION)) if (!m.getId().equals(ID)) base += m.getAmount();
        double v = base;
        for (AttributeModifier m : a.getModifiers(AttributeModifier.Operation.MULTIPLY_BASE)) if (!m.getId().equals(ID)) v += base * m.getAmount();
        for (AttributeModifier m : a.getModifiers(AttributeModifier.Operation.MULTIPLY_TOTAL)) if (!m.getId().equals(ID)) v *= 1.0 + m.getAmount();
        return a.getAttribute().sanitizeValue(v);
    }

    @SubscribeEvent
    public static void aoTickCriatura(LivingEvent.LivingTickEvent event) {
        LivingEntity e = event.getEntity();
        if (e.level().isClientSide()) return;
        AttributeInstance a = e.getAttribute(ForgeMod.ENTITY_GRAVITY.get());
        if (a == null) return;
        AttributeModifier atual = a.getModifier(ID);
        if (!ativa(e)) {
            if (atual != null) a.removeModifier(ID);
            return;
        }
        double g0 = semONosso(a);
        if (Math.abs(g0) < 1.0e-9) return;
        double fator = desejada(e, g0) / g0 - 1.0;
        if (atual != null && Math.abs(atual.getAmount() - fator) < 1.0e-9) return;
        if (atual != null) a.removeModifier(ID);
        a.addTransientModifier(new AttributeModifier(ID, "onipotencia gravidade", fator, AttributeModifier.Operation.MULTIPLY_TOTAL));
    }

    /** A gravidade de cada coisa que não é criatura, no Minecraft 1.20.1 (0 = não cai). */
    private static double normal(Entity e) {
        if (e instanceof ItemEntity || e instanceof FallingBlockEntity || e instanceof PrimedTnt || e instanceof Boat
                || e instanceof AbstractMinecart) return 0.04;
        if (e instanceof ExperienceOrb || e instanceof ThrowableProjectile) return 0.03;
        if (e instanceof AbstractArrow) return 0.05;
        return 0.0;
    }

    @SubscribeEvent
    public static void aoTickServidor(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        boolean leis = leis();
        if (!leis && Axiomas.sentido == Axiomas.BAIXO) return;
        for (ServerLevel nivel : event.getServer().getAllLevels()) {
            for (Entity e : nivel.getAllEntities()) {
                if (e instanceof LivingEntity || e.isNoGravity() || e.onGround()) continue;
                double g = normal(e);
                if (g == 0.0 || !ativa(e)) continue;
                double d = g - desejada(e, g);
                if (Math.abs(d) < 1.0e-9) continue;
                Vec3 v = e.getDeltaMovement();
                e.setDeltaMovement(v.x, v.y + d, v.z);
                e.hasImpulse = true;
            }
        }
    }
}
