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

public class FinalDragonOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, final Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 999999, 254, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 999999, 1000000000, false, false));
         }

         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 1.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", 1000.0);
         entity.getPersistentData().putDouble("nbt_hp_level", 3.0);
         entity.teleportTo(x, 200.0, z);
         if (entity instanceof ServerPlayer _serverPlayer) {
            _serverPlayer.connection.teleport(x, 200.0, z, entity.getYRot(), entity.getXRot());
         }

         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal("<The Final Dragon> Hello mortal. I guess that you've defeated the Monumental Enderman to get here?"), false);
            }
         }

         TheStrongestModVariables.MapVariables.get(world).DoesExistFinalDragon = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).FinalDragonHPLeft = 250.0;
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
                              Component.literal(
                                 "<The Final Dragon> I am the Final Dragon. I am the God of the end. You have annoyed me quite a lot... Defeating the Huge Endermite and Monumental Enderman... Even Katastrofi, the giant dragon. You also defeated the Nether Dragon, Ender dragon and sky dragon... I'm impressed."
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
                                          "<The Final Dragon> The Huge Endermite was the queen of the End, and the Monumental Enderman was the king of the end. You, defeating both, was not something I expected. Well, doesn't matter."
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
                                                   "<The Final Dragon> I am the biggest dragon in all of existence, as well as the largest of the colossals."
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
                                                            "<The Final Dragon> I am also the strongest of every dragon. I praise you for reaching the FINAL Universe... This universe marks the end of all of existence..."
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
                                                                     "<The Final Dragon> Now that you've released me from the void, I can finally end all of creation..."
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
                                                                              "<The Final Dragon> You see, the omniverse was created by the Omnipotent beings, and then the God-tier bosses grew it..."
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
                                                                                       "<The Final Dragon> There are 6 omnipotent beings. The World Ender, the great God of destruction. The Ancient Guardian, the protector of realms. The Wither God, the great God of death. The Omnipotent God, the keeper of balance. The Transcendent God, the keeper of peace. And me, the Final Dragon."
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
                                                                                                "<The Final Dragon> Mortals refer to me as \"The Ender of all\". Ever since the Dimensional Guard and Transcendent Soul contained us, for googolplex years, I created the Ender Dragon, and made it my avatar. But you defeated him too."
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
                                                                                                         "<The Final Dragon> Now I am freed. I can beat you up all I want... Come at me. If you don't want all of existence to end."
                                                                                                      ), false);
                                                                                             }
                                                                                          }

                                                                                          MinecraftForge.EVENT_BUS.unregister(this);
                                                                                       }
                                                                                    })
                                                                                    .start(this.world, 100);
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
                                                                                                         "<The Final Dragon> I will destroy this, and every other dimension and universe in all of existence. And when I'm done, there will be nothing but peaceful, relaxing SILENCE. Goodbye."
                                                                                                      ), false);
                                                                                             }
                                                                                          }

                                                                                          if (!this.world
                                                                                             .getEntitiesOfClass(
                                                                                                TheTranscendentSoulEntity.class,
                                                                                                AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0),
                                                                                                e -> true
                                                                                             )
                                                                                             .isEmpty()) {
                                                                                             TheTranscendentSoulOnInitialEntitySpawnProcedure.execute(
                                                                                                this.world, x, y, z, entity
                                                                                             );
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
