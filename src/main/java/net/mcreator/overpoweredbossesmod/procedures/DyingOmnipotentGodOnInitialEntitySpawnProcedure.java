package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class DyingOmnipotentGodOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, final Entity entity) {
      if (entity != null) {
         if (world instanceof ServerLevel _level) {
            _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 20, 10.0, 10.0, 10.0, 1.0);
         }

         if (world instanceof ServerLevel _level) {
            LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
            entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
            entityToSpawn.setVisualOnly(false);
            _level.addFreshEntity(entityToSpawn);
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
                     _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 20, 10.0, 10.0, 10.0, 1.0);
                  }

                  if (this.world instanceof Level _level && !_level.isClientSide()) {
                     _level.explode(null, x, y, z, 4.0F, Level.ExplosionInteraction.TNT);
                  }

                  if (this.world instanceof ServerLevel _level) {
                     LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                     entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                     entityToSpawn.setVisualOnly(false);
                     _level.addFreshEntity(entityToSpawn);
                  }

                  if (!this.world.isClientSide()) {
                     MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                     if (_mcserv != null) {
                        _mcserv.getPlayerList()
                           .broadcastSystemMessage(Component.literal("<Omnipotent God> No, the energy... It's leaking outside of me!!!"), false);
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
                              _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 20, 10.0, 10.0, 10.0, 1.0);
                           }

                           if (this.world instanceof ServerLevel _level) {
                              LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                              entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                              entityToSpawn.setVisualOnly(false);
                              _level.addFreshEntity(entityToSpawn);
                           }

                           if (!this.world.isClientSide()) {
                              MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                              if (_mcserv != null) {
                                 _mcserv.getPlayerList()
                                    .broadcastSystemMessage(Component.literal("<Omnipotent God> MORTAL, WHAT HAVE YOU DO...."), false);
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
                                       _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 20, 10.0, 10.0, 10.0, 1.0);
                                    }

                                    if (this.world instanceof ServerLevel _level) {
                                       LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                       entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                       entityToSpawn.setVisualOnly(false);
                                       _level.addFreshEntity(entityToSpawn);
                                    }

                                    if (!this.world.isClientSide()) {
                                       MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                       if (_mcserv != null) {
                                          _mcserv.getPlayerList()
                                             .broadcastSystemMessage(Component.literal("<Omnipotent God> ... I... Like this feeling."), false);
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
                                                _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 20, 10.0, 10.0, 10.0, 1.0);
                                             }

                                             if (this.world instanceof ServerLevel _level) {
                                                LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                entityToSpawn.setVisualOnly(false);
                                                _level.addFreshEntity(entityToSpawn);
                                             }

                                             entity.setSecondsOnFire(5);
                                             if (!this.world.isClientSide()) {
                                                MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                if (_mcserv != null) {
                                                   _mcserv.getPlayerList()
                                                      .broadcastSystemMessage(
                                                         Component.literal("<Omnipotent God> After living for an eternity..."), false);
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
                                                         _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 20, 10.0, 10.0, 10.0, 1.0);
                                                      }

                                                      if (!this.world.isClientSide()) {
                                                         MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                         if (_mcserv != null) {
                                                            _mcserv.getPlayerList()
                                                               .broadcastSystemMessage(
                                                                  Component.literal("<Omnipotent God> I'm finally... Free."), false);
                                                         }
                                                      }

                                                      for (int index0 = 0; index0 < 10; index0++) {
                                                         if (this.world instanceof ServerLevel _level) {
                                                            LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                            entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                            entityToSpawn.setVisualOnly(false);
                                                            _level.addFreshEntity(entityToSpawn);
                                                         }

                                                         if (this.world instanceof ServerLevel _level) {
                                                            LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                            entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                            entityToSpawn.setVisualOnly(false);
                                                            _level.addFreshEntity(entityToSpawn);
                                                         }

                                                         if (this.world instanceof ServerLevel _level) {
                                                            LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                            entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                            entityToSpawn.setVisualOnly(false);
                                                            _level.addFreshEntity(entityToSpawn);
                                                         }

                                                         if (this.world instanceof ServerLevel _level) {
                                                            LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                            entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                            entityToSpawn.setVisualOnly(false);
                                                            _level.addFreshEntity(entityToSpawn);
                                                         }

                                                         if (this.world instanceof ServerLevel _level) {
                                                            LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                            entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                            entityToSpawn.setVisualOnly(false);
                                                            _level.addFreshEntity(entityToSpawn);
                                                         }

                                                         if (this.world instanceof Level _level && !_level.isClientSide()) {
                                                            _level.addFreshEntity(new ExperienceOrb(_level, x, y, z, 21000));
                                                         }

                                                         if (entity instanceof LivingEntity _entity) {
                                                            _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 999999, 255, false, false));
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
                                                            for (int index1 = 0; index1 < 10; index1++) {
                                                               if (this.world instanceof ServerLevel _level) {
                                                                  _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 20, 10.0, 10.0, 10.0, 1.0);
                                                               }

                                                               if (this.world instanceof ServerLevel _level) {
                                                                  LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                                  entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                                  entityToSpawn.setVisualOnly(false);
                                                                  _level.addFreshEntity(entityToSpawn);
                                                               }

                                                               if (this.world instanceof ServerLevel _level) {
                                                                  LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                                  entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                                  entityToSpawn.setVisualOnly(false);
                                                                  _level.addFreshEntity(entityToSpawn);
                                                               }

                                                               if (this.world instanceof ServerLevel _level) {
                                                                  LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                                  entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                                  entityToSpawn.setVisualOnly(false);
                                                                  _level.addFreshEntity(entityToSpawn);
                                                               }

                                                               if (this.world instanceof ServerLevel _level) {
                                                                  LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                                  entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                                  entityToSpawn.setVisualOnly(false);
                                                                  _level.addFreshEntity(entityToSpawn);
                                                               }

                                                               if (this.world instanceof ServerLevel _level) {
                                                                  LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                                  entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                                  entityToSpawn.setVisualOnly(false);
                                                                  _level.addFreshEntity(entityToSpawn);
                                                               }
                                                            }

                                                            this.world.getLevelData().setRaining(false);
                                                            if (this.world instanceof Level _level && !_level.isClientSide()) {
                                                               _level.addFreshEntity(new ExperienceOrb(_level, x, y, z, 2100000000));
                                                            }

                                                            if (entity instanceof LivingEntity _entity) {
                                                               _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 999999, 255, false, false));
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
                                                                  if (!entity.level().isClientSide()) {
                                                                     entity.discard();
                                                                  }

                                                                  MinecraftForge.EVENT_BUS.unregister(this);
                                                               }
                                                            }).start(this.world, 40);
                                                            MinecraftForge.EVENT_BUS.unregister(this);
                                                         }
                                                      }).start(this.world, 100);
                                                      MinecraftForge.EVENT_BUS.unregister(this);
                                                   }
                                                })
                                                .start(this.world, 100);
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
