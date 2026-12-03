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

public class DestroyDimensionProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, final Entity entity) {
      if (entity != null) {
         if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD) == Level.OVERWORLD) {
            TheStrongestModVariables.MapVariables.get(world).IsDimensionBeingDestroyed = true;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> It's time..."), false);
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
                           _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> The overworld... Will end."), false);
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
                                    _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> Goodbye."), false);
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
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> Next, the nether."), false);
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
                              .broadcastSystemMessage(Component.literal("<Omnipotent God> The fabric of spacetime here will now crumble..."), false);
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
                                    _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> The end."), false);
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
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> The end shall be destroyed."), false);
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
                                 Component.literal("<Omnipotent God> The Ender Dragon is too weak. This dimension is too weak."), false);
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
                                    _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> I'll end it right here."), false);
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
                        Component.literal("<Omnipotent God> You know what? All this, being contained in the Abyss has done nothing."), false);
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
                                    "<Omnipotent God> Transcendent God... The Creator... The Destroyer... The Box... The Paradox. They'll all regret it."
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
                                             "<Omnipotent God> They'll all regret sealing me into the Abyss. So be it. I'll undo their hard work. You? No one cares about you. I'll destroy all of creation now, so say goodbye to this... Omniverse."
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
                                                .broadcastSystemMessage(Component.literal("<Omnipotent God> At last. Some peace."), false);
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
                                                               "§c<The Destroyer> Omnipotent God? You destroyed creation itself. You're going to anger The Creator. I don't care what happens then, weakling."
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
                                                                     Component.literal("<Omnipotent God> Who'd you call weakling?"), false);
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
                                                                                 "§c<The Destroyer> You, Omnipotent God. And you, player. You too."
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
                                                                                          "§c<The Destroyer> You're lucky, Omnipotent God. So incredibly lucky, that the Transcendent Soul has sealed himself."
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
                                                                                                   "§c<The Destroyer> You're lucky that it was me that found you, instead of any other Pillar of Creation. I prefer destruction over creation. I guess I should say a little \"thanks\" for destroying creation."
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
                                                                                                            "<Omnipotent God> Don't care, Destroyer. I don't care what you like or what you prefer. If you like destruction so much, I could destroy you."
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
                                                                                                                     "§c<The Destroyer> ...Right. I forgot you weren't beyond Omniscient. Whatever. I'm leaving. Goodbye."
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
                                                                                                                              "<Omnipotent God> Just you and me now, player."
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

         if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)
            == ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:the_first"))) {
            TheStrongestModVariables.MapVariables.get(world).IsDimensionBeingDestroyed = true;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<Omnipotent God> You know what? All this, being contained in the Abyss has done nothing."), false);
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
                                    "<Omnipotent God> Transcendent God... The Creator... The Destroyer... The Box... The Paradox. They'll all regret it."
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
                                             "<Omnipotent God> They'll all regret sealing me into the Abyss. So be it. I'll undo their hard work. You? No one cares about you. I'll destroy all of creation now, so say goodbye to this... Omniverse."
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
                                                .broadcastSystemMessage(Component.literal("<Omnipotent God> At last. Some peace."), false);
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
                                                               "§c<The Destroyer> Omnipotent God? You destroyed creation itself. You're going to anger The Creator. I don't care what happens then, weakling."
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
                                                                     Component.literal("<Omnipotent God> Who'd you call weakling?"), false);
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
                                                                                 "§c<The Destroyer> You, Omnipotent God. And you, player. You too."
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
                                                                                          "§c<The Destroyer> You're lucky, Omnipotent God. So incredibly lucky, that the Transcendent Soul has sealed himself."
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
                                                                                                   "§c<The Destroyer> You're lucky that it was me that found you, instead of any other Pillar of Creation. I prefer destruction over creation. I guess I should say a little \"thanks\" for destroying creation."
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
                                                                                                            "<Omnipotent God> Don't care, Destroyer. I don't care what you like or what you prefer. If you like destruction so much, I could destroy you."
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
                                                                                                                     "§c<The Destroyer> ...Right. I forgot you weren't beyond Omniscient. Whatever. I'm leaving. Goodbye."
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
                                                                                                                              "<Omnipotent God> Just you and me now, player."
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

         if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)
            == ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:the_gateway"))) {
            TheStrongestModVariables.MapVariables.get(world).IsDimensionBeingDestroyed = true;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<Omnipotent God> You know what? All this, being contained in the Abyss has done nothing."), false);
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
                                    "<Omnipotent God> Transcendent God... The Creator... The Destroyer... The Box... The Paradox. They'll all regret it."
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
                                             "<Omnipotent God> They'll all regret sealing me into the Abyss. So be it. I'll undo their hard work. You? No one cares about you. I'll destroy all of creation now, so say goodbye to this... Omniverse."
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
                                                .broadcastSystemMessage(Component.literal("<Omnipotent God> At last. Some peace."), false);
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
                                                               "§c<The Destroyer> Omnipotent God? You destroyed creation itself. You're going to anger The Creator. I don't care what happens then, weakling."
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
                                                                     Component.literal("<Omnipotent God> Who'd you call weakling?"), false);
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
                                                                                 "§c<The Destroyer> You, Omnipotent God. And you, player. You too."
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
                                                                                          "§c<The Destroyer> You're lucky, Omnipotent God. So incredibly lucky, that the Transcendent Soul has sealed himself."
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
                                                                                                   "§c<The Destroyer> You're lucky that it was me that found you, instead of any other Pillar of Creation. I prefer destruction over creation. I guess I should say a little \"thanks\" for destroying creation."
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
                                                                                                            "<Omnipotent God> Don't care, Destroyer. I don't care what you like or what you prefer. If you like destruction so much, I could destroy you."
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
                                                                                                                     "§c<The Destroyer> ...Right. I forgot you weren't beyond Omniscient. Whatever. I'm leaving. Goodbye."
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
                                                                                                                              "<Omnipotent God> Just you and me now, player."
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

         if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)
            == ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:the_celestial_dimension"))) {
            TheStrongestModVariables.MapVariables.get(world).IsDimensionBeingDestroyed = true;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<Omnipotent God> You know what? All this, being contained in the Abyss has done nothing."), false);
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
                                    "<Omnipotent God> Transcendent God... The Creator... The Destroyer... The Box... The Paradox. They'll all regret it."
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
                                             "<Omnipotent God> They'll all regret sealing me into the Abyss. So be it. I'll undo their hard work. You? No one cares about you. I'll destroy all of creation now, so say goodbye to this... Omniverse."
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
                                                .broadcastSystemMessage(Component.literal("<Omnipotent God> At last. Some peace."), false);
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
                                                               "§c<The Destroyer> Omnipotent God? You destroyed creation itself. You're going to anger The Creator. I don't care what happens then, weakling."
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
                                                                     Component.literal("<Omnipotent God> Who'd you call weakling?"), false);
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
                                                                                 "§c<The Destroyer> You, Omnipotent God. And you, player. You too."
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
                                                                                          "§c<The Destroyer> You're lucky, Omnipotent God. So incredibly lucky, that the Transcendent Soul has sealed himself."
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
                                                                                                   "§c<The Destroyer> You're lucky that it was me that found you, instead of any other Pillar of Creation. I prefer destruction over creation. I guess I should say a little \"thanks\" for destroying creation."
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
                                                                                                            "<Omnipotent God> Don't care, Destroyer. I don't care what you like or what you prefer. If you like destruction so much, I could destroy you."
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
                                                                                                                     "§c<The Destroyer> ...Right. I forgot you weren't beyond Omniscient. Whatever. I'm leaving. Goodbye."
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
                                                                                                                              "<Omnipotent God> Just you and me now, player."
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
