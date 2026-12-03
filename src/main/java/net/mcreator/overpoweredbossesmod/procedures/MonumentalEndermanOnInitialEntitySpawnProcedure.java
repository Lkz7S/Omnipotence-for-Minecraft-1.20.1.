package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class MonumentalEndermanOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 999999, 250000000, false, false));
         }

         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Monumental Enderman> I am the king of the end."), false);
            }
         }

         for (int index0 = 0; index0 < 10; index0++) {
            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
               entityToSpawn.moveTo(
                  x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                  y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                  z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                  world.getRandom().nextFloat() * 360.0F,
                  0.0F
               );
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
               entityToSpawn.moveTo(
                  x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                  y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                  z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                  world.getRandom().nextFloat() * 360.0F,
                  0.0F
               );
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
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
                  if (this.world instanceof ServerLevel _level) {
                     Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
                     entityToSpawn.moveTo(
                        x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                        y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                        z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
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
                           if (this.world instanceof ServerLevel _level) {
                              Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
                              entityToSpawn.moveTo(
                                 x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                 y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                 z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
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
                                    if (this.world instanceof ServerLevel _level) {
                                       Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
                                       entityToSpawn.moveTo(
                                          x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                          y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                          z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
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
                                             if (this.world instanceof ServerLevel _level) {
                                                Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
                                                entityToSpawn.moveTo(
                                                   x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                   y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                   z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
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
                                                      if (this.world instanceof ServerLevel _level) {
                                                         Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
                                                         entityToSpawn.moveTo(
                                                            x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                            y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                            z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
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
                                                               if (this.world instanceof ServerLevel _level) {
                                                                  Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
                                                                  entityToSpawn.moveTo(
                                                                     x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                                     y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                                     z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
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
                                                                        if (this.world instanceof ServerLevel _level) {
                                                                           Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
                                                                           entityToSpawn.moveTo(
                                                                              x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                                              y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                                              z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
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
                                                                                 if (this.world instanceof ServerLevel _level) {
                                                                                    Entity entityToSpawn = new EndCrystal(EntityType.END_CRYSTAL, _level);
                                                                                    entityToSpawn.moveTo(
                                                                                       x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                                                       y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                                                                       z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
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
