package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class TheTranscendentSoulOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, Entity entity) {
      if (entity != null) {
         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 1.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", Math.pow(10.0, 100.0));
         entity.getPersistentData().putDouble("nbt_hp_level", 3.0);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 255, false, false));
         }

         TheStrongestModVariables.MapVariables.get(world).TranscendentSoulHPLeft = 1.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesExistTranscendentSoul = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal(
                        "<The Transcendent Soul> I am the Transcendent Soul. I am the strongest being in the omniverse, that surpasses the powers of all omnipotent beings."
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
                  if (!this.world.getEntitiesOfClass(OmniGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()) {
                     if (!this.world.isClientSide()) {
                        MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                        if (_mcserv != null) {
                           _mcserv.getPlayerList()
                              .broadcastSystemMessage(
                                 Component.literal("<The Transcendent Soul> Looks like this world needs some fixing... Isn't that right, omnipotent god?"), false);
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
                                       .broadcastSystemMessage(Component.literal("<Omnipotent God> This voice... The Transcendent Soul??!!"), false);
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
                                             _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<The Transcendent Soul> Indeed."), false);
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
                                                            Component.literal("<Omnipotent God> I thought you died quadrillions of years ago. Guess not..."), false);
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
                                                                        "<The Transcendent Soul> What have you done to this world, Omnipotent God?"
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
                                                                                 "<Omnipotent God> All I did was fix it. But now, there's a new problem. A new flaw. That's you."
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
                                                                                          "<The Transcendent Soul> I'm here to end you, right now."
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
                                                                                                   "<Omnipotent God> End me? As if you could do that. This multiverse will end, and I'll start a new one. That means you must be defeated too, Transcendent Soul."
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
                                                                                                            "<The Transcendent Soul> Try if you can."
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
                                                                                                                     "<Omnipotent God> As you wish..."
                                                                                                                  ), false);
                                                                                                         }
                                                                                                      }

                                                                                                      TheStrongestModVariables.MapVariables.get(this.world).IsDimensionBeingDestroyed = true;
                                                                                                      TheStrongestModVariables.MapVariables.get(this.world)
                                                                                                         .syncData(this.world);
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
                                                                                                                              "<Omnipotent God> I'll end this universe, and destroy you!!!"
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
                                                                                                                                       "<The Transcendent Soul> Enough is enough, Omnipotent God. Stop with your little tricks."
                                                                                                                                    ), false);
                                                                                                                           }
                                                                                                                        }

                                                                                                                        TheStrongestModVariables.MapVariables.get(
                                                                                                                              this.world
                                                                                                                           )
                                                                                                                           .IsDimensionBeingDestroyed = false;
                                                                                                                        TheStrongestModVariables.MapVariables.get(
                                                                                                                              this.world
                                                                                                                           )
                                                                                                                           .syncData(this.world);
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
                                                                                                                                                "<Omnipotent God> Impossible... You stopped my attack... I guess I have to use 1% of my power then..."
                                                                                                                                             ), false);
                                                                                                                                    }
                                                                                                                                 }

                                                                                                                                 Vec3 _center = new Vec3(
                                                                                                                                    x, y, z
                                                                                                                                 );

                                                                                                                                 for (Entity entityiterator : this.world
                                                                                                                                    .getEntitiesOfClass(
                                                                                                                                       Entity.class,
                                                                                                                                       new AABB(
                                                                                                                                             _center, _center
                                                                                                                                          )
                                                                                                                                          .inflate(500.0),
                                                                                                                                       e -> true
                                                                                                                                    )
                                                                                                                                    .stream()
                                                                                                                                    .sorted(
                                                                                                                                       Comparator.comparingDouble(
                                                                                                                                          _entcnd -> _entcnd.distanceToSqr(
                                                                                                                                                _center
                                                                                                                                             )
                                                                                                                                       )
                                                                                                                                    )
                                                                                                                                    .collect(
                                                                                                                                       Collectors.toList()
                                                                                                                                    )) {
                                                                                                                                    entityiterator.teleportTo(
                                                                                                                                       x, y, z
                                                                                                                                    );
                                                                                                                                    if (entityiterator instanceof ServerPlayer _serverPlayer
                                                                                                                                       )
                                                                                                                                     {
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
                                                                                                                                                         "<The Transcendent Soul> You think this is enough to take me down?"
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
                                                                                                                                                      .register(
                                                                                                                                                         this
                                                                                                                                                      );
                                                                                                                                                   this.world = world;
                                                                                                                                                }

                                                                                                                                                @SubscribeEvent
                                                                                                                                                public void tick(
                                                                                                                                                   ServerTickEvent event
                                                                                                                                                ) {
                                                                                                                                                   if (event.phase
                                                                                                                                                      == Phase.END
                                                                                                                                                      )
                                                                                                                                                    {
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
                                                                                                                                                   if (this.world instanceof Level _level
                                                                                                                                                      && !_level.isClientSide()
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      _level.explode(
                                                                                                                                                         null,
                                                                                                                                                         x,
                                                                                                                                                         y,
                                                                                                                                                         z,
                                                                                                                                                         30.0F,
                                                                                                                                                         Level.ExplosionInteraction.TNT
                                                                                                                                                      );
                                                                                                                                                   }

                                                                                                                                                   if (!this.world
                                                                                                                                                      .isClientSide()
                                                                                                                                                      )
                                                                                                                                                    {
                                                                                                                                                      MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                      if (_mcserv
                                                                                                                                                         != null
                                                                                                                                                         )
                                                                                                                                                       {
                                                                                                                                                         _mcserv.getPlayerList()
                                                                                                                                                            .broadcastSystemMessage(
                                                                                                                                                               Component.literal(
                                                                                                                                                                  "<Omnipotent God> 50% of my full power... Has been unleashed."
                                                                                                                                                               ), false);
                                                                                                                                                      }
                                                                                                                                                   }

                                                                                                                                                   TheStrongestModVariables.MapVariables.get(
                                                                                                                                                         this.world
                                                                                                                                                      )
                                                                                                                                                      .IsDimensionBeingDestroyed = true;
                                                                                                                                                   TheStrongestModVariables.MapVariables.get(
                                                                                                                                                         this.world
                                                                                                                                                      )
                                                                                                                                                      .syncData(
                                                                                                                                                         this.world
                                                                                                                                                      );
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
                                                                                                                                                               .register(
                                                                                                                                                                  this
                                                                                                                                                               );
                                                                                                                                                            this.world = world;
                                                                                                                                                         }

                                                                                                                                                         @SubscribeEvent
                                                                                                                                                         public void tick(
                                                                                                                                                            ServerTickEvent event
                                                                                                                                                         ) {
                                                                                                                                                            if (event.phase
                                                                                                                                                               == Phase.END
                                                                                                                                                               )
                                                                                                                                                             {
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
                                                                                                                                                               .isClientSide()
                                                                                                                                                               )
                                                                                                                                                             {
                                                                                                                                                               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                               if (_mcserv
                                                                                                                                                                  != null
                                                                                                                                                                  )
                                                                                                                                                                {
                                                                                                                                                                  _mcserv.getPlayerList()
                                                                                                                                                                     .broadcastSystemMessage(
                                                                                                                                                                        Component.literal(
                                                                                                                                                                           "<The Transcendent Soul> Well, I do indeed sense a slight increase in your power. But it's not enough."
                                                                                                                                                                        ), false);
                                                                                                                                                               }
                                                                                                                                                            }

                                                                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                  this.world
                                                                                                                                                               )
                                                                                                                                                               .IsDimensionBeingDestroyed = false;
                                                                                                                                                            TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                  this.world
                                                                                                                                                               )
                                                                                                                                                               .syncData(
                                                                                                                                                                  this.world
                                                                                                                                                               );
                                                                                                                                                            (new Object(
                                                                                                                                                                  
                                                                                                                                                               ) {
                                                                                                                                                                  private int ticks = 0;
                                                                                                                                                                  private float waitTicks;
                                                                                                                                                                  private LevelAccessor world;

                                                                                                                                                                  public void start(
                                                                                                                                                                     LevelAccessor world,
                                                                                                                                                                     int waitTicks
                                                                                                                                                                  ) {
                                                                                                                                                                     this.waitTicks = (float)waitTicks;
                                                                                                                                                                     MinecraftForge.EVENT_BUS
                                                                                                                                                                        .register(
                                                                                                                                                                           this
                                                                                                                                                                        );
                                                                                                                                                                     this.world = world;
                                                                                                                                                                  }

                                                                                                                                                                  @SubscribeEvent
                                                                                                                                                                  public void tick(
                                                                                                                                                                     ServerTickEvent event
                                                                                                                                                                  ) {
                                                                                                                                                                     if (event.phase
                                                                                                                                                                        == Phase.END
                                                                                                                                                                        )
                                                                                                                                                                      {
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
                                                                                                                                                                     if (this.world instanceof Level _level
                                                                                                                                                                        && !_level.isClientSide()
                                                                                                                                                                        )
                                                                                                                                                                      {
                                                                                                                                                                        _level.explode(
                                                                                                                                                                           null,
                                                                                                                                                                           x,
                                                                                                                                                                           y,
                                                                                                                                                                           z,
                                                                                                                                                                           30.0F,
                                                                                                                                                                           Level.ExplosionInteraction.TNT
                                                                                                                                                                        );
                                                                                                                                                                     }

                                                                                                                                                                     if (!this.world
                                                                                                                                                                        .isClientSide()
                                                                                                                                                                        )
                                                                                                                                                                      {
                                                                                                                                                                        MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                        if (_mcserv
                                                                                                                                                                           != null
                                                                                                                                                                           )
                                                                                                                                                                         {
                                                                                                                                                                           _mcserv.getPlayerList()
                                                                                                                                                                              .broadcastSystemMessage(
                                                                                                                                                                                 Component.literal(
                                                                                                                                                                                    "<Omnipotent God> 100%!!!"
                                                                                                                                                                                 ), false);
                                                                                                                                                                        }
                                                                                                                                                                     }

                                                                                                                                                                     TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                           this.world
                                                                                                                                                                        )
                                                                                                                                                                        .IsDimensionBeingDestroyed = true;
                                                                                                                                                                     TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                           this.world
                                                                                                                                                                        )
                                                                                                                                                                        .syncData(
                                                                                                                                                                           this.world
                                                                                                                                                                        );
                                                                                                                                                                     (new Object(
                                                                                                                                                                           
                                                                                                                                                                        ) {
                                                                                                                                                                           private int ticks = 0;
                                                                                                                                                                           private float waitTicks;
                                                                                                                                                                           private LevelAccessor world;

                                                                                                                                                                           public void start(
                                                                                                                                                                              LevelAccessor world,
                                                                                                                                                                              int waitTicks
                                                                                                                                                                           ) {
                                                                                                                                                                              this.waitTicks = (float)waitTicks;
                                                                                                                                                                              MinecraftForge.EVENT_BUS
                                                                                                                                                                                 .register(
                                                                                                                                                                                    this
                                                                                                                                                                                 );
                                                                                                                                                                              this.world = world;
                                                                                                                                                                           }

                                                                                                                                                                           @SubscribeEvent
                                                                                                                                                                           public void tick(
                                                                                                                                                                              ServerTickEvent event
                                                                                                                                                                           ) {
                                                                                                                                                                              if (event.phase
                                                                                                                                                                                 == Phase.END
                                                                                                                                                                                 )
                                                                                                                                                                               {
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
                                                                                                                                                                                 .isClientSide()
                                                                                                                                                                                 )
                                                                                                                                                                               {
                                                                                                                                                                                 MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                 if (_mcserv
                                                                                                                                                                                    != null
                                                                                                                                                                                    )
                                                                                                                                                                                  {
                                                                                                                                                                                    _mcserv.getPlayerList()
                                                                                                                                                                                       .broadcastSystemMessage(
                                                                                                                                                                                          Component.literal(
                                                                                                                                                                                             "<The Transcendent Soul> Stop it already. I'm getting tired of this now. Allow me to end it right here."
                                                                                                                                                                                          ), false);
                                                                                                                                                                                 }
                                                                                                                                                                              }

                                                                                                                                                                              TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                    this.world
                                                                                                                                                                                 )
                                                                                                                                                                                 .IsDimensionBeingDestroyed = false;
                                                                                                                                                                              TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                    this.world
                                                                                                                                                                                 )
                                                                                                                                                                                 .syncData(
                                                                                                                                                                                    this.world
                                                                                                                                                                                 );
                                                                                                                                                                              (new Object(
                                                                                                                                                                                    
                                                                                                                                                                                 ) {
                                                                                                                                                                                    private int ticks = 0;
                                                                                                                                                                                    private float waitTicks;
                                                                                                                                                                                    private LevelAccessor world;

                                                                                                                                                                                    public void start(
                                                                                                                                                                                       LevelAccessor world,
                                                                                                                                                                                       int waitTicks
                                                                                                                                                                                    ) {
                                                                                                                                                                                       this.waitTicks = (float)waitTicks;
                                                                                                                                                                                       MinecraftForge.EVENT_BUS
                                                                                                                                                                                          .register(
                                                                                                                                                                                             this
                                                                                                                                                                                          );
                                                                                                                                                                                       this.world = world;
                                                                                                                                                                                    }

                                                                                                                                                                                    @SubscribeEvent
                                                                                                                                                                                    public void tick(
                                                                                                                                                                                       ServerTickEvent event
                                                                                                                                                                                    ) {
                                                                                                                                                                                       if (event.phase
                                                                                                                                                                                          == Phase.END
                                                                                                                                                                                          )
                                                                                                                                                                                        {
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
                                                                                                                                                                                       if (this.world instanceof Level _level
                                                                                                                                                                                          && !_level.isClientSide()
                                                                                                                                                                                          )
                                                                                                                                                                                        {
                                                                                                                                                                                          _level.explode(
                                                                                                                                                                                             null,
                                                                                                                                                                                             x,
                                                                                                                                                                                             y,
                                                                                                                                                                                             z,
                                                                                                                                                                                             30.0F,
                                                                                                                                                                                             Level.ExplosionInteraction.TNT
                                                                                                                                                                                          );
                                                                                                                                                                                       }

                                                                                                                                                                                       if (!this.world
                                                                                                                                                                                          .isClientSide()
                                                                                                                                                                                          )
                                                                                                                                                                                        {
                                                                                                                                                                                          MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                          if (_mcserv
                                                                                                                                                                                             != null
                                                                                                                                                                                             )
                                                                                                                                                                                           {
                                                                                                                                                                                             _mcserv.getPlayerList()
                                                                                                                                                                                                .broadcastSystemMessage(
                                                                                                                                                                                                   Component.literal(
                                                                                                                                                                                                      "<Omnipotent God> AS IF I'D LET YOU!!!!"
                                                                                                                                                                                                   ), false);
                                                                                                                                                                                          }
                                                                                                                                                                                       }

                                                                                                                                                                                       TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                             this.world
                                                                                                                                                                                          )
                                                                                                                                                                                          .IsDimensionBeingDestroyed = true;
                                                                                                                                                                                       TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                             this.world
                                                                                                                                                                                          )
                                                                                                                                                                                          .syncData(
                                                                                                                                                                                             this.world
                                                                                                                                                                                          );
                                                                                                                                                                                       (new Object(
                                                                                                                                                                                             
                                                                                                                                                                                          ) {
                                                                                                                                                                                             private int ticks = 0;
                                                                                                                                                                                             private float waitTicks;
                                                                                                                                                                                             private LevelAccessor world;

                                                                                                                                                                                             public void start(
                                                                                                                                                                                                LevelAccessor world,
                                                                                                                                                                                                int waitTicks
                                                                                                                                                                                             ) {
                                                                                                                                                                                                this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                MinecraftForge.EVENT_BUS
                                                                                                                                                                                                   .register(
                                                                                                                                                                                                      this
                                                                                                                                                                                                   );
                                                                                                                                                                                                this.world = world;
                                                                                                                                                                                             }

                                                                                                                                                                                             @SubscribeEvent
                                                                                                                                                                                             public void tick(
                                                                                                                                                                                                ServerTickEvent event
                                                                                                                                                                                             ) {
                                                                                                                                                                                                if (event.phase
                                                                                                                                                                                                   == Phase.END
                                                                                                                                                                                                   )
                                                                                                                                                                                                 {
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
                                                                                                                                                                                                   .isClientSide()
                                                                                                                                                                                                   )
                                                                                                                                                                                                 {
                                                                                                                                                                                                   MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                   if (_mcserv
                                                                                                                                                                                                      != null
                                                                                                                                                                                                      )
                                                                                                                                                                                                    {
                                                                                                                                                                                                      _mcserv.getPlayerList()
                                                                                                                                                                                                         .broadcastSystemMessage(
                                                                                                                                                                                                            Component.literal(
                                                                                                                                                                                                               "<The Transcendent Soul> I won't let you destroy any more universes."
                                                                                                                                                                                                            ), false);
                                                                                                                                                                                                   }
                                                                                                                                                                                                }

                                                                                                                                                                                                TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                      this.world
                                                                                                                                                                                                   )
                                                                                                                                                                                                   .IsDimensionBeingDestroyed = false;
                                                                                                                                                                                                TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                      this.world
                                                                                                                                                                                                   )
                                                                                                                                                                                                   .syncData(
                                                                                                                                                                                                      this.world
                                                                                                                                                                                                   );
                                                                                                                                                                                                (new Object(
                                                                                                                                                                                                      
                                                                                                                                                                                                   ) {
                                                                                                                                                                                                      private int ticks = 0;
                                                                                                                                                                                                      private float waitTicks;
                                                                                                                                                                                                      private LevelAccessor world;

                                                                                                                                                                                                      public void start(
                                                                                                                                                                                                         LevelAccessor world,
                                                                                                                                                                                                         int waitTicks
                                                                                                                                                                                                      ) {
                                                                                                                                                                                                         this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                         MinecraftForge.EVENT_BUS
                                                                                                                                                                                                            .register(
                                                                                                                                                                                                               this
                                                                                                                                                                                                            );
                                                                                                                                                                                                         this.world = world;
                                                                                                                                                                                                      }

                                                                                                                                                                                                      @SubscribeEvent
                                                                                                                                                                                                      public void tick(
                                                                                                                                                                                                         ServerTickEvent event
                                                                                                                                                                                                      ) {
                                                                                                                                                                                                         if (event.phase
                                                                                                                                                                                                            == Phase.END
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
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
                                                                                                                                                                                                            .isClientSide()
                                                                                                                                                                                                            )
                                                                                                                                                                                                          {
                                                                                                                                                                                                            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                            if (_mcserv
                                                                                                                                                                                                               != null
                                                                                                                                                                                                               )
                                                                                                                                                                                                             {
                                                                                                                                                                                                               _mcserv.getPlayerList()
                                                                                                                                                                                                                  .broadcastSystemMessage(
                                                                                                                                                                                                                     Component.literal(
                                                                                                                                                                                                                        "<Omnipotent God> My power... It's... draining."
                                                                                                                                                                                                                     ), false);
                                                                                                                                                                                                            }
                                                                                                                                                                                                         }

                                                                                                                                                                                                         TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                               this.world
                                                                                                                                                                                                            )
                                                                                                                                                                                                            .IsDimensionBeingDestroyed = true;
                                                                                                                                                                                                         TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                               this.world
                                                                                                                                                                                                            )
                                                                                                                                                                                                            .syncData(
                                                                                                                                                                                                               this.world
                                                                                                                                                                                                            );
                                                                                                                                                                                                         (new Object(
                                                                                                                                                                                                               
                                                                                                                                                                                                            ) {
                                                                                                                                                                                                               private int ticks = 0;
                                                                                                                                                                                                               private float waitTicks;
                                                                                                                                                                                                               private LevelAccessor world;

                                                                                                                                                                                                               public void start(
                                                                                                                                                                                                                  LevelAccessor world,
                                                                                                                                                                                                                  int waitTicks
                                                                                                                                                                                                               ) {
                                                                                                                                                                                                                  this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                  MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                     .register(
                                                                                                                                                                                                                        this
                                                                                                                                                                                                                     );
                                                                                                                                                                                                                  this.world = world;
                                                                                                                                                                                                               }

                                                                                                                                                                                                               @SubscribeEvent
                                                                                                                                                                                                               public void tick(
                                                                                                                                                                                                                  ServerTickEvent event
                                                                                                                                                                                                               ) {
                                                                                                                                                                                                                  if (event.phase
                                                                                                                                                                                                                     == Phase.END
                                                                                                                                                                                                                     )
                                                                                                                                                                                                                   {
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
                                                                                                                                                                                                                     .isClientSide()
                                                                                                                                                                                                                     )
                                                                                                                                                                                                                   {
                                                                                                                                                                                                                     MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                     if (_mcserv
                                                                                                                                                                                                                        != null
                                                                                                                                                                                                                        )
                                                                                                                                                                                                                      {
                                                                                                                                                                                                                        _mcserv.getPlayerList()
                                                                                                                                                                                                                           .broadcastSystemMessage(
                                                                                                                                                                                                                              Component.literal(
                                                                                                                                                                                                                                 "<The Transcendent Soul> I'm just taking your powers away to prevent you from doing any more harm."
                                                                                                                                                                                                                              ), false);
                                                                                                                                                                                                                     }
                                                                                                                                                                                                                  }

                                                                                                                                                                                                                  TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                        this.world
                                                                                                                                                                                                                     )
                                                                                                                                                                                                                     .IsDimensionBeingDestroyed = false;
                                                                                                                                                                                                                  TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                        this.world
                                                                                                                                                                                                                     )
                                                                                                                                                                                                                     .syncData(
                                                                                                                                                                                                                        this.world
                                                                                                                                                                                                                     );
                                                                                                                                                                                                                  (new Object(
                                                                                                                                                                                                                        
                                                                                                                                                                                                                     ) {
                                                                                                                                                                                                                        private int ticks = 0;
                                                                                                                                                                                                                        private float waitTicks;
                                                                                                                                                                                                                        private LevelAccessor world;

                                                                                                                                                                                                                        public void start(
                                                                                                                                                                                                                           LevelAccessor world,
                                                                                                                                                                                                                           int waitTicks
                                                                                                                                                                                                                        ) {
                                                                                                                                                                                                                           this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                           MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                              .register(
                                                                                                                                                                                                                                 this
                                                                                                                                                                                                                              );
                                                                                                                                                                                                                           this.world = world;
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        @SubscribeEvent
                                                                                                                                                                                                                        public void tick(
                                                                                                                                                                                                                           ServerTickEvent event
                                                                                                                                                                                                                        ) {
                                                                                                                                                                                                                           if (event.phase
                                                                                                                                                                                                                              == Phase.END
                                                                                                                                                                                                                              )
                                                                                                                                                                                                                            {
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
                                                                                                                                                                                                                              .isClientSide()
                                                                                                                                                                                                                              )
                                                                                                                                                                                                                            {
                                                                                                                                                                                                                              MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                              if (_mcserv
                                                                                                                                                                                                                                 != null
                                                                                                                                                                                                                                 )
                                                                                                                                                                                                                               {
                                                                                                                                                                                                                                 _mcserv.getPlayerList()
                                                                                                                                                                                                                                    .broadcastSystemMessage(
                                                                                                                                                                                                                                       Component.literal(
                                                                                                                                                                                                                                          "<Omnipotent God> Impossible... This can't be happening..."
                                                                                                                                                                                                                                       ), false);
                                                                                                                                                                                                                              }
                                                                                                                                                                                                                           }

                                                                                                                                                                                                                           TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                 this.world
                                                                                                                                                                                                                              )
                                                                                                                                                                                                                              .IsDimensionBeingDestroyed = false;
                                                                                                                                                                                                                           TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                 this.world
                                                                                                                                                                                                                              )
                                                                                                                                                                                                                              .syncData(
                                                                                                                                                                                                                                 this.world
                                                                                                                                                                                                                              );
                                                                                                                                                                                                                           (new Object(
                                                                                                                                                                                                                                 
                                                                                                                                                                                                                              ) {
                                                                                                                                                                                                                                 private int ticks = 0;
                                                                                                                                                                                                                                 private float waitTicks;
                                                                                                                                                                                                                                 private LevelAccessor world;

                                                                                                                                                                                                                                 public void start(
                                                                                                                                                                                                                                    LevelAccessor world,
                                                                                                                                                                                                                                    int waitTicks
                                                                                                                                                                                                                                 ) {
                                                                                                                                                                                                                                    this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                    MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                       .register(
                                                                                                                                                                                                                                          this
                                                                                                                                                                                                                                       );
                                                                                                                                                                                                                                    this.world = world;
                                                                                                                                                                                                                                 }

                                                                                                                                                                                                                                 @SubscribeEvent
                                                                                                                                                                                                                                 public void tick(
                                                                                                                                                                                                                                    ServerTickEvent event
                                                                                                                                                                                                                                 ) {
                                                                                                                                                                                                                                    if (event.phase
                                                                                                                                                                                                                                       == Phase.END
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                     {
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
                                                                                                                                                                                                                                       .isClientSide()
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                     {
                                                                                                                                                                                                                                       MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                       if (_mcserv
                                                                                                                                                                                                                                          != null
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                        {
                                                                                                                                                                                                                                          _mcserv.getPlayerList()
                                                                                                                                                                                                                                             .broadcastSystemMessage(
                                                                                                                                                                                                                                                Component.literal(
                                                                                                                                                                                                                                                   "<The Transcendent Soul> While that's happening, let me restore all the universes that you've destroyed."
                                                                                                                                                                                                                                                ), false);
                                                                                                                                                                                                                                       }
                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                    if (!this.world
                                                                                                                                                                                                                                       .isClientSide()
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                     {
                                                                                                                                                                                                                                       MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                       if (_mcserv
                                                                                                                                                                                                                                          != null
                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                        {
                                                                                                                                                                                                                                          _mcserv.getPlayerList()
                                                                                                                                                                                                                                             .broadcastSystemMessage(
                                                                                                                                                                                                                                                Component.literal(
                                                                                                                                                                                                                                                   "ALL UNIVERSES HAVE BEEN RESTORED!!!"
                                                                                                                                                                                                                                                ), false);
                                                                                                                                                                                                                                       }
                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                    TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                       .IsOverworldDestroyed = false;
                                                                                                                                                                                                                                    TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                       .syncData(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       );
                                                                                                                                                                                                                                    TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                       .IsNetherDestroyed = false;
                                                                                                                                                                                                                                    TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                       .syncData(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       );
                                                                                                                                                                                                                                    TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                       .IsEndDestroyed = false;
                                                                                                                                                                                                                                    TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                       .syncData(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       );
                                                                                                                                                                                                                                    TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                       .DoesExistOmniGod = false;
                                                                                                                                                                                                                                    TheStrongestModVariables.MapVariables.get(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                       .syncData(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                       );
                                                                                                                                                                                                                                    (new Object(
                                                                                                                                                                                                                                          
                                                                                                                                                                                                                                       ) {
                                                                                                                                                                                                                                          private int ticks = 0;
                                                                                                                                                                                                                                          private float waitTicks;
                                                                                                                                                                                                                                          private LevelAccessor world;

                                                                                                                                                                                                                                          public void start(
                                                                                                                                                                                                                                             LevelAccessor world,
                                                                                                                                                                                                                                             int waitTicks
                                                                                                                                                                                                                                          ) {
                                                                                                                                                                                                                                             this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                             MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                .register(
                                                                                                                                                                                                                                                   this
                                                                                                                                                                                                                                                );
                                                                                                                                                                                                                                             this.world = world;
                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                          @SubscribeEvent
                                                                                                                                                                                                                                          public void tick(
                                                                                                                                                                                                                                             ServerTickEvent event
                                                                                                                                                                                                                                          ) {
                                                                                                                                                                                                                                             if (event.phase
                                                                                                                                                                                                                                                == Phase.END
                                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                              {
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
                                                                                                                                                                                                                                                .isClientSide()
                                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                              {
                                                                                                                                                                                                                                                MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                if (_mcserv
                                                                                                                                                                                                                                                   != null
                                                                                                                                                                                                                                                   )
                                                                                                                                                                                                                                                 {
                                                                                                                                                                                                                                                   _mcserv.getPlayerList()
                                                                                                                                                                                                                                                      .broadcastSystemMessage(
                                                                                                                                                                                                                                                         Component.literal(
                                                                                                                                                                                                                                                            "<Omnipotent God> No... This universe is unbalanced, Transcendent Soul! Why don't you get it! So many flaws!!!"
                                                                                                                                                                                                                                                         ), false);
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                             }

                                                                                                                                                                                                                                             (new Object(
                                                                                                                                                                                                                                                   
                                                                                                                                                                                                                                                ) {
                                                                                                                                                                                                                                                   private int ticks = 0;
                                                                                                                                                                                                                                                   private float waitTicks;
                                                                                                                                                                                                                                                   private LevelAccessor world;

                                                                                                                                                                                                                                                   public void start(
                                                                                                                                                                                                                                                      LevelAccessor world,
                                                                                                                                                                                                                                                      int waitTicks
                                                                                                                                                                                                                                                   ) {
                                                                                                                                                                                                                                                      this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                                      MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                         .register(
                                                                                                                                                                                                                                                            this
                                                                                                                                                                                                                                                         );
                                                                                                                                                                                                                                                      this.world = world;
                                                                                                                                                                                                                                                   }

                                                                                                                                                                                                                                                   @SubscribeEvent
                                                                                                                                                                                                                                                   public void tick(
                                                                                                                                                                                                                                                      ServerTickEvent event
                                                                                                                                                                                                                                                   ) {
                                                                                                                                                                                                                                                      if (event.phase
                                                                                                                                                                                                                                                         == Phase.END
                                                                                                                                                                                                                                                         )
                                                                                                                                                                                                                                                       {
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
                                                                                                                                                                                                                                                         .isClientSide()
                                                                                                                                                                                                                                                         )
                                                                                                                                                                                                                                                       {
                                                                                                                                                                                                                                                         MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                         if (_mcserv
                                                                                                                                                                                                                                                            != null
                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                          {
                                                                                                                                                                                                                                                            _mcserv.getPlayerList()
                                                                                                                                                                                                                                                               .broadcastSystemMessage(
                                                                                                                                                                                                                                                                  Component.literal(
                                                                                                                                                                                                                                                                     "<The Transcendent Soul> It's you who doesn't understand."
                                                                                                                                                                                                                                                                  ), false);
                                                                                                                                                                                                                                                         }
                                                                                                                                                                                                                                                      }

                                                                                                                                                                                                                                                      (new Object(
                                                                                                                                                                                                                                                            
                                                                                                                                                                                                                                                         ) {
                                                                                                                                                                                                                                                            private int ticks = 0;
                                                                                                                                                                                                                                                            private float waitTicks;
                                                                                                                                                                                                                                                            private LevelAccessor world;

                                                                                                                                                                                                                                                            public void start(
                                                                                                                                                                                                                                                               LevelAccessor world,
                                                                                                                                                                                                                                                               int waitTicks
                                                                                                                                                                                                                                                            ) {
                                                                                                                                                                                                                                                               this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                                               MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                  .register(
                                                                                                                                                                                                                                                                     this
                                                                                                                                                                                                                                                                  );
                                                                                                                                                                                                                                                               this.world = world;
                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                            @SubscribeEvent
                                                                                                                                                                                                                                                            public void tick(
                                                                                                                                                                                                                                                               ServerTickEvent event
                                                                                                                                                                                                                                                            ) {
                                                                                                                                                                                                                                                               if (event.phase
                                                                                                                                                                                                                                                                  == Phase.END
                                                                                                                                                                                                                                                                  )
                                                                                                                                                                                                                                                                {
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
                                                                                                                                                                                                                                                                  .isClientSide()
                                                                                                                                                                                                                                                                  )
                                                                                                                                                                                                                                                                {
                                                                                                                                                                                                                                                                  MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                                  if (_mcserv
                                                                                                                                                                                                                                                                     != null
                                                                                                                                                                                                                                                                     )
                                                                                                                                                                                                                                                                   {
                                                                                                                                                                                                                                                                     _mcserv.getPlayerList()
                                                                                                                                                                                                                                                                        .broadcastSystemMessage(
                                                                                                                                                                                                                                                                           Component.literal(
                                                                                                                                                                                                                                                                              "<Omnipotent God> I was just one step away... My seal had been broken... I could've taken down Notch at this rate... Why did you have to get in the way? How would the destruction of the omniverse have affected you in any way with that much power??!!"
                                                                                                                                                                                                                                                                           ), false);
                                                                                                                                                                                                                                                                  }
                                                                                                                                                                                                                                                               }

                                                                                                                                                                                                                                                               (new Object(
                                                                                                                                                                                                                                                                     
                                                                                                                                                                                                                                                                  ) {
                                                                                                                                                                                                                                                                     private int ticks = 0;
                                                                                                                                                                                                                                                                     private float waitTicks;
                                                                                                                                                                                                                                                                     private LevelAccessor world;

                                                                                                                                                                                                                                                                     public void start(
                                                                                                                                                                                                                                                                        LevelAccessor world,
                                                                                                                                                                                                                                                                        int waitTicks
                                                                                                                                                                                                                                                                     ) {
                                                                                                                                                                                                                                                                        this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                                                        MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                           .register(
                                                                                                                                                                                                                                                                              this
                                                                                                                                                                                                                                                                           );
                                                                                                                                                                                                                                                                        this.world = world;
                                                                                                                                                                                                                                                                     }

                                                                                                                                                                                                                                                                     @SubscribeEvent
                                                                                                                                                                                                                                                                     public void tick(
                                                                                                                                                                                                                                                                        ServerTickEvent event
                                                                                                                                                                                                                                                                     ) {
                                                                                                                                                                                                                                                                        if (event.phase
                                                                                                                                                                                                                                                                           == Phase.END
                                                                                                                                                                                                                                                                           )
                                                                                                                                                                                                                                                                         {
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
                                                                                                                                                                                                                                                                           .isClientSide()
                                                                                                                                                                                                                                                                           )
                                                                                                                                                                                                                                                                         {
                                                                                                                                                                                                                                                                           MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                                           if (_mcserv
                                                                                                                                                                                                                                                                              != null
                                                                                                                                                                                                                                                                              )
                                                                                                                                                                                                                                                                            {
                                                                                                                                                                                                                                                                              _mcserv.getPlayerList()
                                                                                                                                                                                                                                                                                 .broadcastSystemMessage(
                                                                                                                                                                                                                                                                                    Component.literal(
                                                                                                                                                                                                                                                                                       "<The Transcendent Soul> Over, and over, again. The elder guardian... Ravagers... Withers.. Wither storms... Gods... Cosmic rulers... And even omnipotent beings like you. You're all the same."
                                                                                                                                                                                                                                                                                    ), false);
                                                                                                                                                                                                                                                                           }
                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                        (new Object(
                                                                                                                                                                                                                                                                              
                                                                                                                                                                                                                                                                           ) {
                                                                                                                                                                                                                                                                              private int ticks = 0;
                                                                                                                                                                                                                                                                              private float waitTicks;
                                                                                                                                                                                                                                                                              private LevelAccessor world;

                                                                                                                                                                                                                                                                              public void start(
                                                                                                                                                                                                                                                                                 LevelAccessor world,
                                                                                                                                                                                                                                                                                 int waitTicks
                                                                                                                                                                                                                                                                              ) {
                                                                                                                                                                                                                                                                                 this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                                                                 MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                    .register(
                                                                                                                                                                                                                                                                                       this
                                                                                                                                                                                                                                                                                    );
                                                                                                                                                                                                                                                                                 this.world = world;
                                                                                                                                                                                                                                                                              }

                                                                                                                                                                                                                                                                              @SubscribeEvent
                                                                                                                                                                                                                                                                              public void tick(
                                                                                                                                                                                                                                                                                 ServerTickEvent event
                                                                                                                                                                                                                                                                              ) {
                                                                                                                                                                                                                                                                                 if (event.phase
                                                                                                                                                                                                                                                                                    == Phase.END
                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                  {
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
                                                                                                                                                                                                                                                                                    .isClientSide()
                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                  {
                                                                                                                                                                                                                                                                                    MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                                                    if (_mcserv
                                                                                                                                                                                                                                                                                       != null
                                                                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                                                                     {
                                                                                                                                                                                                                                                                                       _mcserv.getPlayerList()
                                                                                                                                                                                                                                                                                          .broadcastSystemMessage(
                                                                                                                                                                                                                                                                                             Component.literal(
                                                                                                                                                                                                                                                                                                "<Omnipotent God> What's... your... poin..t..."
                                                                                                                                                                                                                                                                                             ), false);
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                 }

                                                                                                                                                                                                                                                                                 (new Object(
                                                                                                                                                                                                                                                                                       
                                                                                                                                                                                                                                                                                    ) {
                                                                                                                                                                                                                                                                                       private int ticks = 0;
                                                                                                                                                                                                                                                                                       private float waitTicks;
                                                                                                                                                                                                                                                                                       private LevelAccessor world;

                                                                                                                                                                                                                                                                                       public void start(
                                                                                                                                                                                                                                                                                          LevelAccessor world,
                                                                                                                                                                                                                                                                                          int waitTicks
                                                                                                                                                                                                                                                                                       ) {
                                                                                                                                                                                                                                                                                          this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                                                                          MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                             .register(
                                                                                                                                                                                                                                                                                                this
                                                                                                                                                                                                                                                                                             );
                                                                                                                                                                                                                                                                                          this.world = world;
                                                                                                                                                                                                                                                                                       }

                                                                                                                                                                                                                                                                                       @SubscribeEvent
                                                                                                                                                                                                                                                                                       public void tick(
                                                                                                                                                                                                                                                                                          ServerTickEvent event
                                                                                                                                                                                                                                                                                       ) {
                                                                                                                                                                                                                                                                                          if (event.phase
                                                                                                                                                                                                                                                                                             == Phase.END
                                                                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                                                                           {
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
                                                                                                                                                                                                                                                                                             .isClientSide()
                                                                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                                                                           {
                                                                                                                                                                                                                                                                                             MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                                                             if (_mcserv
                                                                                                                                                                                                                                                                                                != null
                                                                                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                                                                              {
                                                                                                                                                                                                                                                                                                _mcserv.getPlayerList()
                                                                                                                                                                                                                                                                                                   .broadcastSystemMessage(
                                                                                                                                                                                                                                                                                                      Component.literal(
                                                                                                                                                                                                                                                                                                         "<The Transcendent Soul> My point? ...... None of you understand this omniverse at all."
                                                                                                                                                                                                                                                                                                      ), false);
                                                                                                                                                                                                                                                                                             }
                                                                                                                                                                                                                                                                                          }

                                                                                                                                                                                                                                                                                          (new Object(
                                                                                                                                                                                                                                                                                                
                                                                                                                                                                                                                                                                                             ) {
                                                                                                                                                                                                                                                                                                private int ticks = 0;
                                                                                                                                                                                                                                                                                                private float waitTicks;
                                                                                                                                                                                                                                                                                                private LevelAccessor world;

                                                                                                                                                                                                                                                                                                public void start(
                                                                                                                                                                                                                                                                                                   LevelAccessor world,
                                                                                                                                                                                                                                                                                                   int waitTicks
                                                                                                                                                                                                                                                                                                ) {
                                                                                                                                                                                                                                                                                                   this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                                                                                   MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                                      .register(
                                                                                                                                                                                                                                                                                                         this
                                                                                                                                                                                                                                                                                                      );
                                                                                                                                                                                                                                                                                                   this.world = world;
                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                @SubscribeEvent
                                                                                                                                                                                                                                                                                                public void tick(
                                                                                                                                                                                                                                                                                                   ServerTickEvent event
                                                                                                                                                                                                                                                                                                ) {
                                                                                                                                                                                                                                                                                                   if (event.phase
                                                                                                                                                                                                                                                                                                      == Phase.END
                                                                                                                                                                                                                                                                                                      )
                                                                                                                                                                                                                                                                                                    {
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
                                                                                                                                                                                                                                                                                                      .isClientSide()
                                                                                                                                                                                                                                                                                                      )
                                                                                                                                                                                                                                                                                                    {
                                                                                                                                                                                                                                                                                                      MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                                                                      if (_mcserv
                                                                                                                                                                                                                                                                                                         != null
                                                                                                                                                                                                                                                                                                         )
                                                                                                                                                                                                                                                                                                       {
                                                                                                                                                                                                                                                                                                         _mcserv.getPlayerList()
                                                                                                                                                                                                                                                                                                            .broadcastSystemMessage(
                                                                                                                                                                                                                                                                                                               Component.literal(
                                                                                                                                                                                                                                                                                                                  "<Omnipotent God> AAAAAAAAAA!!!"
                                                                                                                                                                                                                                                                                                               ), false);
                                                                                                                                                                                                                                                                                                      }
                                                                                                                                                                                                                                                                                                   }

                                                                                                                                                                                                                                                                                                   if (!this.world
                                                                                                                                                                                                                                                                                                      .isClientSide()
                                                                                                                                                                                                                                                                                                      )
                                                                                                                                                                                                                                                                                                    {
                                                                                                                                                                                                                                                                                                      MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                                                                      if (_mcserv
                                                                                                                                                                                                                                                                                                         != null
                                                                                                                                                                                                                                                                                                         )
                                                                                                                                                                                                                                                                                                       {
                                                                                                                                                                                                                                                                                                         _mcserv.getPlayerList()
                                                                                                                                                                                                                                                                                                            .broadcastSystemMessage(
                                                                                                                                                                                                                                                                                                               Component.literal(
                                                                                                                                                                                                                                                                                                                  "<Omnipotent God> I.. Will... defea...t...y.... . . . . . ."
                                                                                                                                                                                                                                                                                                               ), false);
                                                                                                                                                                                                                                                                                                      }
                                                                                                                                                                                                                                                                                                   }

                                                                                                                                                                                                                                                                                                   (new Object(
                                                                                                                                                                                                                                                                                                         
                                                                                                                                                                                                                                                                                                      ) {
                                                                                                                                                                                                                                                                                                         private int ticks = 0;
                                                                                                                                                                                                                                                                                                         private float waitTicks;
                                                                                                                                                                                                                                                                                                         private LevelAccessor world;

                                                                                                                                                                                                                                                                                                         public void start(
                                                                                                                                                                                                                                                                                                            LevelAccessor world,
                                                                                                                                                                                                                                                                                                            int waitTicks
                                                                                                                                                                                                                                                                                                         ) {
                                                                                                                                                                                                                                                                                                            this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                                                                                            MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                                               .register(
                                                                                                                                                                                                                                                                                                                  this
                                                                                                                                                                                                                                                                                                               );
                                                                                                                                                                                                                                                                                                            this.world = world;
                                                                                                                                                                                                                                                                                                         }

                                                                                                                                                                                                                                                                                                         @SubscribeEvent
                                                                                                                                                                                                                                                                                                         public void tick(
                                                                                                                                                                                                                                                                                                            ServerTickEvent event
                                                                                                                                                                                                                                                                                                         ) {
                                                                                                                                                                                                                                                                                                            if (event.phase
                                                                                                                                                                                                                                                                                                               == Phase.END
                                                                                                                                                                                                                                                                                                               )
                                                                                                                                                                                                                                                                                                             {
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
                                                                                                                                                                                                                                                                                                            Vec3 _center = new Vec3(
                                                                                                                                                                                                                                                                                                               x,
                                                                                                                                                                                                                                                                                                               y,
                                                                                                                                                                                                                                                                                                               z
                                                                                                                                                                                                                                                                                                            );

                                                                                                                                                                                                                                                                                                            for (Entity entityiterator : this.world
                                                                                                                                                                                                                                                                                                               .getEntitiesOfClass(
                                                                                                                                                                                                                                                                                                                  Entity.class,
                                                                                                                                                                                                                                                                                                                  new AABB(
                                                                                                                                                                                                                                                                                                                        _center,
                                                                                                                                                                                                                                                                                                                        _center
                                                                                                                                                                                                                                                                                                                     )
                                                                                                                                                                                                                                                                                                                     .inflate(
                                                                                                                                                                                                                                                                                                                        500.0
                                                                                                                                                                                                                                                                                                                     ),
                                                                                                                                                                                                                                                                                                                  e -> true
                                                                                                                                                                                                                                                                                                               )
                                                                                                                                                                                                                                                                                                               .stream()
                                                                                                                                                                                                                                                                                                               .sorted(
                                                                                                                                                                                                                                                                                                                  Comparator.comparingDouble(
                                                                                                                                                                                                                                                                                                                     _entcnd -> _entcnd.distanceToSqr(
                                                                                                                                                                                                                                                                                                                           _center
                                                                                                                                                                                                                                                                                                                        )
                                                                                                                                                                                                                                                                                                                  )
                                                                                                                                                                                                                                                                                                               )
                                                                                                                                                                                                                                                                                                               .collect(
                                                                                                                                                                                                                                                                                                                  Collectors.toList()
                                                                                                                                                                                                                                                                                                               )) {
                                                                                                                                                                                                                                                                                                               if (entityiterator instanceof OmniGodEntity
                                                                                                                                                                                                                                                                                                                  && !entityiterator.level()
                                                                                                                                                                                                                                                                                                                     .isClientSide()
                                                                                                                                                                                                                                                                                                                  )
                                                                                                                                                                                                                                                                                                                {
                                                                                                                                                                                                                                                                                                                  entityiterator.discard();
                                                                                                                                                                                                                                                                                                               }
                                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                            if (!this.world
                                                                                                                                                                                                                                                                                                               .isClientSide()
                                                                                                                                                                                                                                                                                                               )
                                                                                                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                                                                                               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                                                                               if (_mcserv
                                                                                                                                                                                                                                                                                                                  != null
                                                                                                                                                                                                                                                                                                                  )
                                                                                                                                                                                                                                                                                                                {
                                                                                                                                                                                                                                                                                                                  _mcserv.getPlayerList()
                                                                                                                                                                                                                                                                                                                     .broadcastSystemMessage(
                                                                                                                                                                                                                                                                                                                        Component.literal(
                                                                                                                                                                                                                                                                                                                           "THE OMNIPOTENT GOD HAS BEEN DEFEATED!!!"
                                                                                                                                                                                                                                                                                                                        ), false);
                                                                                                                                                                                                                                                                                                               }
                                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                            (new Object(
                                                                                                                                                                                                                                                                                                                  
                                                                                                                                                                                                                                                                                                               ) {
                                                                                                                                                                                                                                                                                                                  private int ticks = 0;
                                                                                                                                                                                                                                                                                                                  private float waitTicks;
                                                                                                                                                                                                                                                                                                                  private LevelAccessor world;

                                                                                                                                                                                                                                                                                                                  public void start(
                                                                                                                                                                                                                                                                                                                     LevelAccessor world,
                                                                                                                                                                                                                                                                                                                     int waitTicks
                                                                                                                                                                                                                                                                                                                  ) {
                                                                                                                                                                                                                                                                                                                     this.waitTicks = (float)waitTicks;
                                                                                                                                                                                                                                                                                                                     MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                                                        .register(
                                                                                                                                                                                                                                                                                                                           this
                                                                                                                                                                                                                                                                                                                        );
                                                                                                                                                                                                                                                                                                                     this.world = world;
                                                                                                                                                                                                                                                                                                                  }

                                                                                                                                                                                                                                                                                                                  @SubscribeEvent
                                                                                                                                                                                                                                                                                                                  public void tick(
                                                                                                                                                                                                                                                                                                                     ServerTickEvent event
                                                                                                                                                                                                                                                                                                                  ) {
                                                                                                                                                                                                                                                                                                                     if (event.phase
                                                                                                                                                                                                                                                                                                                        == Phase.END
                                                                                                                                                                                                                                                                                                                        )
                                                                                                                                                                                                                                                                                                                      {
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
                                                                                                                                                                                                                                                                                                                        .isClientSide()
                                                                                                                                                                                                                                                                                                                        )
                                                                                                                                                                                                                                                                                                                      {
                                                                                                                                                                                                                                                                                                                        MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                                                                                                                                                                                                                        if (_mcserv
                                                                                                                                                                                                                                                                                                                           != null
                                                                                                                                                                                                                                                                                                                           )
                                                                                                                                                                                                                                                                                                                         {
                                                                                                                                                                                                                                                                                                                           _mcserv.getPlayerList()
                                                                                                                                                                                                                                                                                                                              .broadcastSystemMessage(
                                                                                                                                                                                                                                                                                                                                 Component.literal(
                                                                                                                                                                                                                                                                                                                                    "<The Transcendent Soul> Is that all, players?"
                                                                                                                                                                                                                                                                                                                                 ), false);
                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                     }

                                                                                                                                                                                                                                                                                                                     MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                                                        .unregister(
                                                                                                                                                                                                                                                                                                                           this
                                                                                                                                                                                                                                                                                                                        );
                                                                                                                                                                                                                                                                                                                  }
                                                                                                                                                                                                                                                                                                               })
                                                                                                                                                                                                                                                                                                               .start(
                                                                                                                                                                                                                                                                                                                  this.world,
                                                                                                                                                                                                                                                                                                                  100
                                                                                                                                                                                                                                                                                                               );
                                                                                                                                                                                                                                                                                                            MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                                               .unregister(
                                                                                                                                                                                                                                                                                                                  this
                                                                                                                                                                                                                                                                                                               );
                                                                                                                                                                                                                                                                                                         }
                                                                                                                                                                                                                                                                                                      })
                                                                                                                                                                                                                                                                                                      .start(
                                                                                                                                                                                                                                                                                                         this.world,
                                                                                                                                                                                                                                                                                                         50
                                                                                                                                                                                                                                                                                                      );
                                                                                                                                                                                                                                                                                                   MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                                      .unregister(
                                                                                                                                                                                                                                                                                                         this
                                                                                                                                                                                                                                                                                                      );
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                             })
                                                                                                                                                                                                                                                                                             .start(
                                                                                                                                                                                                                                                                                                this.world,
                                                                                                                                                                                                                                                                                                50
                                                                                                                                                                                                                                                                                             );
                                                                                                                                                                                                                                                                                          MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                             .unregister(
                                                                                                                                                                                                                                                                                                this
                                                                                                                                                                                                                                                                                             );
                                                                                                                                                                                                                                                                                       }
                                                                                                                                                                                                                                                                                    })
                                                                                                                                                                                                                                                                                    .start(
                                                                                                                                                                                                                                                                                       this.world,
                                                                                                                                                                                                                                                                                       100
                                                                                                                                                                                                                                                                                    );
                                                                                                                                                                                                                                                                                 MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                    .unregister(
                                                                                                                                                                                                                                                                                       this
                                                                                                                                                                                                                                                                                    );
                                                                                                                                                                                                                                                                              }
                                                                                                                                                                                                                                                                           })
                                                                                                                                                                                                                                                                           .start(
                                                                                                                                                                                                                                                                              this.world,
                                                                                                                                                                                                                                                                              50
                                                                                                                                                                                                                                                                           );
                                                                                                                                                                                                                                                                        MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                           .unregister(
                                                                                                                                                                                                                                                                              this
                                                                                                                                                                                                                                                                           );
                                                                                                                                                                                                                                                                     }
                                                                                                                                                                                                                                                                  })
                                                                                                                                                                                                                                                                  .start(
                                                                                                                                                                                                                                                                     this.world,
                                                                                                                                                                                                                                                                     50
                                                                                                                                                                                                                                                                  );
                                                                                                                                                                                                                                                               MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                  .unregister(
                                                                                                                                                                                                                                                                     this
                                                                                                                                                                                                                                                                  );
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                         })
                                                                                                                                                                                                                                                         .start(
                                                                                                                                                                                                                                                            this.world,
                                                                                                                                                                                                                                                            50
                                                                                                                                                                                                                                                         );
                                                                                                                                                                                                                                                      MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                         .unregister(
                                                                                                                                                                                                                                                            this
                                                                                                                                                                                                                                                         );
                                                                                                                                                                                                                                                   }
                                                                                                                                                                                                                                                })
                                                                                                                                                                                                                                                .start(
                                                                                                                                                                                                                                                   this.world,
                                                                                                                                                                                                                                                   50
                                                                                                                                                                                                                                                );
                                                                                                                                                                                                                                             MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                .unregister(
                                                                                                                                                                                                                                                   this
                                                                                                                                                                                                                                                );
                                                                                                                                                                                                                                          }
                                                                                                                                                                                                                                       })
                                                                                                                                                                                                                                       .start(
                                                                                                                                                                                                                                          this.world,
                                                                                                                                                                                                                                          50
                                                                                                                                                                                                                                       );
                                                                                                                                                                                                                                    MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                       .unregister(
                                                                                                                                                                                                                                          this
                                                                                                                                                                                                                                       );
                                                                                                                                                                                                                                 }
                                                                                                                                                                                                                              })
                                                                                                                                                                                                                              .start(
                                                                                                                                                                                                                                 this.world,
                                                                                                                                                                                                                                 50
                                                                                                                                                                                                                              );
                                                                                                                                                                                                                           MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                              .unregister(
                                                                                                                                                                                                                                 this
                                                                                                                                                                                                                              );
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                     })
                                                                                                                                                                                                                     .start(
                                                                                                                                                                                                                        this.world,
                                                                                                                                                                                                                        50
                                                                                                                                                                                                                     );
                                                                                                                                                                                                                  MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                     .unregister(
                                                                                                                                                                                                                        this
                                                                                                                                                                                                                     );
                                                                                                                                                                                                               }
                                                                                                                                                                                                            })
                                                                                                                                                                                                            .start(
                                                                                                                                                                                                               this.world,
                                                                                                                                                                                                               50
                                                                                                                                                                                                            );
                                                                                                                                                                                                         MinecraftForge.EVENT_BUS
                                                                                                                                                                                                            .unregister(
                                                                                                                                                                                                               this
                                                                                                                                                                                                            );
                                                                                                                                                                                                      }
                                                                                                                                                                                                   })
                                                                                                                                                                                                   .start(
                                                                                                                                                                                                      this.world,
                                                                                                                                                                                                      50
                                                                                                                                                                                                   );
                                                                                                                                                                                                MinecraftForge.EVENT_BUS
                                                                                                                                                                                                   .unregister(
                                                                                                                                                                                                      this
                                                                                                                                                                                                   );
                                                                                                                                                                                             }
                                                                                                                                                                                          })
                                                                                                                                                                                          .start(
                                                                                                                                                                                             this.world,
                                                                                                                                                                                             50
                                                                                                                                                                                          );
                                                                                                                                                                                       MinecraftForge.EVENT_BUS
                                                                                                                                                                                          .unregister(
                                                                                                                                                                                             this
                                                                                                                                                                                          );
                                                                                                                                                                                    }
                                                                                                                                                                                 })
                                                                                                                                                                                 .start(
                                                                                                                                                                                    this.world,
                                                                                                                                                                                    100
                                                                                                                                                                                 );
                                                                                                                                                                              MinecraftForge.EVENT_BUS
                                                                                                                                                                                 .unregister(
                                                                                                                                                                                    this
                                                                                                                                                                                 );
                                                                                                                                                                           }
                                                                                                                                                                        })
                                                                                                                                                                        .start(
                                                                                                                                                                           this.world,
                                                                                                                                                                           100
                                                                                                                                                                        );
                                                                                                                                                                     MinecraftForge.EVENT_BUS
                                                                                                                                                                        .unregister(
                                                                                                                                                                           this
                                                                                                                                                                        );
                                                                                                                                                                  }
                                                                                                                                                               })
                                                                                                                                                               .start(
                                                                                                                                                                  this.world,
                                                                                                                                                                  100
                                                                                                                                                               );
                                                                                                                                                            MinecraftForge.EVENT_BUS
                                                                                                                                                               .unregister(
                                                                                                                                                                  this
                                                                                                                                                               );
                                                                                                                                                         }
                                                                                                                                                      })
                                                                                                                                                      .start(
                                                                                                                                                         this.world,
                                                                                                                                                         120
                                                                                                                                                      );
                                                                                                                                                   MinecraftForge.EVENT_BUS
                                                                                                                                                      .unregister(
                                                                                                                                                         this
                                                                                                                                                      );
                                                                                                                                                }
                                                                                                                                             })
                                                                                                                                             .start(
                                                                                                                                                this.world, 60
                                                                                                                                             );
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
                                                                                                                        MinecraftForge.EVENT_BUS
                                                                                                                           .unregister(this);
                                                                                                                     }
                                                                                                                  })
                                                                                                                  .start(this.world, 60);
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
                                          .start(this.world, 20);
                                       MinecraftForge.EVENT_BUS.unregister(this);
                                    }
                                 })
                                 .start(this.world, 100);
                              MinecraftForge.EVENT_BUS.unregister(this);
                           }
                        })
                        .start(this.world, 100);
                  }

                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, 100);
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
                  if (!this.world.getEntitiesOfClass(WitherGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()) {
                     if (!this.world.isClientSide()) {
                        MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                        if (_mcserv != null) {
                           _mcserv.getPlayerList()
                              .broadcastSystemMessage(Component.literal("<The Transcendent Soul> What have you done, Wither God?"), false);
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
                                          Component.literal("<Wither God> Impossible... You died quadrillions, if not, quintillions of years ago!"), false);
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
                                                .broadcastSystemMessage(Component.literal("<The Transcendent Soul> But here I am."), false);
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
                                                         .broadcastSystemMessage(Component.literal("<Wither God> Feel my wrath!!!!"), false);
                                                   }
                                                }

                                                TheStrongestModVariables.MapVariables.get(this.world).IsDimensionBeingDestroyed = true;
                                                TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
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
                                                                     Component.literal("<The Transcendent Soul> Stop that. You're destroying the universe."), false);
                                                            }
                                                         }

                                                         TheStrongestModVariables.MapVariables.get(this.world).IsDimensionBeingDestroyed = false;
                                                         TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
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
                                                                                 "<The Transcendent Soul> I won't let you destroy any more universes."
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
                                                                                       Component.literal("<Wither God> What... How, did you do that??!!"), false);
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
                                                                                                   "<The Transcendent Soul> Now I can see why I was summoned here. No other being could beat you, other than maybe the Omnipotent God, or me."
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
                                                                                                            "<The Transcendent Soul> While that's happening, let me restore all the universes that you've destroyed."
                                                                                                         ), false);
                                                                                                }
                                                                                             }

                                                                                             if (!this.world.isClientSide()) {
                                                                                                MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                if (_mcserv != null) {
                                                                                                   _mcserv.getPlayerList()
                                                                                                      .broadcastSystemMessage(
                                                                                                         Component.literal(
                                                                                                            "ALL UNIVERSES HAVE BEEN RESTORED!!!"
                                                                                                         ), false);
                                                                                                }
                                                                                             }

                                                                                             TheStrongestModVariables.MapVariables.get(this.world).IsOverworldDestroyed = false;
                                                                                             TheStrongestModVariables.MapVariables.get(this.world)
                                                                                                .syncData(this.world);
                                                                                             TheStrongestModVariables.MapVariables.get(this.world).IsNetherDestroyed = false;
                                                                                             TheStrongestModVariables.MapVariables.get(this.world)
                                                                                                .syncData(this.world);
                                                                                             TheStrongestModVariables.MapVariables.get(this.world).IsEndDestroyed = false;
                                                                                             TheStrongestModVariables.MapVariables.get(this.world)
                                                                                                .syncData(this.world);
                                                                                             TheStrongestModVariables.MapVariables.get(this.world).DoesExistWitherGod = false;
                                                                                             TheStrongestModVariables.MapVariables.get(this.world)
                                                                                                .syncData(this.world);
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
                                                                                                                     "<Wither God> This universe... ne...e... . . ."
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
                                                                                                               Vec3 _center = new Vec3(x, y, z);

                                                                                                               for (Entity entityiterator : this.world
                                                                                                                  .getEntitiesOfClass(
                                                                                                                     Entity.class,
                                                                                                                     new AABB(_center, _center).inflate(500.0),
                                                                                                                     e -> true
                                                                                                                  )
                                                                                                                  .stream()
                                                                                                                  .sorted(
                                                                                                                     Comparator.comparingDouble(
                                                                                                                        _entcnd -> _entcnd.distanceToSqr(_center)
                                                                                                                     )
                                                                                                                  )
                                                                                                                  .collect(Collectors.toList())) {
                                                                                                                  if (entityiterator instanceof WitherGodEntity
                                                                                                                     && !entityiterator.level().isClientSide()) {
                                                                                                                     entityiterator.discard();
                                                                                                                  }
                                                                                                               }

                                                                                                               if (!this.world.isClientSide()) {
                                                                                                                  MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                  if (_mcserv != null) {
                                                                                                                     _mcserv.getPlayerList()
                                                                                                                        .broadcastSystemMessage(
                                                                                                                           Component.literal(
                                                                                                                              "THE WITHER GOD HAS BEEN DEFEATED!!!"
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
                                                                                                                                       "<The Transcendent Soul> Not bad. Stronger than I thought, at least."
                                                                                                                                    ), false);
                                                                                                                           }
                                                                                                                        }

                                                                                                                        MinecraftForge.EVENT_BUS
                                                                                                                           .unregister(this);
                                                                                                                     }
                                                                                                                  })
                                                                                                                  .start(this.world, 100);
                                                                                                               MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                            }
                                                                                                         })
                                                                                                         .start(this.world, 50);
                                                                                                      MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                   }
                                                                                                })
                                                                                                .start(this.world, 50);
                                                                                             MinecraftForge.EVENT_BUS.unregister(this);
                                                                                          }
                                                                                       })
                                                                                       .start(this.world, 50);
                                                                                    MinecraftForge.EVENT_BUS.unregister(this);
                                                                                 }
                                                                              })
                                                                              .start(this.world, 50);
                                                                           MinecraftForge.EVENT_BUS.unregister(this);
                                                                        }
                                                                     })
                                                                     .start(this.world, 50);
                                                                  MinecraftForge.EVENT_BUS.unregister(this);
                                                               }
                                                            })
                                                            .start(this.world, 50);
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
                  }

                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, 100);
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
                  if (!this.world.getEntitiesOfClass(WitherGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 1000.0, 1000.0, 1000.0), e -> true).isEmpty()) {
                     if (!this.world.isClientSide()) {
                        MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                        if (_mcserv != null) {
                           _mcserv.getPlayerList()
                              .broadcastSystemMessage(
                                 Component.literal("<The Transcendent Soul> This universe doesn't need you here, Ancient Guardian."), false);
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
                                          Component.literal("<Ancient Guardian> Why are you here? You should've died a long time ago..."), false);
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
                                                   Component.literal("<The Transcendent Soul> I didn't, that's the thing."), false);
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
                                                            Component.literal("<Ancient Guardain> I must end this universe before you can interfere!!!"), false);
                                                   }
                                                }

                                                TheStrongestModVariables.MapVariables.get(this.world).IsDimensionBeingDestroyed = true;
                                                TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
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
                                                                     Component.literal("<The Transcendent Soul> Not going to let that happen."), false);
                                                            }
                                                         }

                                                         TheStrongestModVariables.MapVariables.get(this.world).IsDimensionBeingDestroyed = false;
                                                         TheStrongestModVariables.MapVariables.get(this.world).syncData(this.world);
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
                                                                                 "<The Transcendent Soul> I won't let you destroy any more universes."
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
                                                                                       Component.literal("<Ancient Guardian> You... I will defeat you!!!"), false);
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
                                                                                                   "<The Transcendent Soul> Stop with that already."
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
                                                                                                            "<The Transcendent Soul> While that's happening, let me restore all the universes that you've destroyed."
                                                                                                         ), false);
                                                                                                }
                                                                                             }

                                                                                             if (!this.world.isClientSide()) {
                                                                                                MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                if (_mcserv != null) {
                                                                                                   _mcserv.getPlayerList()
                                                                                                      .broadcastSystemMessage(
                                                                                                         Component.literal(
                                                                                                            "ALL UNIVERSES HAVE BEEN RESTORED!!!"
                                                                                                         ), false);
                                                                                                }
                                                                                             }

                                                                                             TheStrongestModVariables.MapVariables.get(this.world).IsOverworldDestroyed = false;
                                                                                             TheStrongestModVariables.MapVariables.get(this.world)
                                                                                                .syncData(this.world);
                                                                                             TheStrongestModVariables.MapVariables.get(this.world).IsNetherDestroyed = false;
                                                                                             TheStrongestModVariables.MapVariables.get(this.world)
                                                                                                .syncData(this.world);
                                                                                             TheStrongestModVariables.MapVariables.get(this.world).IsEndDestroyed = false;
                                                                                             TheStrongestModVariables.MapVariables.get(this.world)
                                                                                                .syncData(this.world);
                                                                                             TheStrongestModVariables.MapVariables.get(this.world).DoesExistAncientGuardian = false;
                                                                                             TheStrongestModVariables.MapVariables.get(this.world)
                                                                                                .syncData(this.world);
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
                                                                                                                     "<Ancient Guardian> No... You're draining... my... po..w...e...r... . . ."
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
                                                                                                               Vec3 _center = new Vec3(x, y, z);

                                                                                                               for (Entity entityiterator : this.world
                                                                                                                  .getEntitiesOfClass(
                                                                                                                     Entity.class,
                                                                                                                     new AABB(_center, _center).inflate(500.0),
                                                                                                                     e -> true
                                                                                                                  )
                                                                                                                  .stream()
                                                                                                                  .sorted(
                                                                                                                     Comparator.comparingDouble(
                                                                                                                        _entcnd -> _entcnd.distanceToSqr(_center)
                                                                                                                     )
                                                                                                                  )
                                                                                                                  .collect(Collectors.toList())) {
                                                                                                                  if (entityiterator instanceof AncientGuardianEntity
                                                                                                                     && !entityiterator.level().isClientSide()) {
                                                                                                                     entityiterator.discard();
                                                                                                                  }
                                                                                                               }

                                                                                                               if (!this.world.isClientSide()) {
                                                                                                                  MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                                                                                                                  if (_mcserv != null) {
                                                                                                                     _mcserv.getPlayerList()
                                                                                                                        .broadcastSystemMessage(
                                                                                                                           Component.literal(
                                                                                                                              "THE ANCIENT GUARDIAN HAS BEEN DEFEATED!!!"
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
                                                                                                                                       "<The Transcendent Soul> He definetely grew a bit stronger than last time we met."
                                                                                                                                    ), false);
                                                                                                                           }
                                                                                                                        }

                                                                                                                        MinecraftForge.EVENT_BUS
                                                                                                                           .unregister(this);
                                                                                                                     }
                                                                                                                  })
                                                                                                                  .start(this.world, 100);
                                                                                                               MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                            }
                                                                                                         })
                                                                                                         .start(this.world, 50);
                                                                                                      MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                   }
                                                                                                })
                                                                                                .start(this.world, 50);
                                                                                             MinecraftForge.EVENT_BUS.unregister(this);
                                                                                          }
                                                                                       })
                                                                                       .start(this.world, 50);
                                                                                    MinecraftForge.EVENT_BUS.unregister(this);
                                                                                 }
                                                                              })
                                                                              .start(this.world, 50);
                                                                           MinecraftForge.EVENT_BUS.unregister(this);
                                                                        }
                                                                     })
                                                                     .start(this.world, 50);
                                                                  MinecraftForge.EVENT_BUS.unregister(this);
                                                               }
                                                            })
                                                            .start(this.world, 50);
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
                  }

                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, 100);
      }
   }
}
