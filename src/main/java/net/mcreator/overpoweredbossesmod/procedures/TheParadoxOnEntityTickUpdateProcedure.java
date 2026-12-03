package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.entity.GiantAsteroidEntity;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentHeartEntity;
import net.mcreator.overpoweredbossesmod.entity.SupergiantAsteroidEntity;
import net.mcreator.overpoweredbossesmod.entity.TheCreatorEntity;
import net.mcreator.overpoweredbossesmod.entity.TheDestroyerEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class TheParadoxOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, Entity entity) {
      if (entity != null) {
         double xdifference = 0.0;
         double zdifference = 0.0;
         TheStrongestModVariables.MapVariables.get(world).ParadoxMoves++;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         ExplosionsEverywhereProcedure.execute(world, x, y, z);
         world.getLevelData().setRaining(true);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, Integer.MAX_VALUE, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.HEAL, 60, Integer.MAX_VALUE, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, Integer.MAX_VALUE, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, Integer.MAX_VALUE, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60, Integer.MAX_VALUE, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 60, Integer.MAX_VALUE, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, Integer.MAX_VALUE, false, false));
         }

         TotalAnnihilationProcedure.execute(world, x, y, z);
         Vec3 _center = new Vec3(x, y, z);

         for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(500.0), e -> true)
            .stream()
            .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
            .collect(Collectors.toList())) {
            if (entity != entityiterator
               && !(entityiterator instanceof GiantAsteroidEntity)
               && !(entityiterator instanceof SupergiantAsteroidEntity)
               && !(entityiterator instanceof OmnipotentHeartEntity)
               && !(entityiterator instanceof TheTranscendentSoulEntity)
               && !(entityiterator instanceof TheTranscendentGodEntity)
               && !(entityiterator instanceof Player)
               && !(entityiterator instanceof TheCreatorEntity)
               && !(entityiterator instanceof TheDestroyerEntity)) {
               if (entityiterator instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 5000, false, false));
               }

               if (entityiterator instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 5000, false, false));
               }

               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               entityiterator.hurt(entityiterator.damageSources().generic(), 1.0E8F);
               entityiterator.hurt(entityiterator.damageSources().inFire(), 1.0E8F);
               entityiterator.hurt(entityiterator.damageSources().lightningBolt(), 1.0E8F);
               entityiterator.hurt(entityiterator.damageSources().onFire(), 1.0E8F);
               entityiterator.hurt(entityiterator.damageSources().lava(), 1.0E8F);
               entityiterator.hurt(entityiterator.damageSources().hotFloor(), 1.0E8F);
               entityiterator.hurt(entityiterator.damageSources().inWall(), 1.0E8F);
               entityiterator.hurt(entityiterator.damageSources().cramming(), 1.0E8F);
               entityiterator.hurt(entityiterator.damageSources().drown(), 1.0E8F);
               if (!entityiterator.level().isClientSide()) {
                  entityiterator.discard();
               }

               entityiterator.clearFire();
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).ParadoxMoves % 500.0 == 66.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> To think a weak mortal like you..."), false);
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
                              .broadcastSystemMessage(Component.literal("§5<The Paradox> Would come to defeat the Omnipotent God."), false);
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
                                             "§5<The Paradox> Weak. You. Omnipotent God. Wither God. Final Dragon. Ancient Guardian. World Ender."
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
                                                      "§5<The Paradox> Yo call yourselves \"Omnipotent\" or \"Beyond Omnipotent\", and all you can do is this?"
                                                   ), false);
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
               .start(world, 60);
         }

         if (TheStrongestModVariables.MapVariables.get(world).ParadoxMoves % 500.0 == 390.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> Huh."), false);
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
                              .broadcastSystemMessage(Component.literal("§5<The Paradox> \"Creative Mode\" players can't just run away."), false);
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
                                    _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> Selfish."), false);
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
                                                   Component.literal("§5<The Paradox> Now I understand why the Omnipotent God hated you so much."), false);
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
                                                         .broadcastSystemMessage(Component.literal("§5<The Paradox> I'll kill you."), false);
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
                                                                     Component.literal("§5<The Paradox> Do you want to feel \"Absolute Infinite\" damage?"), false);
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
                                                                              Component.literal("§5<The Paradox> No... I'll go beyond that."), false);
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
                                                                                       Component.literal("§5<The Paradox> Let's have some fun, shall we?"), false);
                                                                              }
                                                                           }

                                                                           ParadoxKillPlayersProcedure.execute(this.world, x, y, z);
                                                                           MinecraftForge.EVENT_BUS.unregister(this);
                                                                        }
                                                                     })
                                                                     .start(this.world, 100);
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

         if (TheStrongestModVariables.MapVariables.get(world).ParadoxMoves % 300.0 == 250.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> There. All gone."), false);
               }
            }

            for (Entity entityiteratorx : new ArrayList<Entity>(world.players())) {
               if (entityiteratorx instanceof Player _player) {
                  _player.getInventory().clearContent();
               }
            }
         }

         if (TheStrongestModVariables.WorldVariables.get(world).OmnipotentAttacks % 500.0 == 333.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> I might have fun with this place."), false);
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
                                 Component.literal("§5<The Paradox> Just a few giant meteors from outer space. Nothing much, really."), false);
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
                              for (int index0 = 0; index0 < 60; index0++) {
                                 LevelAccessor entityToSpawn = this.world;
                                 if (entityToSpawn instanceof ServerLevel) {
                                    ServerLevel _level = (ServerLevel)entityToSpawn;
                                    Entity entityToSpawnx = new GiantAsteroidEntity(
                                       (EntityType<GiantAsteroidEntity>)TheStrongestModEntities.GIANT_ASTEROID.get(), _level
                                    );
                                    entityToSpawnx.moveTo(
                                       x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                       y + (double)Mth.nextInt(RandomSource.create(), 100, 500),
                                       z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                                       this.world.getRandom().nextFloat() * 360.0F,
                                       0.0F
                                    );
                                    if (entityToSpawnx instanceof Mob _mobToSpawn) {
                                       _mobToSpawn.finalizeSpawn(_level, this.world.getCurrentDifficultyAt(entityToSpawnx.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                                    }

                                    this.world.addFreshEntity(entityToSpawnx);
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
                                                .broadcastSystemMessage(Component.literal("§5<The Paradox> How do you like the view?"), false);
                                          }
                                       }

                                       if (this.world instanceof ServerLevel _level) {
                                          Entity entityToSpawn = new SupergiantAsteroidEntity(
                                             (EntityType<SupergiantAsteroidEntity>)TheStrongestModEntities.SUPERGIANT_ASTEROID.get(), _level
                                          );
                                          entityToSpawn.moveTo(
                                             x, y + (double)Mth.nextInt(RandomSource.create(), 500, 1000), z, this.world.getRandom().nextFloat() * 360.0F, 0.0F
                                          );
                                          if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                                             _mobToSpawn.finalizeSpawn(_level, this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                                          }

                                          this.world.addFreshEntity(entityToSpawn);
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
               .start(world, 60);
         }

         if (TheStrongestModVariables.MapVariables.get(world).ParadoxMoves % 5000.0 == 4999.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("---THE PARADOX IS ABSORBING ALL THE DARK ENERGY---"), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> Well, I guess this dimension can end now."), false);
               }
            }

            TheStrongestModVariables.MapVariables.get(world).ParadoxMoves = 0.0;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            DestroyDimensionAsTheParadoxProcedure.execute(world, x, y, z, entity);
         }

         if (world instanceof ServerLevel _level) {
            _level.getServer()
               .getCommands()
               .performPrefixedCommand(
                  new CommandSourceStack(
                        CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null
                     )
                     .withSuppressedOutput(),
                  "kill @e[type=item]"
               );
         }

         TheStrongestModVariables.MapVariables.get(world).DoesExistAncientGuardian = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesExistWitherGod = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesExistFinalDragon = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesExistOmniGod = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).WitherGodHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).AncientGuardianHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).WorldEnderHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).FinalDragonHPLeft = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).OmniGodHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart = 0.0;
         TheStrongestModVariables.WorldVariables.get(world).syncData(world);
      }
   }
}
