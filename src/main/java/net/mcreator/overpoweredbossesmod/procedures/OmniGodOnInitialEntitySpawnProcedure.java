package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentHeartEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class OmniGodOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, final Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 10.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", Math.pow(10.0, 10.0));
         entity.getPersistentData().putDouble("nbt_hp_level", 3.0);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 255, false, false));
         }

         if (world instanceof ServerLevel _level) {
            Entity entityToSpawn = new OmnipotentHeartEntity((EntityType<OmnipotentHeartEntity>)TheStrongestModEntities.OMNIPOTENT_HEART.get(), _level);
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
            if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
               _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }

            world.addFreshEntity(entityToSpawn);
         }

         TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart = 100.0;
         TheStrongestModVariables.WorldVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).OmniGodHP = 10.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesExistOmniGod = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal("<Omnipotent God> Ahh... I can feel it... This hasn't happened in a decillion years..."), false);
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
                              Component.literal("<Omnipotent God> I can feel it... The energy within me is being released..."), false);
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
                                          "<Omnipotent God> Thank you, mortal. You have freed my million souls... Now, I can destroy anything I want... I am the OMNIPOTENT GOD."
                                       ), false);
                              }
                           }

                           if (this.world instanceof Level _level && !_level.isClientSide()) {
                              _level.explode(null, x, y, z, 50.0F, Level.ExplosionInteraction.TNT);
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
                                                Component.literal("<Omnipotent God> Destruction everywhere.. Explosions everywhere..."), false);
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
                                                         Component.literal("<Omnipotent God> Can you feel it, mortal? The end... of EVERYTHING."), false);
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
                                                                     "<Omnipotent God> I haven't felt infinite power in so much time... Now, I will enjoy it."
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
                                                                           Component.literal("<Omnipotent God> Die, mortals."), false);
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
                                                                                       "<Omnipotent God> You cannot defeat me, no matter how much you may try."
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
                                                                                                "<Omnipotent God> Your attacks are meaningless, against infinite power."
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
                                                                                                         "<Omnipotent God> Too much power will corrupt one's mind, while not enough will corrupt one's I however, am an exception."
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
                                                                                                                  "<Omnipotent God> You cannot stop me anymore."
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
                                                                                                                           "<Omnipotent God> I will end this world, and every other one."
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
                                                                                                                                    "<Omnipotent God> Just so you know... This is your fault. You became too powerful. Now I must punish you. To restore balance between the Multiverse."
                                                                                                                                 ), false);
                                                                                                                        }
                                                                                                                     }

                                                                                                                     if (!this.world
                                                                                                                        .getEntitiesOfClass(
                                                                                                                           TheTranscendentSoulEntity.class,
                                                                                                                           AABB.ofSize(
                                                                                                                              new Vec3(x, y, z),
                                                                                                                              1000.0,
                                                                                                                              1000.0,
                                                                                                                              1000.0
                                                                                                                           ),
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
                                                                                                               .start(this.world, 800);
                                                                                                            MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                         }
                                                                                                      })
                                                                                                      .start(this.world, 800);
                                                                                                   MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                }
                                                                                             })
                                                                                             .start(this.world, 800);
                                                                                          MinecraftForge.EVENT_BUS.unregister(this);
                                                                                       }
                                                                                    })
                                                                                    .start(this.world, 400);
                                                                                 MinecraftForge.EVENT_BUS.unregister(this);
                                                                              }
                                                                           })
                                                                           .start(this.world, 400);
                                                                        MinecraftForge.EVENT_BUS.unregister(this);
                                                                     }
                                                                  })
                                                                  .start(this.world, 200);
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
            .start(world, 100);
      }
   }
}
