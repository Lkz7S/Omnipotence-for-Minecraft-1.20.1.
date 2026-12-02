package com.onipotencia;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

/**
 * Atributos que o Minecraft 1.21.1 tem e o 1.20.1 não: tamanho (escala), queda segura, velocidade de quebrar e força do
 * pulo. São registrados pelo mod, dados a todas as criaturas e aplicados aqui, para tudo funcionar igual à versão 1.21.1.
 * (Gravidade, alcance e altura do passo já existem no Forge 1.20.1: ForgeMod.ENTITY_GRAVITY, BLOCK_REACH, ENTITY_REACH e
 * STEP_HEIGHT_ADDITION.)
 */
public final class Atributos {
    private Atributos() {}

    public static final DeferredRegister<Attribute> ATRIBUTOS = DeferredRegister.create(ForgeRegistries.ATTRIBUTES, Onipotencia.MODID);

    /** O tamanho da criatura (1 = normal), como o "scale" da 1.21.1. */
    public static final RegistryObject<Attribute> ESCALA = ATRIBUTOS.register("escala",
            () -> new RangedAttribute("attribute.name.onipotencia.escala", 1.0, 0.0625, 16.0).setSyncable(true));
    /** Quantos blocos pode cair sem se machucar (3 = normal). */
    public static final RegistryObject<Attribute> QUEDA_SEGURA = ATRIBUTOS.register("queda_segura",
            () -> new RangedAttribute("attribute.name.onipotencia.queda_segura", 3.0, -1024.0, 1024.0).setSyncable(true));
    /** Multiplica a velocidade de quebrar blocos (1 = normal). */
    public static final RegistryObject<Attribute> QUEBRA = ATRIBUTOS.register("velocidade_quebra",
            () -> new RangedAttribute("attribute.name.onipotencia.velocidade_quebra", 1.0, 0.0, 1024.0).setSyncable(true));
    /** A força do pulo (0,42 = normal). */
    public static final RegistryObject<Attribute> SALTO = ATRIBUTOS.register("salto",
            () -> new RangedAttribute("attribute.name.onipotencia.salto", 0.42, 0.0, 32.0).setSyncable(true));

    public static final double SALTO_NORMAL = 0.42;

    public static void registrar(IEventBus bus) {
        ATRIBUTOS.register(bus);
        bus.addListener(Atributos::darATodos);
    }

    /** Toda criatura ganha os atributos novos. */
    private static void darATodos(EntityAttributeModificationEvent event) {
        for (EntityType<? extends LivingEntity> t : event.getTypes()) {
            for (RegistryObject<Attribute> a : new RegistryObject[]{ESCALA, QUEDA_SEGURA, QUEBRA, SALTO}) {
                if (!event.has(t, a.get())) event.add(t, a.get());
            }
        }
    }

    /** O identificador de um modificador (a 1.21.1 usa nomes; a 1.20.1 usa UUID: o mesmo nome dá sempre o mesmo UUID). */
    public static UUID id(String nome) {
        return UUID.nameUUIDFromBytes(("onipotencia:" + nome).getBytes(StandardCharsets.UTF_8));
    }

    public static AttributeModifier modificador(UUID id, double valor, AttributeModifier.Operation op) {
        return new AttributeModifier(id, "onipotencia", valor, op);
    }

    public static boolean tem(AttributeInstance a, UUID id) {
        return a != null && a.getModifier(id) != null;
    }

    public static double valor(LivingEntity e, RegistryObject<Attribute> a, double padrao) {
        if (e.getAttributes() == null) return padrao;
        AttributeInstance i = e.getAttribute(a.get());
        return i == null ? padrao : i.getValue();
    }

    public static double escala(Entity e) {
        return e instanceof LivingEntity l ? valor(l, ESCALA, 1.0) : 1.0;
    }

    // =====================================================================
    // Efeitos
    // =====================================================================

    private static final Map<Entity, Double> ESCALA_ANTES = new WeakHashMap<>();

    /** O tamanho muda a caixa de colisão e a altura dos olhos. */
    @SubscribeEvent
    public static void aoMedir(EntityEvent.Size event) {
        Entity e = event.getEntity();
        if (!(e instanceof LivingEntity l)) return;
        double s;
        try {
            s = valor(l, ESCALA, 1.0);
        } catch (RuntimeException ex) {
            return; // ainda sendo criada
        }
        if (Math.abs(s - 1.0) < 1.0e-4) return;
        EntityDimensions d = event.getNewSize();
        event.setNewSize(d.scale((float) s), false);
        event.setNewEyeHeight((float) (event.getNewEyeHeight() * s));
    }

    /** Quando o tamanho muda, a caixa de colisão é refeita (nos dois lados). */
    @SubscribeEvent
    public static void aoTick(LivingEvent.LivingTickEvent event) {
        LivingEntity e = event.getEntity();
        double s = valor(e, ESCALA, 1.0);
        Double antes;
        synchronized (ESCALA_ANTES) {
            antes = ESCALA_ANTES.put(e, s);
        }
        if (antes == null ? Math.abs(s - 1.0) > 1.0e-4 : Math.abs(antes - s) > 1.0e-4) e.refreshDimensions();
    }

    @SubscribeEvent
    public static void aoCair(LivingFallEvent event) {
        double seg = valor(event.getEntity(), QUEDA_SEGURA, 3.0);
        if (seg != 3.0) event.setDistance((float) Math.max(0.0, event.getDistance() - (seg - 3.0)));
    }

    @SubscribeEvent
    public static void aoQuebrar(PlayerEvent.BreakSpeed event) {
        double q = valor(event.getEntity(), QUEBRA, 1.0);
        if (q != 1.0) event.setNewSpeed((float) Math.min(event.getNewSpeed() * q, Float.MAX_VALUE));
    }

    @SubscribeEvent
    public static void aoPular(LivingEvent.LivingJumpEvent event) {
        LivingEntity e = event.getEntity();
        double j = valor(e, SALTO, SALTO_NORMAL);
        if (Math.abs(j - SALTO_NORMAL) < 1.0e-6) return;
        Vec3 v = e.getDeltaMovement();
        double y = j <= 0 ? Math.min(v.y, 0.0) : v.y + (j - SALTO_NORMAL);
        e.setDeltaMovement(v.x, y, v.z);
    }
}
