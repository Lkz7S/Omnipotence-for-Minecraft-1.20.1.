package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import javax.annotation.Nullable;
import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.mcreator.overpoweredbossesmod.entity.FinalDragonEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TerminusEntity;
import net.mcreator.overpoweredbossesmod.entity.TheBoxEntity;
import net.mcreator.overpoweredbossesmod.entity.TheCreatorEntity;
import net.mcreator.overpoweredbossesmod.entity.TheDestroyerEntity;
import net.mcreator.overpoweredbossesmod.entity.TheParadoxEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.entity.TheWorldEnderEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodStageTwoEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.PlayerTickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.server.ServerLifecycleHooks;

@EventBusSubscriber
public class ReviveDespawnedOmnipotentBeingsProcedure {
   @SubscribeEvent
   public static void onPlayerTick(PlayerTickEvent event) {
      if (event.phase == Phase.END) {
         execute(event, event.player.level(), event.player.getX(), event.player.getY(), event.player.getZ());
      }
   }

   public static void execute(LevelAccessor world, double x, double y, double z) {
      execute(null, world, x, y, z);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
      if (Mth.nextInt(RandomSource.create(), 1, 100) == 66) {
         if (TheStrongestModVariables.MapVariables.get(world).DoesExistAncientGuardian
            && world.getEntitiesOfClass(AncientGuardianEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(AncientGuardianEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Ancient Guardian> Simply Despawning can't kill me."), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new AncientGuardianEntity((EntityType<AncientGuardianEntity>)TheStrongestModEntities.ANCIENT_GUARDIAN.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesExistWitherGod
            && world.getEntitiesOfClass(WitherGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(WitherGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()
            && world.getEntitiesOfClass(WitherGodStageTwoEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(WitherGodStageTwoEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal(
                           "<Wither God> I praise you for doing this much. However, you need to try a little harder to defeat the Great God of death."
                        ), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new WitherGodStageTwoEntity(
                  (EntityType<WitherGodStageTwoEntity>)TheStrongestModEntities.WITHER_GOD_STAGE_TWO.get(), _level
               );
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesExistOmniGod
            && world.getEntitiesOfClass(OmniGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(OmniGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> Simply Despawning can't kill me."), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new OmniGodEntity((EntityType<OmniGodEntity>)TheStrongestModEntities.OMNI_GOD.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesExistTranscendentSoul
            && world.getEntitiesOfClass(TheTranscendentSoulEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(TheTranscendentSoulEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Transcendent Soul> Simply Despawning can't kill me."), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new TheTranscendentSoulEntity(
                  (EntityType<TheTranscendentSoulEntity>)TheStrongestModEntities.THE_TRANSCENDENT_SOUL.get(), _level
               );
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse
            && world.getEntitiesOfClass(TheWorldEnderEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(TheWorldEnderEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<The World Ender> Nothing can stop me, mortal. Those little tricks you played, it's not going to work."), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new TheWorldEnderEntity((EntityType<TheWorldEnderEntity>)TheStrongestModEntities.THE_WORLD_ENDER.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesExistTranscendentGod
            && world.getEntitiesOfClass(TheTranscendentGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(TheTranscendentGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()
            && world instanceof ServerLevel _level) {
            Entity entityToSpawn = new TheTranscendentGodEntity(
               (EntityType<TheTranscendentGodEntity>)TheStrongestModEntities.THE_TRANSCENDENT_GOD.get(), _level
            );
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
            if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
               _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }

            world.addFreshEntity(entityToSpawn);
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesExistFinalDragon
            && world.getEntitiesOfClass(FinalDragonEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(FinalDragonEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal(
                           "<The Final Dragon> That is a good amount of damage. Countable infinite damage, however, is not enough to defeat any of us, omnipotent bosses. You must deal enough Omnipotent Damage in order to take us down."
                        ), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new FinalDragonEntity((EntityType<FinalDragonEntity>)TheStrongestModEntities.FINAL_DRAGON.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesTheParadoxExist
            && world.getEntitiesOfClass(TheParadoxEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(TheParadoxEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<The Paradox> Seems you are able to deal some damage. However, infinite damage is nothing."), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new TheParadoxEntity((EntityType<TheParadoxEntity>)TheStrongestModEntities.THE_PARADOX.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesCreatorExist
            && world.getEntitiesOfClass(TheCreatorEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(TheCreatorEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal(
                           "<The Creator> Huh, strange. A being worthy of dealing infinite damage. And yet, still weak. Did the Destroyer really lose to a weakling like you?"
                        ), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new TheCreatorEntity((EntityType<TheCreatorEntity>)TheStrongestModEntities.THE_CREATOR.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesBoxExist
            && world.getEntitiesOfClass(TheBoxEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(TheBoxEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<The Box> I am a being that far surpasses \"Omnipresent\". I am more than everywhere in every single dimension."), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new TheBoxEntity((EntityType<TheBoxEntity>)TheStrongestModEntities.THE_BOX.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesDestroyerExist
            && world.getEntitiesOfClass(TheDestroyerEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(TheDestroyerEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<The Destroyer> All of this destruction... All of these dimensions meeting their end. And yet, you're still alive."), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new TheDestroyerEntity((EntityType<TheDestroyerEntity>)TheStrongestModEntities.THE_DESTROYER.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).DoesTerminusExist
            && world.getEntitiesOfClass(TerminusEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()
            && world.getEntitiesOfClass(TerminusEntity.class, AABB.ofSize(new Vec3(x, y, z), 1.0E7, 1.0E7, 1.0E7), e -> true).isEmpty()) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(Component.literal("<TERMINUS> And you thought that was the end of me? You're wrong."), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new TerminusEntity((EntityType<TerminusEntity>)TheStrongestModEntities.TERMINUS.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }
      }
   }
}
