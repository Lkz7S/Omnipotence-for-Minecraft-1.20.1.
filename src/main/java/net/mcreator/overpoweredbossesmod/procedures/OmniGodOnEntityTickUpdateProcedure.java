package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.entity.GiantAsteroidEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentHeartEntity;
import net.mcreator.overpoweredbossesmod.entity.SupergiantAsteroidEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class OmniGodOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, Entity entity) {
      if (entity != null) {
         double xdifference = 0.0;
         double zdifference = 0.0;
         TheStrongestModVariables.WorldVariables.get(world).OmnipotentAttacks++;
         TheStrongestModVariables.WorldVariables.get(world).syncData(world);
         ExplosionsEverywhereProcedure.execute(world, x, y, z);
         world.getLevelData().setRaining(true);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 10000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.HEAL, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 1000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 60, Integer.MAX_VALUE, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 5000, false, false));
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
               && !(entityiterator instanceof OmniGodEntity)) {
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

         if (TheStrongestModVariables.WorldVariables.get(world).OmnipotentAttacks % 500.0 == 66.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> Ahh... I miss this feeling."), false);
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
                                 Component.literal("<Omnipotent God> My aura being so powerful... I can destroy anything around me..."), false);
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
                                          Component.literal("<Omnipotent God> I can destroy ANYTHING in a five-block radius... Even bedrock."), false);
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
                                                      "<Omnipotent God> As well as that, anything in a sixty block radius will continuously explode."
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

         if (TheStrongestModVariables.WorldVariables.get(world).OmnipotentAttacks % 100.0 == 66.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> Water really is a pain."), false);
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
                                 Component.literal("<Omnipotent God> It prevents all these explosions around me from doing what they want."), false);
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
                                          Component.literal("<Omnipotent God> So I guess I'll just get rid of it... Heheheh..."), false);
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
                                                      "<Omnipotent God> Oh great. Some of the lava and water might've fused with the water, and became obsidian..."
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
                                                               "<Omnipotent God> Obsidian is even harder to destroy than water. Fine, I'll do it myself with TRUE destruction."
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
                        .start(this.world, 60);
                     MinecraftForge.EVENT_BUS.unregister(this);
                  }
               })
               .start(world, 60);
            xdifference = -30.0;
            zdifference = -30.0;

            for (int index0 = 0; index0 < 30; index0++) {
               zdifference++;
               xdifference = -30.0;

               for (int index1 = 0; index1 < 30; index1++) {
                  world.setBlock(BlockPos.containing(x + ++xdifference, y + 10.0, z + zdifference), Blocks.LAVA.defaultBlockState(), 3);
               }
            }
         }

         if (TheStrongestModVariables.WorldVariables.get(world).OmnipotentAttacks % 500.0 == 490.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<Omnipotent God> What you, \"players\", call \"omnipotent\", is \"creative mode\" isn't it?"), false);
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
                                    "<Omnipotent God> Although I can sense that \"spectator mode\" is also invincible... Or that's what you thought."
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
                                             "<Omnipotent God> You, selfish beings. Bringing me into this world, so that you can watch me destroy everything..."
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
                                                .broadcastSystemMessage(Component.literal("<Omnipotent God> While you stay unharmed."), false);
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
                                                            Component.literal("<Omnipotent God> You know I can't let that happen."), false);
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
                                                                     Component.literal("<Omnipotent God> I'll punish you all, players."), false);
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
                                                                              Component.literal("<Omnipotent God> Come here."), false);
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
                                                                                       Component.literal("<Omnipotent God> I said... COME HERE."), false);
                                                                              }
                                                                           }

                                                                           OmniGodKillPlayersProcedure.execute(this.world, x, y, z);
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

         if (TheStrongestModVariables.WorldVariables.get(world).OmnipotentAttacks % 300.0 == 250.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal(
                           "<Omnipotent God> You don't need anything in your inventory. In fact, as this multiverse is going to end anyway, why does anyone need anything anymore?"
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
                                 Component.literal("<Omnipotent God> That's right. I'll erase everything from your inventories."), false);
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
                           for (Entity entityiterator : new ArrayList<Entity>(this.world.players())) {
                              if (entityiterator instanceof Player _player) {
                                 _player.getInventory().clearContent();
                              }
                           }

                           MinecraftForge.EVENT_BUS.unregister(this);
                        }
                     }).start(this.world, 60);
                     MinecraftForge.EVENT_BUS.unregister(this);
                  }
               })
               .start(world, 60);
         }

         if (TheStrongestModVariables.WorldVariables.get(world).OmnipotentAttacks % 500.0 == 333.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(Component.literal("<Omnipotent God> I'll just show you one infinitesimal of my true power."), false);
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
                                 Component.literal("<Omnipotent God> It's quite stormy. Lots of rain. I'll add a few meteors into this storm. Why not?"), false);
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
                              for (int index2 = 0; index2 < 50; index2++) {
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
                                                .broadcastSystemMessage(
                                                   Component.literal("<Omnipotent God> And here comes the finale... The biggest meteor in this universe."), false);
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

         if (TheStrongestModVariables.WorldVariables.get(world).OmnipotentAttacks % 10000.0 == 9999.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("---THE OMNIPOTENT GOD IS ABSORBING DARK ENERGY---"), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<Omnipotent God> This dark energy isn't even close to the amount of power I want. Whatever."), false);
               }
            }

            TheStrongestModVariables.WorldVariables.get(world).OmnipotentAttacks = 0.0;
            TheStrongestModVariables.WorldVariables.get(world).syncData(world);
            DestroyDimensionProcedure.execute(world, x, y, z, entity);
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
         TheStrongestModVariables.MapVariables.get(world).WitherGodHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).AncientGuardianHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).WorldEnderHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).FinalDragonHPLeft = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
      }
   }
}
