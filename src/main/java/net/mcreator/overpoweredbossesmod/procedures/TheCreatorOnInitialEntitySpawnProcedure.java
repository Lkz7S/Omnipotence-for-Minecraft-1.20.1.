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

public class TheCreatorOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 1.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", 1000.0);
         entity.getPersistentData().putDouble("nbt_hp_level", 100.0);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 255, false, false));
         }

         TheStrongestModVariables.MapVariables.get(world).CreatorHP = 1.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesCreatorExist = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§6<The Creator> I am the Creator."), false);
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
                           .broadcastSystemMessage(Component.literal("§6<The Creator> And for what selfish reasons did you bring me here?"), false);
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
                                       Component.literal("§6<The Creator> You destroying my creations... Defeating the Pillars of Creation..."), false);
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
                                                   "§6<The Creator> It is bringing unbalance to creation itself. At this rate, you're going to destroy existence itself."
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
                                                         Component.literal("§6<The Creator> You're the most stupid, selfish creature I've ever seen."), false);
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
                                                                  Component.literal("§6<The Creator> How about this? I'll destroy your overworld, or you stop."), false);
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
                                                                        .broadcastSystemMessage(Component.literal("§6<The Creator> ..."), false);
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
                                                                                    Component.literal("§6<The Creator> ...No?"), false);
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
                                                                                             Component.literal("§6<The Creator> Fine. So be it."), false);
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
                                                                                                         "§6<The Creator> Your overworld is gone."
                                                                                                      ), false);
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
                                                                                                                  "§6<The Creator> I thought you were smarter than this, mortal."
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
                                                                                                                           "§6<The Creator> I'm disappointed. Well, I did expect this much from you."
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
                                                                                                                                    "§6<The Creator> Whatever."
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
                                                                                                                                             "§6<The Creator> If you're not going to stop, then die."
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
