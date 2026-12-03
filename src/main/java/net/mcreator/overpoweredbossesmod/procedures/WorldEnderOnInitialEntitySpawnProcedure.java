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

public class WorldEnderOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, final Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 5.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", 38.0);
         entity.getPersistentData().putDouble("nbt_hp_level", 3.0);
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
               _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<The World Ender> I am the World Ender."), false);
            }
         }

         TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).WorldEnderHP = 400.0;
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
                        _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<The World Ender> I am the great god of destruction."), false);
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
                                       Component.literal("<The World Ender> I am here to end the overworld, nether and end."), false);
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
                                                   "<The World Ender> Why, you ask? You are too big of a threat to handle with simple God-Tier beings now."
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
                                                            "<The World Ender> That's why I, must defeat you. Atom-sized mortal, do you understand?"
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
                                                                     "<The World Ender> I am said to be one of the biggest creatures in existance. I am bigger than the biggest hypergiant star in this dimension."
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
                                                                           Component.literal("<The World Ender> You cannot even begin to comprehend my power."), false);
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
                                                                                    Component.literal("<The World Ender> Now die."), false);
                                                                           }
                                                                        }

                                                                        if (!this.world
                                                                           .getEntitiesOfClass(
                                                                              TheTranscendentSoulEntity.class,
                                                                              AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0),
                                                                              e -> true
                                                                           )
                                                                           .isEmpty()) {
                                                                           if (!this.world.isClientSide()) {
                                                                              MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                              if (_mcserv != null) {
                                                                                 _mcserv.getPlayerList()
                                                                                    .broadcastSystemMessage(
                                                                                       Component.literal(
                                                                                          "<The Transcendent Soul> World Ender. I see you've returned. Go, and leave this Omniverse again."
                                                                                       ), false);
                                                                              }
                                                                           }

                                                                           TheStrongestModVariables.MapVariables.get(this.world).WorldEnderHP = 0.0;
                                                                           TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                                                                           TheStrongestModVariables.MapVariables.get(this.world).IsWorldEnderDestroyingUniverse = false;
                                                                           TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                                                                           if (!entity.level().isClientSide()) {
                                                                              entity.discard();
                                                                           }

                                                                           if (!this.world.isClientSide()) {
                                                                              MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                              if (_mcserv != null) {
                                                                                 _mcserv.getPlayerList()
                                                                                    .broadcastSystemMessage(
                                                                                       Component.literal(
                                                                                          "<The World Ender> Transcendent Soul??!! But you haven't been released from the Abyss yet??!! I-"
                                                                                       ), false);
                                                                              }
                                                                           }

                                                                           if (!this.world.isClientSide()) {
                                                                              MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                              if (_mcserv != null) {
                                                                                 _mcserv.getPlayerList()
                                                                                    .broadcastSystemMessage(
                                                                                       Component.literal("<The Transcendent Soul> Enough talking. Goodbye."), false);
                                                                              }
                                                                           }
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
