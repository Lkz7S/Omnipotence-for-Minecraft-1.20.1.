package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class TerminusOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, final Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 999999, 255, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 999999, 1000000, false, false));
         }

         entity.teleportTo(x, 200.0, z);
         if (entity instanceof ServerPlayer _serverPlayer) {
            _serverPlayer.connection.teleport(x, 200.0, z, entity.getYRot(), entity.getXRot());
         }

         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS> Ahhhh... Finally... After 300 Quadrillion years..."), false);
            }
         }

         TheStrongestModVariables.MapVariables.get(world).DoesTerminusExist = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 5.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", 65.0);
         entity.getPersistentData().putDouble("nbt_hp_level", 3.0);
         TheStrongestModVariables.MapVariables.get(world).TermisHP = 5.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).TerminusLives = 100.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).TerminusAttacks = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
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
                  if (!this.world.isClientSide()) {
                     MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                     if (_mcserv != null) {
                        _mcserv.getPlayerList()
                           .broadcastSystemMessage(
                              Component.literal("<TERMINUS> Player, do you know how long it's been, since the Great Monocosmic War?"), false);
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
                           if (!this.world.isClientSide()) {
                              MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                              if (_mcserv != null) {
                                 _mcserv.getPlayerList()
                                    .broadcastSystemMessage(
                                       Component.literal("<TERMINUS> I am TERMINUS. I am the very essence, guardian, and master of the command block."), false);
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
                                    if (!this.world.isClientSide()) {
                                       MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                       if (_mcserv != null) {
                                          _mcserv.getPlayerList()
                                             .broadcastSystemMessage(
                                                Component.literal(
                                                   "<TERMINUS> Ever since I was created... I only had one wish. It was to rule all of the Minecraft Omniverse, alone."
                                                ), false);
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
                                             if (!this.world.isClientSide()) {
                                                MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                if (_mcserv != null) {
                                                   _mcserv.getPlayerList()
                                                      .broadcastSystemMessage(
                                                         Component.literal(
                                                            "<TERMINUS> Now is my perfect chance. All the Omni-Balancers... The Transcendent God... The Omnipotent God... The Nigh Omnipotent Beings... The Minecraft Gods... And the World Ender."
                                                         ), false);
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
                                                      if (!this.world.isClientSide()) {
                                                         MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                         if (_mcserv != null) {
                                                            _mcserv.getPlayerList()
                                                               .broadcastSystemMessage(Component.literal("<TERMINUS> ... All gone."), false);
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
                                                               if (!this.world.isClientSide()) {
                                                                  MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                  if (_mcserv != null) {
                                                                     _mcserv.getPlayerList()
                                                                        .broadcastSystemMessage(
                                                                           Component.literal("<TERMINUS> Player, thank you for releasing me. Now,"), false);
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
                                                                        if (!this.world.isClientSide()) {
                                                                           MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                           if (_mcserv != null) {
                                                                              _mcserv.getPlayerList()
                                                                                 .broadcastSystemMessage(
                                                                                    Component.literal("<TERMINUS> Perish. HAHAHAHAHAHAHAHA!!!"), false);
                                                                           }
                                                                        }

                                                                        if (!this.world
                                                                           .getEntitiesOfClass(
                                                                              TheTranscendentSoulEntity.class,
                                                                              AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0),
                                                                              e -> true
                                                                           )
                                                                           .isEmpty()) {
                                                                           TheTranscendentSoulOnInitialEntitySpawnProcedure.execute(this.world, x, y, z, entity);
                                                                        }

                                                                        MinecraftForge.EVENT_BUS.unregister(this);
                                                                     }
                                                                  })
                                                                  .start(this.world, 100);
                                                               MinecraftForge.EVENT_BUS.unregister(this);
                                                            }
                                                         })
                                                         .start(this.world, 100);
                                                      MinecraftForge.EVENT_BUS.unregister(this);
                                                   }
                                                })
                                                .start(this.world, 100);
                                             MinecraftForge.EVENT_BUS.unregister(this);
                                          }
                                       })
                                       .start(this.world, 100);
                                    MinecraftForge.EVENT_BUS.unregister(this);
                                 }
                              })
                              .start(this.world, 100);
                           MinecraftForge.EVENT_BUS.unregister(this);
                        }
                     })
                     .start(this.world, 100);
                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, 60);
      }
   }
}
