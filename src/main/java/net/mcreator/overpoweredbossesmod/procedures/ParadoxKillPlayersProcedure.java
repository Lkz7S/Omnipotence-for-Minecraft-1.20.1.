package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import java.util.ArrayList;
import net.minecraft.Util;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class ParadoxKillPlayersProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      ShakePlayersProcedure.execute(world);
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
               ShakePlayersProcedure.execute(this.world);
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
                        ShakePlayersProcedure.execute(this.world);
                        if (!this.world.isClientSide()) {
                           MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                           if (_mcserv != null) {
                              _mcserv.getPlayerList()
                                 .broadcastSystemMessage(
                                    Component.literal("§5<The Paradox> Go ahead. Try and get a hold of yourself. You're under my control."), false);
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
                                 ShakePlayersProcedure.execute(this.world);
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
                                          ShakePlayersProcedure.execute(this.world);
                                          if (!this.world.isClientSide()) {
                                             MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                             if (_mcserv != null) {
                                                _mcserv.getPlayerList()
                                                   .broadcastSystemMessage(
                                                      Component.literal("§5<The Paradox> Hm. Seems you can actually survive a little bit of damage."), false);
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
                                                   ShakePlayersProcedure.execute(this.world);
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
                                                            ShakePlayersProcedure.execute(this.world);
                                                            if (!this.world.isClientSide()) {
                                                               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                               if (_mcserv != null) {
                                                                  _mcserv.getPlayerList()
                                                                     .broadcastSystemMessage(
                                                                        Component.literal("§5<The Paradox> Although I already expected that."), false);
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
                                                                     ShakePlayersProcedure.execute(this.world);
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
                                                                              ShakePlayersProcedure.execute(this.world);
                                                                              if (!this.world.isClientSide()) {
                                                                                 MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                 if (_mcserv != null) {
                                                                                    _mcserv.getPlayerList()
                                                                                       .broadcastSystemMessage(
                                                                                          Component.literal(
                                                                                             "§5<The Paradox> Nevermind. I'll just kill you now."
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
                                                                                                   Component.literal("§5<The Paradox> Come."), false);
                                                                                          }
                                                                                       }

                                                                                       for (Entity entityiterator : new ArrayList<Entity>(this.world.players())) {
                                                                                          entityiterator.teleportTo(x, y, z);
                                                                                          if (entityiterator instanceof ServerPlayer _serverPlayer) {
                                                                                             _serverPlayer.connection
                                                                                                .teleport(
                                                                                                   x,
                                                                                                   y,
                                                                                                   z,
                                                                                                   entityiterator.getYRot(),
                                                                                                   entityiterator.getXRot()
                                                                                                );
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
                                                                                                            Component.literal("§5<The Paradox> There you go."), false);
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
                                                                                                                        "§5<The Paradox> Now feel my kill aura."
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
                                                                                                                                 "§5<The Paradox> Vaporised in an instant."
                                                                                                                              ), false);
                                                                                                                     }
                                                                                                                  }

                                                                                                                  for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                     this.world.players()
                                                                                                                  )) {
                                                                                                                     entityiterator.hurt(
                                                                                                                        entityiterator.damageSources().fellOutOfWorld(), 1000.0F
                                                                                                                     );
                                                                                                                     entityiterator.hurt(
                                                                                                                        entityiterator.damageSources().fellOutOfWorld(), 1000.0F
                                                                                                                     );

                                                                                                                     for (int index0 = 0; index0 < 10; index0++) {
                                                                                                                        entityiterator.hurt(
                                                                                                                           entityiterator.damageSources().fellOutOfWorld(), 1.0E9F
                                                                                                                        );
                                                                                                                     }

                                                                                                                     if (this.world instanceof ServerLevel _level
                                                                                                                        )
                                                                                                                      {
                                                                                                                        _level.getServer()
                                                                                                                           .getCommands()
                                                                                                                           .performPrefixedCommand(
                                                                                                                              new CommandSourceStack(
                                                                                                                                    CommandSource.NULL,
                                                                                                                                    new Vec3(x, y, z),
                                                                                                                                    Vec2.ZERO,
                                                                                                                                    _level,
                                                                                                                                    4,
                                                                                                                                    "",
                                                                                                                                    Component.literal(""),
                                                                                                                                    _level.getServer(),
                                                                                                                                    null
                                                                                                                                 )
                                                                                                                                 .withSuppressedOutput(),
                                                                                                                              "damage @a 2147483647"
                                                                                                                           );
                                                                                                                     }

                                                                                                                     if (this.world instanceof ServerLevel _level
                                                                                                                        )
                                                                                                                      {
                                                                                                                        _level.getServer()
                                                                                                                           .getCommands()
                                                                                                                           .performPrefixedCommand(
                                                                                                                              new CommandSourceStack(
                                                                                                                                    CommandSource.NULL,
                                                                                                                                    new Vec3(x, y, z),
                                                                                                                                    Vec2.ZERO,
                                                                                                                                    _level,
                                                                                                                                    4,
                                                                                                                                    "",
                                                                                                                                    Component.literal(""),
                                                                                                                                    _level.getServer(),
                                                                                                                                    null
                                                                                                                                 )
                                                                                                                                 .withSuppressedOutput(),
                                                                                                                              "damage @a 2147483647"
                                                                                                                           );
                                                                                                                     }

                                                                                                                     if (this.world instanceof ServerLevel _level
                                                                                                                        )
                                                                                                                      {
                                                                                                                        _level.getServer()
                                                                                                                           .getCommands()
                                                                                                                           .performPrefixedCommand(
                                                                                                                              new CommandSourceStack(
                                                                                                                                    CommandSource.NULL,
                                                                                                                                    new Vec3(x, y, z),
                                                                                                                                    Vec2.ZERO,
                                                                                                                                    _level,
                                                                                                                                    4,
                                                                                                                                    "",
                                                                                                                                    Component.literal(""),
                                                                                                                                    _level.getServer(),
                                                                                                                                    null
                                                                                                                                 )
                                                                                                                                 .withSuppressedOutput(),
                                                                                                                              "damage @a 2147483647"
                                                                                                                           );
                                                                                                                     }

                                                                                                                     for (int index1 = 0; index1 < 10; index1++) {
                                                                                                                        if (this.world instanceof ServerLevel _level
                                                                                                                           )
                                                                                                                         {
                                                                                                                           _level.getServer()
                                                                                                                              .getCommands()
                                                                                                                              .performPrefixedCommand(
                                                                                                                                 new CommandSourceStack(
                                                                                                                                       CommandSource.NULL,
                                                                                                                                       new Vec3(x, y, z),
                                                                                                                                       Vec2.ZERO,
                                                                                                                                       _level,
                                                                                                                                       4,
                                                                                                                                       "",
                                                                                                                                       Component.literal(""),
                                                                                                                                       _level.getServer(),
                                                                                                                                       null
                                                                                                                                    )
                                                                                                                                    .withSuppressedOutput(),
                                                                                                                                 "kill @a"
                                                                                                                              );
                                                                                                                        }

                                                                                                                        entityiterator.clearFire();
                                                                                                                        if (!this.world.isClientSide()) {
                                                                                                                           MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                           if (_mcserv != null) {
                                                                                                                              _mcserv.getPlayerList()
                                                                                                                                 .broadcastSystemMessage(
                                                                                                                                    Component.literal(
                                                                                                                                       "§5<The Paradox> Great. All cleaned up."
                                                                                                                                    ), false);
                                                                                                                           }
                                                                                                                        }
                                                                                                                     }
                                                                                                                  }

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
                                                                                 .start(this.world, 100);
                                                                              MinecraftForge.EVENT_BUS.unregister(this);
                                                                           }
                                                                        })
                                                                        .start(this.world, 30);
                                                                     MinecraftForge.EVENT_BUS.unregister(this);
                                                                  }
                                                               })
                                                               .start(this.world, 30);
                                                            MinecraftForge.EVENT_BUS.unregister(this);
                                                         }
                                                      })
                                                      .start(this.world, 30);
                                                   MinecraftForge.EVENT_BUS.unregister(this);
                                                }
                                             })
                                             .start(this.world, 30);
                                          MinecraftForge.EVENT_BUS.unregister(this);
                                       }
                                    })
                                    .start(this.world, 30);
                                 MinecraftForge.EVENT_BUS.unregister(this);
                              }
                           })
                           .start(this.world, 30);
                        MinecraftForge.EVENT_BUS.unregister(this);
                     }
                  })
                  .start(this.world, 30);
               MinecraftForge.EVENT_BUS.unregister(this);
            }
         })
         .start(world, 30);
   }
}
