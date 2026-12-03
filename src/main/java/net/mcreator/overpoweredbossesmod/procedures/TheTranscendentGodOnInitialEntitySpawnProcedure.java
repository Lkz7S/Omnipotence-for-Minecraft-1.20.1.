package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class TheTranscendentGodOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         TheStrongestModVariables.MapVariables.get(world).DoesExistTranscendentGod = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).TranscendentSoulHPLeft = Math.pow(
            9999999.0,
            Math.pow(
               9999999.0,
               Math.pow(
                  9999999.0,
                  Math.pow(
                     9999999.0,
                     Math.pow(
                        9999999.0,
                        Math.pow(
                           9999999.0,
                           Math.pow(
                              9999999.0, Math.pow(9999999.0, Math.pow(9999999.0, Math.pow(9999999.0, Math.pow(9999999.0, Math.pow(9999999.0, 9999999.0)))))
                           )
                        )
                     )
                  )
               )
            )
         );
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 1.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", Math.pow(10.0, 100.0));
         entity.getPersistentData().putDouble("nbt_hp_level", Math.pow(10.0, 100.0));
         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal("<The Transcendent God> Finally. A being worthy of releasing me. Not bad, mortal. Not bad. However..."), false);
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
                                 "<The Transcendent God> You are not even close to defeating me anymore. Forget about my previous form. My new form... This... form... It's too dangerous. You've made a mistake. This new form, is my true form. My second soul is too powerful to contain... What have you done?!"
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
                                 _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<§kII1!i!i!iII!I> I am free."), false);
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
                                                Component.literal("<The Transcendent God> No, run player. My second soul is released."), false);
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
                                                         Component.literal("<§kII1!i!i!iII!I> Why run? You can stay here for as long as you want."), false);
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
                                                               .broadcastSystemMessage(Component.literal("<The Transcendent God> RUN!!!"), false);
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
                                                                              "<§kII1!i!i!iII!I> You don't have to, see, come here... I'll grant you power you've never even imagined of..."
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
                                                                                       "<The Transce§fumy824>I'M GOING TO DESTROY ALL OF CREATION, RUN AWAY BEFORE IT HAPPENS!!!"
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
                                                                                                "<§kII1!i!i!iII!I> You can't run from your destiny. No one can. You will all die. The omniverse will end. I'll start a new one, and bring true \"PEACE\" to the omniverse this time."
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
                                                                                                         "<The Tr§fumy824> It's too late. Fight, mortal. The fate of the omniverse..."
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
                                                                                                               Component.literal("<The §fumy824> Is in your..."), false);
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
                                                                                                                           "<T§f87423908cmcr89302uumy824> hands."
                                                                                                                        ), false);
                                                                                                               }
                                                                                                            }

                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .EnchanterGrowth = 0.0;
                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .syncData(this.world);
                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .DoesExistOmniGod = false;
                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .syncData(this.world);
                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .DoesExistWitherGod = false;
                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .syncData(this.world);
                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .DoesExistAncientGuardian = false;
                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .syncData(this.world);
                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .IsWorldEnderDestroyingUniverse = false;
                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                  this.world
                                                                                                               )
                                                                                                               .syncData(this.world);
                                                                                                            MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                         }
                                                                                                      })
                                                                                                      .start(this.world, 20);
                                                                                                   MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                }
                                                                                             })
                                                                                             .start(this.world, 20);
                                                                                          MinecraftForge.EVENT_BUS.unregister(this);
                                                                                       }
                                                                                    })
                                                                                    .start(this.world, 20);
                                                                                 MinecraftForge.EVENT_BUS.unregister(this);
                                                                              }
                                                                           })
                                                                           .start(this.world, 20);
                                                                        MinecraftForge.EVENT_BUS.unregister(this);
                                                                     }
                                                                  })
                                                                  .start(this.world, 20);
                                                               MinecraftForge.EVENT_BUS.unregister(this);
                                                            }
                                                         })
                                                         .start(this.world, 20);
                                                      MinecraftForge.EVENT_BUS.unregister(this);
                                                   }
                                                })
                                                .start(this.world, 20);
                                             MinecraftForge.EVENT_BUS.unregister(this);
                                          }
                                       })
                                       .start(this.world, 20);
                                    MinecraftForge.EVENT_BUS.unregister(this);
                                 }
                              })
                              .start(this.world, 20);
                           MinecraftForge.EVENT_BUS.unregister(this);
                        }
                     })
                     .start(this.world, 20);
                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, 20);
      }
   }
}
