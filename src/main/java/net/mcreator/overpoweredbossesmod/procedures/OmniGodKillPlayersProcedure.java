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

public class OmniGodKillPlayersProcedure {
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
                                    Component.literal("<Omnipotent God> You really thought you could get away with that, didn't you?"), false);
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
                                                         "<Omnipotent God> How do you like this? Being tossed around in a state where you're supposed to be the ultimate being."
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
                                                                        Component.literal("<Omnipotent God> Death is inevitable... All of you players."), false);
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
                                                                                             "<Omnipotent God> Now... I'm going to ask you one last time..."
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
                                                                                                   Component.literal("<Omnipotent God> COME HERE."), false);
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
                                                                                                            Component.literal(
                                                                                                               "<Omnipotent God> Now... You shall be punished."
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
                                                                                                                        "<Omnipotent God> My powers are boundless."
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
                                                                                                                                 "<Omnipotent God> Have you ever felt how much infinity damage is?"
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
                                                                                                                           MinecraftForge.EVENT_BUS
                                                                                                                              .register(this);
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
                                                                                                                                          "<Omnipotent God> In case you haven't..."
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
                                                                                                                                    if (event.phase
                                                                                                                                       == Phase.END) {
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
                                                                                                                                                   "<Omnipotent God> That's the amount of damage I'm about to deal to you. Let's see if your \"creative mode\" can withstand this."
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
                                                                                                                                             if (event.phase
                                                                                                                                                == Phase.END) {
                                                                                                                                                this.ticks++;
                                                                                                                                                if ((float)this.ticks
                                                                                                                                                   >= this.waitTicks
                                                                                                                                                   )
                                                                                                                                                 {
                                                                                                                                                   this.run();
                                                                                                                                                }
                                                                                                                                             }
                                                                                                                                          }

                                                                                                                                          private void run() {
                                                                                                                                             if (!this.world
                                                                                                                                                .isClientSide()) {
                                                                                                                                                MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                if (_mcserv
                                                                                                                                                   != null) {
                                                                                                                                                   _mcserv.getPlayerList()
                                                                                                                                                      .broadcastSystemMessage(
                                                                                                                                                         Component.literal(
                                                                                                                                                            "<Omnipotent God> DIE."
                                                                                                                                                         ), false);
                                                                                                                                                }
                                                                                                                                             }

                                                                                                                                             for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                this.world
                                                                                                                                                   .players()
                                                                                                                                             )) {
                                                                                                                                                entityiterator.hurt(
                                                                                                                                                   entityiterator.damageSources().fellOutOfWorld(),
                                                                                                                                                   1000.0F
                                                                                                                                                );
                                                                                                                                                entityiterator.hurt(
                                                                                                                                                   entityiterator.damageSources().fellOutOfWorld(),
                                                                                                                                                   1000.0F
                                                                                                                                                );

                                                                                                                                                for (int index0 = 0;
                                                                                                                                                   index0 < 10;
                                                                                                                                                   index0++
                                                                                                                                                ) {
                                                                                                                                                   entityiterator.hurt(
                                                                                                                                                      entityiterator.damageSources().fellOutOfWorld(),
                                                                                                                                                      1.0E9F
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
                                                                                                                                                               new Vec3(
                                                                                                                                                                  x,
                                                                                                                                                                  y,
                                                                                                                                                                  z
                                                                                                                                                               ),
                                                                                                                                                               Vec2.ZERO,
                                                                                                                                                               _level,
                                                                                                                                                               4,
                                                                                                                                                               "",
                                                                                                                                                               Component.literal(
                                                                                                                                                                  ""
                                                                                                                                                               ),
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
                                                                                                                                                               new Vec3(
                                                                                                                                                                  x,
                                                                                                                                                                  y,
                                                                                                                                                                  z
                                                                                                                                                               ),
                                                                                                                                                               Vec2.ZERO,
                                                                                                                                                               _level,
                                                                                                                                                               4,
                                                                                                                                                               "",
                                                                                                                                                               Component.literal(
                                                                                                                                                                  ""
                                                                                                                                                               ),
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
                                                                                                                                                               new Vec3(
                                                                                                                                                                  x,
                                                                                                                                                                  y,
                                                                                                                                                                  z
                                                                                                                                                               ),
                                                                                                                                                               Vec2.ZERO,
                                                                                                                                                               _level,
                                                                                                                                                               4,
                                                                                                                                                               "",
                                                                                                                                                               Component.literal(
                                                                                                                                                                  ""
                                                                                                                                                               ),
                                                                                                                                                               _level.getServer(),
                                                                                                                                                               null
                                                                                                                                                            )
                                                                                                                                                            .withSuppressedOutput(),
                                                                                                                                                         "damage @a 2147483647"
                                                                                                                                                      );
                                                                                                                                                }

                                                                                                                                                for (int index1 = 0;
                                                                                                                                                   index1 < 10;
                                                                                                                                                   index1++
                                                                                                                                                ) {
                                                                                                                                                   if (this.world instanceof ServerLevel _level
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      _level.getServer()
                                                                                                                                                         .getCommands()
                                                                                                                                                         .performPrefixedCommand(
                                                                                                                                                            new CommandSourceStack(
                                                                                                                                                                  CommandSource.NULL,
                                                                                                                                                                  new Vec3(
                                                                                                                                                                     x,
                                                                                                                                                                     y,
                                                                                                                                                                     z
                                                                                                                                                                  ),
                                                                                                                                                                  Vec2.ZERO,
                                                                                                                                                                  _level,
                                                                                                                                                                  4,
                                                                                                                                                                  "",
                                                                                                                                                                  Component.literal(
                                                                                                                                                                     ""
                                                                                                                                                                  ),
                                                                                                                                                                  _level.getServer(),
                                                                                                                                                                  null
                                                                                                                                                               )
                                                                                                                                                               .withSuppressedOutput(),
                                                                                                                                                            "kill @a"
                                                                                                                                                         );
                                                                                                                                                   }

                                                                                                                                                   entityiterator.clearFire();
                                                                                                                                                }
                                                                                                                                             }

                                                                                                                                             MinecraftForge.EVENT_BUS
                                                                                                                                                .unregister(
                                                                                                                                                   this
                                                                                                                                                );
                                                                                                                                          }
                                                                                                                                       })
                                                                                                                                       .start(this.world, 60);
                                                                                                                                    MinecraftForge.EVENT_BUS
                                                                                                                                       .unregister(this);
                                                                                                                                 }
                                                                                                                              })
                                                                                                                              .start(this.world, 60);
                                                                                                                           MinecraftForge.EVENT_BUS
                                                                                                                              .unregister(this);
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
