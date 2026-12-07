package com.onipotencia;

import com.onipotencia.entity.BuracoNegro;
import com.onipotencia.entity.Corpo;
import com.onipotencia.entity.Estrela;
import com.onipotencia.entity.Meteoro;
import com.onipotencia.entity.Tsunami;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTIDADES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Onipotencia.MODID);

    /** Clone / corpo extra do Onipotente (não pode ser invocado por comando: só pelo Infinito). */
    public static final RegistryObject<EntityType<Corpo>> CLONE = ENTIDADES.register("clone",
            () -> EntityType.Builder.<Corpo>of(Corpo::new, MobCategory.MISC)
                    .sized(0.6F, 1.8F)
                    .fireImmune()
                    .noSummon()
                    .clientTrackingRange(10)
                    .build("clone"));

    /** Buraco negro (horizonte de eventos, singularidade, disco de acreção). */
    public static final RegistryObject<EntityType<BuracoNegro>> BURACO_NEGRO = ENTIDADES.register("buraco_negro",
            () -> EntityType.Builder.<BuracoNegro>of(BuracoNegro::new, MobCategory.MISC)
                    .sized(1.0F, 1.0F)
                    .fireImmune()
                    .noSummon()
                    .clientTrackingRange(24)
                    .updateInterval(20)
                    .build("buraco_negro"));

    /** Meteoro caindo do céu. */
    public static final RegistryObject<EntityType<Meteoro>> METEORO = ENTIDADES.register("meteoro",
            () -> EntityType.Builder.<Meteoro>of(Meteoro::new, MobCategory.MISC)
                    .sized(1.0F, 1.0F)
                    .fireImmune()
                    .noSummon()
                    .clientTrackingRange(20)
                    .updateInterval(1)
                    .build("meteoro"));

    /** Onda do tsunami. */
    public static final RegistryObject<EntityType<Tsunami>> TSUNAMI = ENTIDADES.register("tsunami",
            () -> EntityType.Builder.<Tsunami>of(Tsunami::new, MobCategory.MISC)
                    .sized(1.0F, 1.0F)
                    .fireImmune()
                    .noSummon()
                    .clientTrackingRange(16)
                    .updateInterval(1)
                    .build("tsunami"));

    /** Estrela (e a supernova). */
    public static final RegistryObject<EntityType<Estrela>> ESTRELA = ENTIDADES.register("estrela",
            () -> EntityType.Builder.<Estrela>of(Estrela::new, MobCategory.MISC)
                    .sized(1.0F, 1.0F)
                    .fireImmune()
                    .noSummon()
                    .clientTrackingRange(32)
                    .updateInterval(20)
                    .build("estrela"));

    /** O coração de Azathoth: a caixa de colisão pequena no centro dele (o desenho dele inteiro é do cliente). */
    public static final RegistryObject<EntityType<com.onipotencia.entity.AzathothCoracao>> AZATHOTH =
            ENTIDADES.register("azathoth", () -> EntityType.Builder.<com.onipotencia.entity.AzathothCoracao>of(
                            com.onipotencia.entity.AzathothCoracao::new, MobCategory.MISC)
                    .sized(com.onipotencia.entity.AzathothCoracao.LARGURA, com.onipotencia.entity.AzathothCoracao.ALTURA)
                    .fireImmune()
                    .noSummon()
                    .clientTrackingRange(32)
                    .updateInterval(1)
                    .build("azathoth"));

    /** O Filho de Azathoth (maior que uma casa; ataca tudo, menos o Onipotente). */
    public static final RegistryObject<EntityType<com.onipotencia.entity.FilhoAzathoth>> FILHO =
            ENTIDADES.register("filho_azathoth", () -> EntityType.Builder.<com.onipotencia.entity.FilhoAzathoth>of(
                            com.onipotencia.entity.FilhoAzathoth::new, MobCategory.MONSTER)
                    .sized(com.onipotencia.entity.FilhoAzathoth.LARGURA, com.onipotencia.entity.FilhoAzathoth.ALTURA)
                    .fireImmune()
                    .clientTrackingRange(12)
                    .build("filho_azathoth"));

    /** O Herobrine Cósmico (chefe de 87 octilhões de vida, com a skin de galáxia em 3D). */
    public static final RegistryObject<EntityType<com.onipotencia.entity.HerobrineCosmico>> HEROBRINE =
            ENTIDADES.register("herobrine_cosmico", () -> EntityType.Builder.<com.onipotencia.entity.HerobrineCosmico>of(
                            com.onipotencia.entity.HerobrineCosmico::new, MobCategory.MONSTER)
                    .sized(com.onipotencia.entity.HerobrineCosmico.LARGURA, com.onipotencia.entity.HerobrineCosmico.ALTURA)
                    .fireImmune()
                    .clientTrackingRange(16)
                    .updateInterval(1)
                    .build("herobrine_cosmico"));

    /** O Warden Cósmico (chefe de 55 octilhões de vida, uns 140 blocos de altura). */
    public static final RegistryObject<EntityType<com.onipotencia.entity.WardenCosmico>> WARDEN =
            ENTIDADES.register("warden_cosmico", () -> EntityType.Builder.<com.onipotencia.entity.WardenCosmico>of(
                            com.onipotencia.entity.WardenCosmico::new, MobCategory.MONSTER)
                    .sized(com.onipotencia.entity.WardenCosmico.LARGURA, com.onipotencia.entity.WardenCosmico.ALTURA)
                    .fireImmune()
                    .clientTrackingRange(32)
                    .updateInterval(2)
                    .build("warden_cosmico"));

    /** O que os chefes cósmicos põem no mundo para ser visto (meteoros, buraco negro, feixes, ondas...). */
    public static final RegistryObject<EntityType<com.onipotencia.entity.EfeitoCosmico>> EFEITO_COSMICO =
            ENTIDADES.register("efeito_cosmico", () -> EntityType.Builder.<com.onipotencia.entity.EfeitoCosmico>of(
                            com.onipotencia.entity.EfeitoCosmico::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .fireImmune()
                    .noSave()
                    .noSummon()
                    .clientTrackingRange(24)
                    .updateInterval(1)
                    .build("efeito_cosmico"));

    public static void atributos(EntityAttributeCreationEvent event) {
        event.put(HEROBRINE.get(), com.onipotencia.entity.HerobrineCosmico.atributos().build());
        event.put(WARDEN.get(), com.onipotencia.entity.WardenCosmico.atributos().build());
        event.put(CLONE.get(), Corpo.atributos().build());
        event.put(FILHO.get(), com.onipotencia.entity.FilhoAzathoth.atributos().build());
    }

    private ModEntities() {}
}
