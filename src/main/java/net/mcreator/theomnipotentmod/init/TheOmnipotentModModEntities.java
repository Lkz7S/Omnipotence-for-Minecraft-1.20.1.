package net.mcreator.theomnipotentmod.init;

import net.mcreator.theomnipotentmod.entity.DummyEntity;
import net.mcreator.theomnipotentmod.entity.ErrorEntity;
import net.mcreator.theomnipotentmod.entity.GodOfStoryEntity;
import net.mcreator.theomnipotentmod.entity.Hacker3Entity;
import net.mcreator.theomnipotentmod.entity.HerobrineEntity;
import net.mcreator.theomnipotentmod.entity.IAmThatIAmEntity;
import net.mcreator.theomnipotentmod.entity.OmnipotentKingEntity;
import net.mcreator.theomnipotentmod.entity.OmnipotentQueenEntity;
import net.mcreator.theomnipotentmod.entity.PatoEntity;
import net.mcreator.theomnipotentmod.entity.PatoUpgradeFormEntity;
import net.mcreator.theomnipotentmod.entity.PlayerEntity;
import net.mcreator.theomnipotentmod.entity.StairwayToHeavenEntity;
import net.mcreator.theomnipotentmod.entity.StairwayToHeavenFinalFormEntity;
import net.mcreator.theomnipotentmod.entity.TheBoundlessGodEntity;
import net.mcreator.theomnipotentmod.entity.TheCreatorEntity;
import net.mcreator.theomnipotentmod.entity.TheDestroyerEntity;
import net.mcreator.theomnipotentmod.entity.TheGodBossEntity;
import net.mcreator.theomnipotentmod.entity.TheOmnipotentKingEntity;
import net.mcreator.theomnipotentmod.entity.TheStrongestEntity;
import net.mcreator.theomnipotentmod.entity.TheTerminusEntity;
import net.mcreator.theomnipotentmod.entity.TranscendentBowEntity;
import net.mcreator.theomnipotentmod.entity.TranscendentGodEntity;
import net.mcreator.theomnipotentmod.entity.TranscendentTridentEntity;
import net.mcreator.theomnipotentmod.entity.XtrotostEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class TheOmnipotentModModEntities {
    public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ENTITY_TYPES, (String)"the_omnipotent_mod");
    public static final RegistryObject<EntityType<TheStrongestEntity>> THE_STRONGEST = TheOmnipotentModModEntities.register("the_strongest", EntityType.Builder.<TheStrongestEntity>of(TheStrongestEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(999).setUpdateInterval(3).setCustomClientFactory(TheStrongestEntity::new).sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<TheBoundlessGodEntity>> THE_BOUNDLESS_GOD = TheOmnipotentModModEntities.register("the_boundless_god", EntityType.Builder.<TheBoundlessGodEntity>of(TheBoundlessGodEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(999).setUpdateInterval(3).setCustomClientFactory(TheBoundlessGodEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<TheGodBossEntity>> THE_GOD_BOSS = TheOmnipotentModModEntities.register("the_god_boss", EntityType.Builder.<TheGodBossEntity>of(TheGodBossEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(9999).setUpdateInterval(3).setCustomClientFactory(TheGodBossEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<HerobrineEntity>> HEROBRINE = TheOmnipotentModModEntities.register("herobrine", EntityType.Builder.<HerobrineEntity>of(HerobrineEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(9999).setUpdateInterval(3).setCustomClientFactory(HerobrineEntity::new).sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<TheOmnipotentKingEntity>> THE_OMNIPOTENT_GOD = TheOmnipotentModModEntities.register("the_omnipotent_god", EntityType.Builder.<TheOmnipotentKingEntity>of(TheOmnipotentKingEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(TheOmnipotentKingEntity::new).fireImmune().sized(0.0f, 0.0f));
    public static final RegistryObject<EntityType<TheCreatorEntity>> THE_CREATOR = TheOmnipotentModModEntities.register("the_creator", EntityType.Builder.<TheCreatorEntity>of(TheCreatorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(TheCreatorEntity::new).fireImmune().sized(0.0f, 0.0f));
    public static final RegistryObject<EntityType<TranscendentBowEntity>> TRANSCENDENT_BOW = TheOmnipotentModModEntities.register("projectile_transcendent_bow", EntityType.Builder.<TranscendentBowEntity>of(TranscendentBowEntity::new, MobCategory.MISC).setCustomClientFactory(TranscendentBowEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
    public static final RegistryObject<EntityType<TheDestroyerEntity>> THE_DESTROYER = TheOmnipotentModModEntities.register("the_destroyer", EntityType.Builder.<TheDestroyerEntity>of(TheDestroyerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(TheDestroyerEntity::new).sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<TranscendentTridentEntity>> TRANSCENDENT_TRIDENT = TheOmnipotentModModEntities.register("projectile_transcendent_trident", EntityType.Builder.<TranscendentTridentEntity>of(TranscendentTridentEntity::new, MobCategory.MISC).setCustomClientFactory(TranscendentTridentEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
    public static final RegistryObject<EntityType<OmnipotentKingEntity>> OMNIPOTENT_KING = TheOmnipotentModModEntities.register("omnipotent_king", EntityType.Builder.<OmnipotentKingEntity>of(OmnipotentKingEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(OmnipotentKingEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<TranscendentGodEntity>> TRANSCENDENT_GOD = TheOmnipotentModModEntities.register("transcendent_god", EntityType.Builder.<TranscendentGodEntity>of(TranscendentGodEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(TranscendentGodEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<IAmThatIAmEntity>> I_AM_THAT_I_AM = TheOmnipotentModModEntities.register("i_am_that_i_am", EntityType.Builder.<IAmThatIAmEntity>of(IAmThatIAmEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(IAmThatIAmEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<PlayerEntity>> PLAYER = TheOmnipotentModModEntities.register("player", EntityType.Builder.<PlayerEntity>of(PlayerEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(PlayerEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<ErrorEntity>> ERROR = TheOmnipotentModModEntities.register("error", EntityType.Builder.<ErrorEntity>of(ErrorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(ErrorEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<OmnipotentQueenEntity>> OMNIPOTENT_QUEEN = TheOmnipotentModModEntities.register("omnipotent_queen", EntityType.Builder.<OmnipotentQueenEntity>of(OmnipotentQueenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(OmnipotentQueenEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<PatoEntity>> PATO = TheOmnipotentModModEntities.register("pato", EntityType.Builder.<PatoEntity>of(PatoEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(PatoEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<GodOfStoryEntity>> GOD_OF_STORY = TheOmnipotentModModEntities.register("god_of_story", EntityType.Builder.<GodOfStoryEntity>of(GodOfStoryEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GodOfStoryEntity::new).fireImmune().sized(0.6f, 1.0f));
    public static final RegistryObject<EntityType<Hacker3Entity>> HACKER_324 = TheOmnipotentModModEntities.register("hacker_324", EntityType.Builder.<Hacker3Entity>of(Hacker3Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(Hacker3Entity::new).fireImmune().sized(0.0f, 0.0f));
    public static final RegistryObject<EntityType<XtrotostEntity>> XTROTOST = TheOmnipotentModModEntities.register("xtrotost", EntityType.Builder.<XtrotostEntity>of(XtrotostEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(XtrotostEntity::new).fireImmune().sized(0.6f, 1.0f));
    public static final RegistryObject<EntityType<StairwayToHeavenEntity>> STAIRWAY_TO_HEAVEN = TheOmnipotentModModEntities.register("stairway_to_heaven", EntityType.Builder.<StairwayToHeavenEntity>of(StairwayToHeavenEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(StairwayToHeavenEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<StairwayToHeavenFinalFormEntity>> STAIRWAY_TO_HEAVEN_FINAL_FORM = TheOmnipotentModModEntities.register("stairway_to_heaven_final_form", EntityType.Builder.<StairwayToHeavenFinalFormEntity>of(StairwayToHeavenFinalFormEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(StairwayToHeavenFinalFormEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<PatoUpgradeFormEntity>> PATO_UPGRADE_FORM = TheOmnipotentModModEntities.register("pato_upgrade_form", EntityType.Builder.<PatoUpgradeFormEntity>of(PatoUpgradeFormEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(PatoUpgradeFormEntity::new).fireImmune().sized(0.6f, 1.8f));
    public static final RegistryObject<EntityType<TheTerminusEntity>> THE_TERMINUS = TheOmnipotentModModEntities.register("the_terminus", EntityType.Builder.<TheTerminusEntity>of(TheTerminusEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(10000).setUpdateInterval(3).setCustomClientFactory(TheTerminusEntity::new).fireImmune().sized(0.6f, 1.95f));
    public static final RegistryObject<EntityType<DummyEntity>> DUMMY = TheOmnipotentModModEntities.register("dummy", EntityType.Builder.<DummyEntity>of(DummyEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DummyEntity::new).fireImmune().sized(0.6f, 1.8f));

    private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
        return REGISTRY.register(registryname, () -> entityTypeBuilder.build(registryname));
    }

    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            TheStrongestEntity.init();
            TheBoundlessGodEntity.init();
            TheGodBossEntity.init();
            HerobrineEntity.init();
            TheOmnipotentKingEntity.init();
            TheCreatorEntity.init();
            TheDestroyerEntity.init();
            OmnipotentKingEntity.init();
            TranscendentGodEntity.init();
            IAmThatIAmEntity.init();
            PlayerEntity.init();
            ErrorEntity.init();
            OmnipotentQueenEntity.init();
            PatoEntity.init();
            GodOfStoryEntity.init();
            Hacker3Entity.init();
            XtrotostEntity.init();
            StairwayToHeavenEntity.init();
            StairwayToHeavenFinalFormEntity.init();
            PatoUpgradeFormEntity.init();
            TheTerminusEntity.init();
            DummyEntity.init();
        });
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put((EntityType)THE_STRONGEST.get(), TheStrongestEntity.createAttributes().build());
        event.put((EntityType)THE_BOUNDLESS_GOD.get(), TheBoundlessGodEntity.createAttributes().build());
        event.put((EntityType)THE_GOD_BOSS.get(), TheGodBossEntity.createAttributes().build());
        event.put((EntityType)HEROBRINE.get(), HerobrineEntity.createAttributes().build());
        event.put((EntityType)THE_OMNIPOTENT_GOD.get(), TheOmnipotentKingEntity.createAttributes().build());
        event.put((EntityType)THE_CREATOR.get(), TheCreatorEntity.createAttributes().build());
        event.put((EntityType)THE_DESTROYER.get(), TheDestroyerEntity.createAttributes().build());
        event.put((EntityType)OMNIPOTENT_KING.get(), OmnipotentKingEntity.createAttributes().build());
        event.put((EntityType)TRANSCENDENT_GOD.get(), TranscendentGodEntity.createAttributes().build());
        event.put((EntityType)I_AM_THAT_I_AM.get(), IAmThatIAmEntity.createAttributes().build());
        event.put((EntityType)PLAYER.get(), PlayerEntity.createAttributes().build());
        event.put((EntityType)ERROR.get(), ErrorEntity.createAttributes().build());
        event.put((EntityType)OMNIPOTENT_QUEEN.get(), OmnipotentQueenEntity.createAttributes().build());
        event.put((EntityType)PATO.get(), PatoEntity.createAttributes().build());
        event.put((EntityType)GOD_OF_STORY.get(), GodOfStoryEntity.createAttributes().build());
        event.put((EntityType)HACKER_324.get(), Hacker3Entity.createAttributes().build());
        event.put((EntityType)XTROTOST.get(), XtrotostEntity.createAttributes().build());
        event.put((EntityType)STAIRWAY_TO_HEAVEN.get(), StairwayToHeavenEntity.createAttributes().build());
        event.put((EntityType)STAIRWAY_TO_HEAVEN_FINAL_FORM.get(), StairwayToHeavenFinalFormEntity.createAttributes().build());
        event.put((EntityType)PATO_UPGRADE_FORM.get(), PatoUpgradeFormEntity.createAttributes().build());
        event.put((EntityType)THE_TERMINUS.get(), TheTerminusEntity.createAttributes().build());
        event.put((EntityType)DUMMY.get(), DummyEntity.createAttributes().build());
    }
}

