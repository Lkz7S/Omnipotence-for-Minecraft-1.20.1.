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

public class TheParadoxOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 1.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", Math.pow(10.0, 100.0));
         entity.getPersistentData().putDouble("nbt_hp_level", 3.0);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 255, false, false));
         }

         TheStrongestModVariables.MapVariables.get(world).ParadoxHP = 1.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesTheParadoxExist = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> Foolish."), false);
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
                                 "§5<The Paradox> I knew you were going to do it. Although the reasoning behind it is flawed. I also know that you are confused."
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
                                       Component.literal("§5<The Paradox> I'll explain it in a way that you, simple minded creatures can understand."), false);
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
                                                   "§5<The Paradox> I am The Paradox. One of the six Pillars of Creation. I am Logic itself, and am beyond both Omnipotent and Omniscient."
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
                                                            "§5<The Paradox> I find paradoxes and logical flaws within logic itself, and solve the flaws and paradoxes."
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
                                                                     "§5<The Paradox> Being beyond Omniscient, I am able to solve even impossible paradoxes, and find logical conclusions through illogical things and concepts."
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
                                                                              "§5<The Paradox> Oh, right. I forgot you didn't know what \"The Box\" is. No, no, not the one you're thinking of. The Box is a living being, also beyond Omnipotence."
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
                                                                                       "§5<The Paradox> The Box is a being that has all of creation inside of it, except for use, the Pillars of creation."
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
                                                                                                "§5<The Paradox> The Pillars of Creation are the original creators of existence, and I am one of the six."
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
                                                                                                         "§5<The Paradox> The Omnipotent God that you defeated earlier is also one of them. However, I am not impressed. I knew the day would come where he'd be defeated. I knew it since the dawn of time."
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
                                                                                                                  "§5<The Paradox> Even though The Omnipotent God, being an omniscient being probably couldn't have guessed he'd be defeated, he must've at least had some kind of idea that he was going to face a challenge some point in the future..."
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
                                                                                                                           "§5<The Paradox> Nevermind that. An omniscient being would be too incredibly stupid to understand such concepts of §kThe rewritten quantum tunnelling realistic logical paradoxes."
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
                                                                                                                                    "§5<The Paradox> Anyway, now that you've summoned me... And how you defeated the Omnipotent God... I can't just let you roam around anymore. You are a threat to creation itself. I must stop you before you destroy everything. Hm, I see that reality coming very soon. I guess I'll rewrite reality to where you'll lose this fight, and go back to my business."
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
                                                                                                                                             "§5<The Paradox> Now, die already."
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
