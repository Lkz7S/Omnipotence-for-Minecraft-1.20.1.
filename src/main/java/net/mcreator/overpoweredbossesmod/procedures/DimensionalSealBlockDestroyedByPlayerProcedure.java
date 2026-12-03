package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.mcreator.overpoweredbossesmod.entity.GiantWitherEntity;
import net.mcreator.overpoweredbossesmod.entity.GodEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodContainedEntity;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentKingEntity;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentQueenEntity;
import net.mcreator.overpoweredbossesmod.entity.TheCosmicRulerEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class DimensionalSealBlockDestroyedByPlayerProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      if (4 == Mth.nextInt(RandomSource.create(), 1, 100)) {
         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal(
                        "<Omnipotent God> You destroyed the dimensional seal... You really shouldn't do that once you break it. There's a tiny chance, that one of us omnipotent beings can leak out of the small cracks made from you breaking it..."
                     ), false);
            }
         }

         if (world instanceof ServerLevel _level) {
            Entity entityToSpawn = new OmniGodContainedEntity((EntityType<OmniGodContainedEntity>)TheStrongestModEntities.OMNI_GOD_CONTAINED.get(), _level);
            entityToSpawn.moveTo(
               x + (double)Mth.nextInt(RandomSource.create(), -500, 500),
               y + (double)Mth.nextInt(RandomSource.create(), -500, 500),
               z + (double)Mth.nextInt(RandomSource.create(), -500, 500),
               world.getRandom().nextFloat() * 360.0F,
               0.0F
            );
            if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
               _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }

            world.addFreshEntity(entityToSpawn);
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
                                 "<Giant Wither> I can see the sun... And the moon... The end... The nether... This feeling... Reminds me of the destruction from googol years ago..."
                              ), false);
                     }
                  }

                  if (this.world instanceof ServerLevel _level) {
                     Entity entityToSpawn = new GiantWitherEntity((EntityType<GiantWitherEntity>)TheStrongestModEntities.GIANT_WITHER.get(), _level);
                     entityToSpawn.moveTo(
                        x + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                        y + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                        z + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                        this.world.getRandom().nextFloat() * 360.0F,
                        0.0F
                     );
                     if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                        _mobToSpawn.finalizeSpawn(_level, this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                     }

                     this.world.addFreshEntity(entityToSpawn);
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
                                          "<Ancient Guardian> Mortal, you have no idea what you have done breaking that seal. An uncontrollable amount of destruction will bring destruction to this entire multiverse now."
                                       ), false);
                              }
                           }

                           if (this.world instanceof ServerLevel _level) {
                              Entity entityToSpawn = new AncientGuardianEntity(
                                 (EntityType<AncientGuardianEntity>)TheStrongestModEntities.ANCIENT_GUARDIAN.get(), _level
                              );
                              entityToSpawn.moveTo(
                                 x + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                 y + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                 z + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                 this.world.getRandom().nextFloat() * 360.0F,
                                 0.0F
                              );
                              if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                                 _mobToSpawn.finalizeSpawn(_level, this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                              }

                              this.world.addFreshEntity(entityToSpawn);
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
                                                   "<Transcendent Soul> What have you done, player? Why did you break the seal? Thanks to you, I have to clean up all these beings myself! You know I might not be able to defeat them before they go on rampaging and destroying the overworld!!!"
                                                ), false);
                                       }
                                    }

                                    if (this.world instanceof ServerLevel _level) {
                                       Entity entityToSpawn = new TheTranscendentSoulEntity(
                                          (EntityType<TheTranscendentSoulEntity>)TheStrongestModEntities.THE_TRANSCENDENT_SOUL.get(), _level
                                       );
                                       entityToSpawn.moveTo(
                                          x + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                          y + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                          z + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                          this.world.getRandom().nextFloat() * 360.0F,
                                          0.0F
                                       );
                                       if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                                          _mobToSpawn.finalizeSpawn(_level, this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                                       }

                                       this.world.addFreshEntity(entityToSpawn);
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
                                                         Component.literal("<Cosmic Ruler> What is this... Feeling? I'm no longer contained..."), false);
                                                }
                                             }

                                             if (this.world instanceof ServerLevel _level) {
                                                Entity entityToSpawn = new TheCosmicRulerEntity(
                                                   (EntityType<TheCosmicRulerEntity>)TheStrongestModEntities.THE_COSMIC_RULER.get(), _level
                                                );
                                                entityToSpawn.moveTo(
                                                   x + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                   y + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                   z + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                   this.world.getRandom().nextFloat() * 360.0F,
                                                   0.0F
                                                );
                                                if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                                                   _mobToSpawn.finalizeSpawn(
                                                      _level, this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null
                                                   );
                                                }

                                                this.world.addFreshEntity(entityToSpawn);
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
                                                               .broadcastSystemMessage(Component.literal("<Omnipotent King> I'm free."), false);
                                                         }
                                                      }

                                                      if (this.world instanceof ServerLevel _level) {
                                                         Entity entityToSpawn = new OmnipotentKingEntity(
                                                            (EntityType<OmnipotentKingEntity>)TheStrongestModEntities.OMNIPOTENT_KING.get(), _level
                                                         );
                                                         entityToSpawn.moveTo(
                                                            x + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                            y + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                            z + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                            this.world.getRandom().nextFloat() * 360.0F,
                                                            0.0F
                                                         );
                                                         if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                                                            _mobToSpawn.finalizeSpawn(
                                                               _level, this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null
                                                            );
                                                         }

                                                         this.world.addFreshEntity(entityToSpawn);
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
                                                                              "<Omnipotent Queen> The void is no more... The seal has been broken."
                                                                           ), false);
                                                                  }
                                                               }

                                                               if (this.world instanceof ServerLevel _level) {
                                                                  Entity entityToSpawn = new OmnipotentQueenEntity(
                                                                     (EntityType<OmnipotentQueenEntity>)TheStrongestModEntities.OMNIPOTENT_QUEEN.get(), _level
                                                                  );
                                                                  entityToSpawn.moveTo(
                                                                     x + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                                     y + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                                     z + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                                     this.world.getRandom().nextFloat() * 360.0F,
                                                                     0.0F
                                                                  );
                                                                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                                                                     _mobToSpawn.finalizeSpawn(
                                                                        _level,
                                                                        this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()),
                                                                        MobSpawnType.MOB_SUMMONED,
                                                                        null,
                                                                        null
                                                                     );
                                                                  }

                                                                  this.world.addFreshEntity(entityToSpawn);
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
                                                                                       "<God> Ahh. This feeling... It reminds me of something..."
                                                                                    ), false);
                                                                           }
                                                                        }

                                                                        if (this.world instanceof ServerLevel _level) {
                                                                           Entity entityToSpawn = new GodEntity(
                                                                              (EntityType<GodEntity>)TheStrongestModEntities.GOD.get(), _level
                                                                           );
                                                                           entityToSpawn.moveTo(
                                                                              x + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                                              y + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                                              z + (double)Mth.nextInt(RandomSource.create(), -500, 500),
                                                                              this.world.getRandom().nextFloat() * 360.0F,
                                                                              0.0F
                                                                           );
                                                                           if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                                                                              _mobToSpawn.finalizeSpawn(
                                                                                 _level,
                                                                                 this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()),
                                                                                 MobSpawnType.MOB_SUMMONED,
                                                                                 null,
                                                                                 null
                                                                              );
                                                                           }

                                                                           this.world.addFreshEntity(entityToSpawn);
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
                                                                                                "POWERFUL BEINGS HAVE BROKEN THROUGH THE SEAL!!!"
                                                                                             ), false);
                                                                                    }
                                                                                 }

                                                                                 if (!this.world.isClientSide()) {
                                                                                    MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                    if (_mcserv != null) {
                                                                                       _mcserv.getPlayerList()
                                                                                          .broadcastSystemMessage(
                                                                                             Component.literal(
                                                                                                "<Transcendent Soul> WHAT HAVE YOU DONE, PLAYER??!!"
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
                                                                                                         "<Transcendent Soul> YOU'VE SET THEM ALL FREE!!! WHY DID YOU DO THAT??!!"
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
                                                                                                                  "<Omnipotent God> It's okay, transcendent soul. You've been set free too. Join us... Destroy the multiverse together... Wipe out the omniverse... And we'll start of new again."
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
                                                                                                                           "<Transcendent Soul> Never."
                                                                                                                        ), false);
                                                                                                               }
                                                                                                            }

                                                                                                            MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                         }
                                                                                                      })
                                                                                                      .start(this.world, 40);
                                                                                                   MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                }
                                                                                             })
                                                                                             .start(this.world, 40);
                                                                                          MinecraftForge.EVENT_BUS.unregister(this);
                                                                                       }
                                                                                    })
                                                                                    .start(this.world, 40);
                                                                                 MinecraftForge.EVENT_BUS.unregister(this);
                                                                              }
                                                                           })
                                                                           .start(this.world, 40);
                                                                        MinecraftForge.EVENT_BUS.unregister(this);
                                                                     }
                                                                  })
                                                                  .start(this.world, 40);
                                                               MinecraftForge.EVENT_BUS.unregister(this);
                                                            }
                                                         })
                                                         .start(this.world, 40);
                                                      MinecraftForge.EVENT_BUS.unregister(this);
                                                   }
                                                })
                                                .start(this.world, 40);
                                             MinecraftForge.EVENT_BUS.unregister(this);
                                          }
                                       })
                                       .start(this.world, 40);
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
