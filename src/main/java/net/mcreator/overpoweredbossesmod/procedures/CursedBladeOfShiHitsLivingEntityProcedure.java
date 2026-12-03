package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.mcreator.overpoweredbossesmod.entity.FinalDragonEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentHeartEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.entity.TheWorldEnderEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodStageTwoEntity;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class CursedBladeOfShiHitsLivingEntityProcedure {
   public static void execute(LevelAccessor world, final Entity entity) {
      if (entity != null) {
         if (entity instanceof TheWorldEnderEntity) {
            TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse = false;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            TheStrongestModVariables.MapVariables.get(world).WorldEnderHP = 0.0;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         }

         if (entity instanceof WitherGodStageTwoEntity) {
            TheStrongestModVariables.MapVariables.get(world).DoesExistWitherGod = false;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            TheStrongestModVariables.MapVariables.get(world).WitherGodHP = 0.0;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         }

         if (entity instanceof FinalDragonEntity) {
            TheStrongestModVariables.MapVariables.get(world).DoesExistFinalDragon = false;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            TheStrongestModVariables.MapVariables.get(world).FinalDragonHPLeft = 0.0;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         }

         if (entity instanceof WitherGodEntity) {
            TheStrongestModVariables.MapVariables.get(world).DoesExistWitherGod = false;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            TheStrongestModVariables.MapVariables.get(world).WitherGodHP = 0.0;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         }

         if (entity instanceof AncientGuardianEntity) {
            TheStrongestModVariables.MapVariables.get(world).DoesExistAncientGuardian = false;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            TheStrongestModVariables.MapVariables.get(world).AncientGuardianHP = 0.0;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         }

         if (entity instanceof OmnipotentHeartEntity) {
            TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart = 0.0;
            TheStrongestModVariables.WorldVariables.get(world).syncData(world);
            TheStrongestModVariables.MapVariables.get(world).DoesExistOmniGod = false;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         }

         if (!(entity instanceof TheTranscendentSoulEntity) && !(entity instanceof OmniGodEntity) && !(entity instanceof TheTranscendentGodEntity)) {
            entity.clearFire();
            entity.hurt(entity.damageSources().fellOutOfWorld(), 2.1474836E9F);
            entity.hurt(entity.damageSources().fellOutOfWorld(), 2.1474836E9F);
            entity.hurt(entity.damageSources().fellOutOfWorld(), 2.1474836E9F);
            entity.hurt(entity.damageSources().fellOutOfWorld(), 2.1474836E9F);
            entity.hurt(entity.damageSources().fellOutOfWorld(), 2.1474836E9F);
            entity.hurt(entity.damageSources().fellOutOfWorld(), 2.1474836E9F);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.WITHER, 1000, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.POISON, 1000, 5000, false, false));
         }

         for (int index0 = 0; index0 < 2; index0++) {
            for (int index1 = 0; index1 < 10; index1++) {
               entity.hurt(entity.damageSources().stalagmite(), 2.1474836E9F);
               entity.hurt(entity.damageSources().stalagmite(), 2.1474836E9F);
               entity.hurt(entity.damageSources().stalagmite(), 2.1474836E9F);
            }
         }

         for (int index2 = 0; index2 < 2; index2++) {
            for (int index3 = 0; index3 < 10; index3++) {
               entity.hurt(entity.damageSources().freeze(), 2.1474836E9F);
               entity.hurt(entity.damageSources().freeze(), 2.1474836E9F);
               entity.hurt(entity.damageSources().freeze(), 2.1474836E9F);
            }

            for (int index4 = 0; index4 < 10; index4++) {
               entity.hurt(entity.damageSources().fallingStalactite(entity), 2.1474836E9F);
               entity.hurt(entity.damageSources().fallingStalactite(entity), 2.1474836E9F);
               entity.hurt(entity.damageSources().fallingStalactite(entity), 2.1474836E9F);
            }
         }

         for (int index5 = 0; index5 < 2; index5++) {
            for (int index6 = 0; index6 < 10; index6++) {
               entity.hurt(entity.damageSources().dryOut(), 2.1474836E9F);
               entity.hurt(entity.damageSources().dryOut(), 2.1474836E9F);
               entity.hurt(entity.damageSources().dryOut(), 2.1474836E9F);
            }

            for (int index7 = 0; index7 < 10; index7++) {
               entity.hurt(entity.damageSources().sweetBerryBush(), 2.1474836E9F);
               entity.hurt(entity.damageSources().sweetBerryBush(), 2.1474836E9F);
               entity.hurt(entity.damageSources().sweetBerryBush(), 2.1474836E9F);
            }
         }

         for (int index8 = 0; index8 < 2; index8++) {
            for (int index9 = 0; index9 < 10; index9++) {
               entity.hurt(entity.damageSources().fallingBlock(entity), 2.1474836E9F);
               entity.hurt(entity.damageSources().fallingBlock(entity), 2.1474836E9F);
               entity.hurt(entity.damageSources().fallingBlock(entity), 2.1474836E9F);
            }

            for (int index10 = 0; index10 < 10; index10++) {
               entity.hurt(entity.damageSources().generic(), 2.1474836E9F);
               entity.hurt(entity.damageSources().dragonBreath(), 2.1474836E9F);
               entity.hurt(entity.damageSources().dragonBreath(), 2.1474836E9F);
            }
         }

         for (int index11 = 0; index11 < 2; index11++) {
            for (int index12 = 0; index12 < 10; index12++) {
               entity.hurt(entity.damageSources().magic(), 2.1474836E9F);
               entity.hurt(entity.damageSources().magic(), 2.1474836E9F);
               entity.hurt(entity.damageSources().magic(), 2.1474836E9F);
            }

            for (int index13 = 0; index13 < 10; index13++) {
               entity.hurt(entity.damageSources().wither(), 2.1474836E9F);
               entity.hurt(entity.damageSources().wither(), 2.1474836E9F);
               entity.hurt(entity.damageSources().wither(), 2.1474836E9F);
            }
         }

         for (int index14 = 0; index14 < 2; index14++) {
            for (int index15 = 0; index15 < 10; index15++) {
               entity.hurt(entity.damageSources().anvil(entity), 2.1474836E9F);
               entity.hurt(entity.damageSources().anvil(entity), 2.1474836E9F);
               entity.hurt(entity.damageSources().anvil(entity), 2.1474836E9F);
            }

            for (int index16 = 0; index16 < 10; index16++) {
               entity.hurt(entity.damageSources().magic(), 2.1474836E9F);
               entity.hurt(entity.damageSources().magic(), 2.1474836E9F);
               entity.hurt(entity.damageSources().magic(), 2.1474836E9F);
            }
         }

         for (int index17 = 0; index17 < 2; index17++) {
            for (int index18 = 0; index18 < 10; index18++) {
               entity.hurt(entity.damageSources().cactus(), 2.1474836E9F);
               entity.hurt(entity.damageSources().cactus(), 2.1474836E9F);
               entity.hurt(entity.damageSources().cactus(), 2.1474836E9F);
            }

            for (int index19 = 0; index19 < 10; index19++) {
               entity.hurt(entity.damageSources().fall(), 2.1474836E9F);
               entity.hurt(entity.damageSources().fall(), 2.1474836E9F);
               entity.hurt(entity.damageSources().fall(), 2.1474836E9F);
            }
         }

         for (int index20 = 0; index20 < 2; index20++) {
            for (int index21 = 0; index21 < 10; index21++) {
               entity.hurt(entity.damageSources().drown(), 2.1474836E9F);
               entity.hurt(entity.damageSources().drown(), 2.1474836E9F);
               entity.hurt(entity.damageSources().drown(), 2.1474836E9F);
            }

            for (int index22 = 0; index22 < 10; index22++) {
               entity.hurt(entity.damageSources().starve(), 2.1474836E9F);
               entity.hurt(entity.damageSources().starve(), 2.1474836E9F);
               entity.hurt(entity.damageSources().starve(), 2.1474836E9F);
            }
         }

         for (int index23 = 0; index23 < 2; index23++) {
            for (int index24 = 0; index24 < 10; index24++) {
               entity.hurt(entity.damageSources().inWall(), 2.1474836E9F);
               entity.hurt(entity.damageSources().inWall(), 2.1474836E9F);
               entity.hurt(entity.damageSources().inWall(), 2.1474836E9F);
            }

            for (int index25 = 0; index25 < 10; index25++) {
               entity.hurt(entity.damageSources().cramming(), 2.1474836E9F);
               entity.hurt(entity.damageSources().cramming(), 2.1474836E9F);
               entity.hurt(entity.damageSources().cramming(), 2.1474836E9F);
            }
         }

         for (int index26 = 0; index26 < 2; index26++) {
            for (int index27 = 0; index27 < 10; index27++) {
               entity.hurt(entity.damageSources().lava(), 2.1474836E9F);
               entity.hurt(entity.damageSources().lava(), 2.1474836E9F);
               entity.hurt(entity.damageSources().lava(), 2.1474836E9F);
            }

            for (int index28 = 0; index28 < 10; index28++) {
               entity.hurt(entity.damageSources().hotFloor(), 2.1474836E9F);
               entity.hurt(entity.damageSources().hotFloor(), 2.1474836E9F);
               entity.hurt(entity.damageSources().hotFloor(), 2.1474836E9F);
            }
         }

         for (int index29 = 0; index29 < 2; index29++) {
            for (int index30 = 0; index30 < 10; index30++) {
               entity.hurt(entity.damageSources().lightningBolt(), 2.1474836E9F);
               entity.hurt(entity.damageSources().lightningBolt(), 2.1474836E9F);
               entity.hurt(entity.damageSources().lightningBolt(), 2.1474836E9F);
            }

            for (int index31 = 0; index31 < 10; index31++) {
               entity.hurt(entity.damageSources().onFire(), 2.1474836E9F);
               entity.hurt(entity.damageSources().onFire(), 2.1474836E9F);
               entity.hurt(entity.damageSources().onFire(), 2.1474836E9F);
            }
         }

         for (int index32 = 0; index32 < 2; index32++) {
            for (int index33 = 0; index33 < 10; index33++) {
               entity.hurt(entity.damageSources().generic(), 2.1474836E9F);
               entity.hurt(entity.damageSources().generic(), 2.1474836E9F);
               entity.hurt(entity.damageSources().generic(), 2.1474836E9F);
            }

            for (int index34 = 0; index34 < 10; index34++) {
               entity.hurt(entity.damageSources().inFire(), 2.1474836E9F);
               entity.hurt(entity.damageSources().inFire(), 2.1474836E9F);
               entity.hurt(entity.damageSources().inFire(), 2.1474836E9F);
            }
         }

         (new Object() {
               private int ticks = 0;
               private float waitTicks;
               private LevelAccessor world;

               public void start(LevelAccessor world, int waitTicks) {
                  this.waitTicks = (float)waitTicks;
                  MinecraftForge.EVENT_BUS.register(this);
                  this.world = world;
               }

               @SubscribeEvent
               public void tick(ServerTickEvent event) {
                  if (event.phase == Phase.END) {
                     this.ticks++;
                     if ((float)this.ticks >= this.waitTicks) {
                        this.run();
                     }
                  }
               }

               private void run() {
                  if (!(entity instanceof TheTranscendentGodEntity) && !(entity instanceof TheTranscendentSoulEntity) && !(entity instanceof OmniGodEntity)) {
                     entity.clearFire();
                  }

                  if (entity instanceof Player) {
                     if (entity instanceof ServerPlayer _player) {
                        _player.setGameMode(GameType.ADVENTURE);
                     }

                     Entity _ent = entity;
                     if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                        _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kill @s");
                     }

                     entity.hurt(entity.damageSources().fellOutOfWorld(), 1000000.0F);
                  }

                  (new Object() {
                        private int ticks = 0;
                        private float waitTicks;
                        private LevelAccessor world;

                        public void start(LevelAccessor world, int waitTicks) {
                           this.waitTicks = (float)waitTicks;
                           MinecraftForge.EVENT_BUS.register(this);
                           this.world = world;
                        }

                        @SubscribeEvent
                        public void tick(ServerTickEvent event) {
                           if (event.phase == Phase.END) {
                              this.ticks++;
                              if ((float)this.ticks >= this.waitTicks) {
                                 this.run();
                              }
                           }
                        }

                        private void run() {
                           if (!(entity instanceof TheTranscendentGodEntity)
                              && !(entity instanceof TheTranscendentSoulEntity)
                              && !(entity instanceof OmniGodEntity)
                              && !entity.level().isClientSide()) {
                              entity.discard();
                           }

                           MinecraftForge.EVENT_BUS.unregister(this);
                        }
                     })
                     .start(this.world, 20);
                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, 20);
         if (entity instanceof OmniGodEntity) {
            TheStrongestModVariables.MapVariables.get(world).OmniGodHP--;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (TheStrongestModVariables.MapVariables.get(world).OmniGodHP < 0.01 && entity instanceof LivingEntity _entity) {
               _entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1.0F) - 100000.0F);
            }
         }

         if (entity instanceof TheWorldEnderEntity && entity instanceof LivingEntity _entity) {
            _entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1.0F) - 100000.0F);
         }

         if (entity instanceof WitherGodEntity && entity instanceof LivingEntity _entity) {
            _entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1.0F) - 100000.0F);
         }

         if (entity instanceof WitherGodStageTwoEntity && entity instanceof LivingEntity _entity) {
            _entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1.0F) - 100000.0F);
         }

         if (entity instanceof AncientGuardianEntity && entity instanceof LivingEntity _entity) {
            _entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1.0F) - 100000.0F);
         }
      }
   }
}
