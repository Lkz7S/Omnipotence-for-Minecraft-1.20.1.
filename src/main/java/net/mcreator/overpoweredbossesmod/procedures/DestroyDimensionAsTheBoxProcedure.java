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

public class DestroyDimensionAsTheBoxProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, final Entity entity) {
      if (entity != null) {
         if ((world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD) == Level.OVERWORLD) {
            TheStrongestModVariables.MapVariables.get(world).IsDimensionBeingDestroyed = true;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§9<The Box> The overworld is nothing but an atom."), false);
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
                              .broadcastSystemMessage(Component.literal("§9<The Box> It shouldn't hurt much to destroy it, would it?"), false);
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
                                          Component.literal("§9<The Box> Although I thought I already destroyed it earlier... Whatever. Goodbye."), false);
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
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§9<The Box> Do you mind if I destroy the nether?"), false);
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
                           _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§9<The Box> Doesn't matter."), false);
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
                                    _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§9<The Box> Goodbye."), false);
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
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§9<The Box> The end is the smallest dimension of them all."), false);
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
                                 Component.literal("§9<The Box> Maybe even the size of a proton compared to the others."), false);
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
                                       .broadcastSystemMessage(Component.literal("§9<The Box> Shouldn't matter if I destroyed it."), false);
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
                     .broadcastSystemMessage(Component.literal("§9<The Box> Creation itself is a mistake, the Omnipotent God was right."), false);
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
                                 Component.literal("§9<The Box> We'll have to destroy everything, and start from scratch."), false);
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
                                          Component.literal("§9<The Box> Goodbye, mortal. I'll be back in a few decillion years to recreate everything."), false);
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
                                             _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("§c<The Destroyer> ..."), false);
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
                                                            Component.literal("§e<The Creator> What have you done, Destroyer?"), false);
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
                                                                     Component.literal("§c<The Destroyer> Peace... At last."), false);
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
                                                                                 "§e<The Creator> Even me, a beyond omniscient being couldn't predict this... I was seeing the future completely differently."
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
                                                                                          "§c<The Destroyer> Creator, don't you think this is better?"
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
                                                                                                            "§c<The Destroyer> I'd rather have nothing exist. Complete balance over everything. Do you know why there's balance across everything? Because there is nothing to balance."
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
                                                                                                                     "§e<The Creator> You, beyong omnipotent being could've found ANY WAY around destroying everything, but why did you choose THIS??!!"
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
                                                                                                                              "§c<The Destroyer> ... Why not? It was going to happen in the next rayo(72912^40731) years anyway."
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
                                                                                                                           if ((float)this.ticks
                                                                                                                              >= this.waitTicks) {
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
                                                                                                                                       "§e<The Creator> Because of you, I have to rebuild everything, destroyer."
                                                                                                                                    ), false);
                                                                                                                           }
                                                                                                                        }

                                                                                                                        (new Object() {
                                                                                                                              private int ticks = 0;
                                                                                                                              private float waitTicks;
                                                                                                                              private LevelAccessor world;

                                                                                                                              public void start(
                                                                                                                                 LevelAccessor world,
                                                                                                                                 int waitTicks
                                                                                                                              ) {
                                                                                                                                 this.waitTicks = (float)waitTicks;
                                                                                                                                 MinecraftForge.EVENT_BUS
                                                                                                                                    .register(this);
                                                                                                                                 this.world = world;
                                                                                                                              }

                                                                                                                              @SubscribeEvent
                                                                                                                              public void tick(
                                                                                                                                 ServerTickEvent event
                                                                                                                              ) {
                                                                                                                                 if (event.phase == Phase.END) {
                                                                                                                                    this.ticks++;
                                                                                                                                    if ((float)this.ticks
                                                                                                                                       >= this.waitTicks) {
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
                                                                                                                                                "§c<The Destroyer> Well then, while you're at it, make it a little more \"accurate\" and \"balanced\" without so many logical flaws or paradoxes, ok? Because of that, the Paradox had a hard time with logic."
                                                                                                                                             ), false);
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 MinecraftForge.EVENT_BUS
                                                                                                                                    .unregister(this);
                                                                                                                              }
                                                                                                                           })
                                                                                                                           .start(this.world, 20);
                                                                                                                        MinecraftForge.EVENT_BUS
                                                                                                                           .unregister(this);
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
                        .start(this.world, 40);
                     MinecraftForge.EVENT_BUS.unregister(this);
                  }
               })
               .start(world, 100);
         }
      }
   }
}
