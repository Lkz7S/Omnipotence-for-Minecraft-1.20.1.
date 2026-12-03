package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class DestroyDimensionAsTheParadoxProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, final Entity entity) {
      if (entity != null) {
         if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD) == Level.OVERWORLD) {
            TheStrongestModVariables.MapVariables.get(world).IsDimensionBeingDestroyed = true;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("§5<The Paradox> Hm. Just realized, you're going to destroy all of creation."), false);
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
                     TheStrongestModVariables.MapVariables.get(this.world).IsOverworldDestroyed = true;
                     TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                     if (!this.world.isClientSide()) {
                        MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                        if (_mcserv != null) {
                           _mcserv.getPlayerList()
                              .broadcastSystemMessage(
                                 Component.literal("§5<The Paradox> Apparently, the only way for me to stop it is to destroy this dimension."), false);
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
                                       .broadcastSystemMessage(Component.literal("§5<The Paradox> That is enough to defeat you. Goodbye."), false);
                                 }
                              }

                              TheStrongestModVariables.MapVariables.get(this.world).IsDimensionBeingDestroyed = false;
                              TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                              Vec3 _center = new Vec3(x, y, z);

                              for (Entity entityiterator : this.world
                                 .getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(50000.0), e -> true)
                                 .stream()
                                 .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
                                 .collect(Collectors.toList())) {
                                 if (entityiterator != entity) {
                                    entityiterator.clearFire();
                                    if (!(entityiterator instanceof Player) && !(entityiterator instanceof ServerPlayer) && !entityiterator.level().isClientSide()) {
                                       entityiterator.discard();
                                    }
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
                                       Vec3 _center = new Vec3(x, y, z);

                                       for (Entity entityiterator : this.world
                                          .getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(50000.0), e -> true)
                                          .stream()
                                          .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
                                          .collect(Collectors.toList())) {
                                          if (!TheStrongestModVariables.MapVariables.get(this.world).IsNetherDestroyed) {
                                             if (entityiterator instanceof ServerPlayer) {
                                                ServerPlayer _player = (ServerPlayer)entityiterator;
                                                if (!_player.level().isClientSide()) {
                                                   ResourceKey<Level> destinationType = Level.NETHER;
                                                   if (_player.level().dimension() == destinationType) {
                                                      return;
                                                   }

                                                   ServerLevel nextLevel = _player.server.getLevel(destinationType);
                                                   if (nextLevel != null) {
                                                      _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                                      _player.teleportTo(
                                                         nextLevel,
                                                         _player.getX(),
                                                         _player.getY(),
                                                         _player.getZ(),
                                                         _player.getYRot(),
                                                         _player.getXRot()
                                                      );
                                                      _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                                      for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                         _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                                      }

                                                      _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                                   }
                                                }
                                             }
                                          } else if (!TheStrongestModVariables.MapVariables.get(this.world).IsEndDestroyed) {
                                             if (entityiterator instanceof ServerPlayer _player && !_player.level().isClientSide()) {
                                                ResourceKey<Level> destinationTypex = Level.END;
                                                if (_player.level().dimension() == destinationTypex) {
                                                   return;
                                                }

                                                ServerLevel nextLevel = _player.server.getLevel(destinationTypex);
                                                if (nextLevel != null) {
                                                   _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                                   _player.teleportTo(
                                                      nextLevel,
                                                      _player.getX(),
                                                      _player.getY(),
                                                      _player.getZ(),
                                                      _player.getYRot(),
                                                      _player.getXRot()
                                                   );
                                                   _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                                   for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                      _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                                   }

                                                   _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                                }
                                             }
                                          } else if (entityiterator instanceof ServerPlayer _player && !_player.level().isClientSide()) {
                                             ResourceKey<Level> destinationTypexx = ResourceKey.create(
                                                Registries.DIMENSION, new ResourceLocation("the_strongest:cosmic_dimension")
                                             );
                                             if (_player.level().dimension() == destinationTypexx) {
                                                return;
                                             }

                                             ServerLevel nextLevel = _player.server.getLevel(destinationTypexx);
                                             if (nextLevel != null) {
                                                _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                                _player.teleportTo(
                                                   nextLevel,
                                                   _player.getX(),
                                                   _player.getY(),
                                                   _player.getZ(),
                                                   _player.getYRot(),
                                                   _player.getXRot()
                                                );
                                                _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                                for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                   _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                                }

                                                _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                             }
                                          }
                                       }

                                       MinecraftForge.EVENT_BUS.unregister(this);
                                    }
                                 })
                                 .start(this.world, 20);
                              MinecraftForge.EVENT_BUS.unregister(this);
                           }
                        })
                        .start(this.world, 40);
                     MinecraftForge.EVENT_BUS.unregister(this);
                  }
               })
               .start(world, 100);
         }

         if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD) == Level.NETHER) {
            TheStrongestModVariables.MapVariables.get(world).IsDimensionBeingDestroyed = true;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> I never liked the Nether"), false);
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
                     TheStrongestModVariables.MapVariables.get(this.world).IsNetherDestroyed = true;
                     TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                     if (!this.world.isClientSide()) {
                        MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                        if (_mcserv != null) {
                           _mcserv.getPlayerList()
                              .broadcastSystemMessage(
                                 Component.literal(
                                    "§5<The Paradox> Of course though, The Wither God was my favorite, and that was the only reason I didn't destroy the nether."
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
                                          Component.literal("§5<The Paradox> Now that he's gone, I guess I can end it. Bye."), false);
                                 }
                              }

                              TheStrongestModVariables.MapVariables.get(this.world).IsDimensionBeingDestroyed = false;
                              TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                              Vec3 _center = new Vec3(x, y, z);

                              for (Entity entityiterator : this.world
                                 .getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(50000.0), e -> true)
                                 .stream()
                                 .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
                                 .collect(Collectors.toList())) {
                                 if (entityiterator != entity) {
                                    entityiterator.clearFire();
                                    if (!(entityiterator instanceof Player) && !(entityiterator instanceof ServerPlayer) && !entityiterator.level().isClientSide()) {
                                       entityiterator.discard();
                                    }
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
                                       Vec3 _center = new Vec3(x, y, z);

                                       for (Entity entityiterator : this.world
                                          .getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(50000.0), e -> true)
                                          .stream()
                                          .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
                                          .collect(Collectors.toList())) {
                                          if (!TheStrongestModVariables.MapVariables.get(this.world).IsOverworldDestroyed) {
                                             if (entityiterator instanceof ServerPlayer) {
                                                ServerPlayer _player = (ServerPlayer)entityiterator;
                                                if (!_player.level().isClientSide()) {
                                                   ResourceKey<Level> destinationType = Level.OVERWORLD;
                                                   if (_player.level().dimension() == destinationType) {
                                                      return;
                                                   }

                                                   ServerLevel nextLevel = _player.server.getLevel(destinationType);
                                                   if (nextLevel != null) {
                                                      _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                                      _player.teleportTo(
                                                         nextLevel,
                                                         _player.getX(),
                                                         _player.getY(),
                                                         _player.getZ(),
                                                         _player.getYRot(),
                                                         _player.getXRot()
                                                      );
                                                      _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                                      for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                         _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                                      }

                                                      _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                                   }
                                                }
                                             }
                                          } else if (!TheStrongestModVariables.MapVariables.get(this.world).IsEndDestroyed) {
                                             if (entityiterator instanceof ServerPlayer _player && !_player.level().isClientSide()) {
                                                ResourceKey<Level> destinationTypex = Level.END;
                                                if (_player.level().dimension() == destinationTypex) {
                                                   return;
                                                }

                                                ServerLevel nextLevel = _player.server.getLevel(destinationTypex);
                                                if (nextLevel != null) {
                                                   _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                                   _player.teleportTo(
                                                      nextLevel,
                                                      _player.getX(),
                                                      _player.getY(),
                                                      _player.getZ(),
                                                      _player.getYRot(),
                                                      _player.getXRot()
                                                   );
                                                   _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                                   for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                      _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                                   }

                                                   _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                                }
                                             }
                                          } else if (entityiterator instanceof ServerPlayer _player && !_player.level().isClientSide()) {
                                             ResourceKey<Level> destinationTypexx = ResourceKey.create(
                                                Registries.DIMENSION, new ResourceLocation("the_strongest:cosmic_dimension")
                                             );
                                             if (_player.level().dimension() == destinationTypexx) {
                                                return;
                                             }

                                             ServerLevel nextLevel = _player.server.getLevel(destinationTypexx);
                                             if (nextLevel != null) {
                                                _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                                _player.teleportTo(
                                                   nextLevel,
                                                   _player.getX(),
                                                   _player.getY(),
                                                   _player.getZ(),
                                                   _player.getYRot(),
                                                   _player.getXRot()
                                                );
                                                _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                                for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                   _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                                }

                                                _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                             }
                                          }
                                       }

                                       MinecraftForge.EVENT_BUS.unregister(this);
                                    }
                                 })
                                 .start(this.world, 20);
                              MinecraftForge.EVENT_BUS.unregister(this);
                           }
                        })
                        .start(this.world, 40);
                     MinecraftForge.EVENT_BUS.unregister(this);
                  }
               })
               .start(world, 100);
         }

         if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD) == Level.END) {
            TheStrongestModVariables.MapVariables.get(world).IsDimensionBeingDestroyed = true;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> The End is coming to an end."), false);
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
                     TheStrongestModVariables.MapVariables.get(this.world).IsEndDestroyed = true;
                     TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                     if (!this.world.isClientSide()) {
                        MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                        if (_mcserv != null) {
                           _mcserv.getPlayerList()
                              .broadcastSystemMessage(
                                 Component.literal("§5<The Paradox> We already have the Final Universe, so there's no need for the end."), false);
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
                                    _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> Goodbye."), false);
                                 }
                              }

                              TheStrongestModVariables.MapVariables.get(this.world).IsDimensionBeingDestroyed = false;
                              TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                              Vec3 _center = new Vec3(x, y, z);

                              for (Entity entityiterator : this.world
                                 .getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(50000.0), e -> true)
                                 .stream()
                                 .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
                                 .collect(Collectors.toList())) {
                                 if (entityiterator != entity) {
                                    entityiterator.clearFire();
                                    if (!(entityiterator instanceof Player) && !(entityiterator instanceof ServerPlayer) && !entityiterator.level().isClientSide()) {
                                       entityiterator.discard();
                                    }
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
                                       Vec3 _center = new Vec3(x, y, z);

                                       for (Entity entityiterator : this.world
                                          .getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(50000.0), e -> true)
                                          .stream()
                                          .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
                                          .collect(Collectors.toList())) {
                                          if (!TheStrongestModVariables.MapVariables.get(this.world).IsOverworldDestroyed) {
                                             if (entityiterator instanceof ServerPlayer) {
                                                ServerPlayer _player = (ServerPlayer)entityiterator;
                                                if (!_player.level().isClientSide()) {
                                                   ResourceKey<Level> destinationType = Level.OVERWORLD;
                                                   if (_player.level().dimension() == destinationType) {
                                                      return;
                                                   }

                                                   ServerLevel nextLevel = _player.server.getLevel(destinationType);
                                                   if (nextLevel != null) {
                                                      _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                                      _player.teleportTo(
                                                         nextLevel,
                                                         _player.getX(),
                                                         _player.getY(),
                                                         _player.getZ(),
                                                         _player.getYRot(),
                                                         _player.getXRot()
                                                      );
                                                      _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                                      for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                         _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                                      }

                                                      _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                                   }
                                                }
                                             }
                                          } else if (!TheStrongestModVariables.MapVariables.get(this.world).IsNetherDestroyed) {
                                             if (entityiterator instanceof ServerPlayer _player && !_player.level().isClientSide()) {
                                                ResourceKey<Level> destinationTypex = Level.NETHER;
                                                if (_player.level().dimension() == destinationTypex) {
                                                   return;
                                                }

                                                ServerLevel nextLevel = _player.server.getLevel(destinationTypex);
                                                if (nextLevel != null) {
                                                   _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                                   _player.teleportTo(
                                                      nextLevel,
                                                      _player.getX(),
                                                      _player.getY(),
                                                      _player.getZ(),
                                                      _player.getYRot(),
                                                      _player.getXRot()
                                                   );
                                                   _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                                   for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                      _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                                   }

                                                   _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                                }
                                             }
                                          } else if (entityiterator instanceof ServerPlayer _player && !_player.level().isClientSide()) {
                                             ResourceKey<Level> destinationTypexx = ResourceKey.create(
                                                Registries.DIMENSION, new ResourceLocation("the_strongest:cosmic_dimension")
                                             );
                                             if (_player.level().dimension() == destinationTypexx) {
                                                return;
                                             }

                                             ServerLevel nextLevel = _player.server.getLevel(destinationTypexx);
                                             if (nextLevel != null) {
                                                _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
                                                _player.teleportTo(
                                                   nextLevel,
                                                   _player.getX(),
                                                   _player.getY(),
                                                   _player.getZ(),
                                                   _player.getYRot(),
                                                   _player.getXRot()
                                                );
                                                _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

                                                for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                                                   _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
                                                }

                                                _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
                                             }
                                          }
                                       }

                                       MinecraftForge.EVENT_BUS.unregister(this);
                                    }
                                 })
                                 .start(this.world, 20);
                              MinecraftForge.EVENT_BUS.unregister(this);
                           }
                        })
                        .start(this.world, 40);
                     MinecraftForge.EVENT_BUS.unregister(this);
                  }
               })
               .start(world, 100);
         }

         if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)
            == ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:cosmic_dimension"))) {
            TheStrongestModVariables.MapVariables.get(world).IsDimensionBeingDestroyed = true;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal(
                           "§5<The Paradox> This Omniverse... It has too many paradoxes. I prefer the other Godverses and Omniverses, their logic is alot better than this one."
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
                           _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§5<The Paradox> Let's end this Omniverse."), false);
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
                                             "§5<The Paradox> The Minecraft Omniverse has too many flaws and paradoxes. Say goodbye to your home, everyone."
                                          ), false);
                                 }
                              }

                              TheStrongestModVariables.MapVariables.get(this.world).IsAllOfCreationDestroyed = true;
                              TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                              TheStrongestModVariables.MapVariables.get(this.world).IsDimensionBeingDestroyed = false;
                              TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
                              Vec3 _center = new Vec3(x, y, z);

                              for (Entity entityiterator : this.world
                                 .getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(50000.0), e -> true)
                                 .stream()
                                 .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
                                 .collect(Collectors.toList())) {
                                 if (entityiterator != entity) {
                                    entityiterator.clearFire();
                                    if (!(entityiterator instanceof Player) && !(entityiterator instanceof ServerPlayer) && !entityiterator.level().isClientSide()) {
                                       entityiterator.discard();
                                    }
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
                                                .broadcastSystemMessage(Component.literal("§5<The Paradox> Great, it's over."), false);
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
                                                            Component.literal("§e<The Creator> What have you done, Paradox?"), false);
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
                                                                  .broadcastSystemMessage(Component.literal("§5<The Paradox> Hm. Creator."), false);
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
                                                                                 "§e<The Creator> To think you would side with The Destroyer. Her alone was enough. Why did you have to destroy all of creation? Couldn't you have just destroyed the Minecraft Omniverse?"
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
                                                                                          "§5<The Paradox> Yes, I guess I did destroy all of creation, but it may just be better that way."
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
                                                                                                   "§e<The Creator> \"Better\"? Is that the excuse you come up with for going all out against a tiny mortal? You didn't even have to do this. Thanks to you, I have to rebuild everything."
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
                                                                                                            "§5<The Paradox> You should understand. The minecraft omniverse had too many flaws. Creator, you need to focus more on getting the rules and logic right before creating reality."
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
                                                                                                                     "§e<The Creator> And so why did you destroy all of creation, not just the Minecraft Omniverse? Did you, a beyond all-knowing, all-powerful creature really destroy everything because of how you felt fighting a mere player? Do you want to get obliterated?"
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
                                                                                                                              "§5<The Paradox> Fine. I won't do it again."
                                                                                                                           ), false);
                                                                                                                  }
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
                                          .start(this.world, 20);
                                       MinecraftForge.EVENT_BUS.unregister(this);
                                    }
                                 })
                                 .start(this.world, 20);
                              MinecraftForge.EVENT_BUS.unregister(this);
                           }
                        })
                        .start(this.world, 40);
                     MinecraftForge.EVENT_BUS.unregister(this);
                  }
               })
               .start(world, 100);
         }
      }
   }
}
