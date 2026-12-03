package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class TheDestroyerOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 1.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", 1000.0);
         entity.getPersistentData().putDouble("nbt_hp_level", 90.0);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 255, false, false));
         }

         TheStrongestModVariables.MapVariables.get(world).DestroyerHP = 1.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesDestroyerExist = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§c<The Destroyer> Hello mortal."), false);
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
                        _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§c<The Destroyer> I am The Destroyer"), false);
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
                                       Component.literal("§c<The Destroyer> I was created in order to Destroy all of Creation."), false);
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
                                                   "§c<The Destroyer> The Creator likes to make things, but when he makes too much, he can unbalance creation itself."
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
                                                         Component.literal("§c<The Destroyer> So I exist in order to destroy omniverses, and keep balance."), false);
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
                                                                  Component.literal("§c<The Destroyer> Your dimension has to be destroyed."), false);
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
                                                                              "§c<The Destroyer> The overworld brings a massive amount of unbalance to creation."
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
                                                                                       "§c<The Destroyer> I wish you could understand why I am about to do this."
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
                                                                                             Component.literal("§c<The Destroyer> Goodbye, mortal."), false);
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
                                                                                                      Component.literal("§c<The Destroyer> Goodbye, overworld."), false);
                                                                                             }
                                                                                          }

                                                                                          TheStrongestModVariables.MapVariables.get(this.world).IsOverworldDestroyed = true;
                                                                                          TheStrongestModVariables.MapVariables.get(this.world)
                                                                                             .syncData(this.world);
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
                                                                                                                  "§c<The Destroyer> Hmm. It seems I may have to destroy this entire omniverse... Or worse. All of creation."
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
                                                                                                                           "§c<The Destroyer> The destruction of the Overworld changed nothing."
                                                                                                                        ), false);
                                                                                                               }
                                                                                                            }

                                                                                                            (new Object() {
                                                                                                                  private int ticks = 0;
                                                                                                                  private float waitTicks;
                                                                                                                  private LevelAccessor world;

                                                                                                                  public void start(
                                                                                                                     LevelAccessor world, int waitTicks
                                                                                                                  ) {
                                                                                                                     this.waitTicks = (float)waitTicks;
                                                                                                                     MinecraftForge.EVENT_BUS.register(this);
                                                                                                                     this.world = world;
                                                                                                                  }

                                                                                                                  @SubscribeEvent
                                                                                                                  public void tick(ServerTickEvent event) {
                                                                                                                     if (event.phase == Phase.END) {
                                                                                                                        this.ticks++;
                                                                                                                        if ((float)this.ticks >= this.waitTicks
                                                                                                                           )
                                                                                                                         {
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
                                                                                                                                    "§c<The Destroyer> I guess the overworld was smaller than I expected."
                                                                                                                                 ), false);
                                                                                                                        }
                                                                                                                     }

                                                                                                                     (new Object() {
                                                                                                                           private int ticks = 0;
                                                                                                                           private float waitTicks;
                                                                                                                           private LevelAccessor world;

                                                                                                                           public void start(
                                                                                                                              LevelAccessor world,
                                                                                                                              int waitTicks
                                                                                                                           ) {
                                                                                                                              this.waitTicks = (float)waitTicks;
                                                                                                                              MinecraftForge.EVENT_BUS
                                                                                                                                 .register(this);
                                                                                                                              this.world = world;
                                                                                                                           }

                                                                                                                           @SubscribeEvent
                                                                                                                           public void tick(
                                                                                                                              ServerTickEvent event
                                                                                                                           ) {
                                                                                                                              if (event.phase == Phase.END) {
                                                                                                                                 this.ticks++;
                                                                                                                                 if ((float)this.ticks
                                                                                                                                    >= this.waitTicks) {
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
                                                                                                                                             "§c<The Destroyer> Mortal, if you are going to stand in the way, I will have to crush you too."
                                                                                                                                          ), false);
                                                                                                                                 }
                                                                                                                              }

                                                                                                                              MinecraftForge.EVENT_BUS
                                                                                                                                 .unregister(this);
                                                                                                                           }
                                                                                                                        })
                                                                                                                        .start(this.world, 60);
                                                                                                                     MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                                  }
                                                                                                               })
                                                                                                               .start(this.world, 60);
                                                                                                            MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                         }
                                                                                                      })
                                                                                                      .start(this.world, 60);
                                                                                                   MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                }
                                                                                             })
                                                                                             .start(this.world, 60);
                                                                                          MinecraftForge.EVENT_BUS.unregister(this);
                                                                                       }
                                                                                    })
                                                                                    .start(this.world, 60);
                                                                                 MinecraftForge.EVENT_BUS.unregister(this);
                                                                              }
                                                                           })
                                                                           .start(this.world, 60);
                                                                        MinecraftForge.EVENT_BUS.unregister(this);
                                                                     }
                                                                  })
                                                                  .start(this.world, 60);
                                                               MinecraftForge.EVENT_BUS.unregister(this);
                                                            }
                                                         })
                                                         .start(this.world, 60);
                                                      MinecraftForge.EVENT_BUS.unregister(this);
                                                   }
                                                })
                                                .start(this.world, 60);
                                             MinecraftForge.EVENT_BUS.unregister(this);
                                          }
                                       })
                                       .start(this.world, 60);
                                    MinecraftForge.EVENT_BUS.unregister(this);
                                 }
                              })
                              .start(this.world, 60);
                           MinecraftForge.EVENT_BUS.unregister(this);
                        }
                     })
                     .start(this.world, 60);
                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, 60);
      }
   }
}
