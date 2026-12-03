package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import java.util.ArrayList;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ShakePlayersProcedure {
   public static void execute(LevelAccessor world) {
      for (Entity entityiterator : new ArrayList<Entity>(world.players())) {
         entityiterator.setDeltaMovement(
            new Vec3((double)Mth.nextInt(RandomSource.create(), -10, 10), (double)Mth.nextInt(RandomSource.create(), -10, 10), (double)Mth.nextInt(RandomSource.create(), -10, 10))
         );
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
                  entityiterator.setDeltaMovement(
                     new Vec3(
                        (double)Mth.nextInt(RandomSource.create(), -10, 10), (double)Mth.nextInt(RandomSource.create(), -10, 10), (double)Mth.nextInt(RandomSource.create(), -10, 10)
                     )
                  );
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
                           entityiterator.setDeltaMovement(
                              new Vec3(
                                 (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                 (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                 (double)Mth.nextInt(RandomSource.create(), -10, 10)
                              )
                           );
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
                                    entityiterator.setDeltaMovement(
                                       new Vec3(
                                          (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                          (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                          (double)Mth.nextInt(RandomSource.create(), -10, 10)
                                       )
                                    );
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
                                             entityiterator.setDeltaMovement(
                                                new Vec3(
                                                   (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                   (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                   (double)Mth.nextInt(RandomSource.create(), -10, 10)
                                                )
                                             );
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
                                                      entityiterator.setDeltaMovement(
                                                         new Vec3(
                                                            (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                            (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                            (double)Mth.nextInt(RandomSource.create(), -10, 10)
                                                         )
                                                      );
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
                                                               entityiterator.setDeltaMovement(
                                                                  new Vec3(
                                                                     (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                     (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                     (double)Mth.nextInt(RandomSource.create(), -10, 10)
                                                                  )
                                                               );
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
                                                                        entityiterator.setDeltaMovement(
                                                                           new Vec3(
                                                                              (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                              (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                              (double)Mth.nextInt(RandomSource.create(), -10, 10)
                                                                           )
                                                                        );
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
                                                                                 entityiterator.setDeltaMovement(
                                                                                    new Vec3(
                                                                                       (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                                       (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                                       (double)Mth.nextInt(RandomSource.create(), -10, 10)
                                                                                    )
                                                                                 );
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
                                                                                          entityiterator.setDeltaMovement(
                                                                                             new Vec3(
                                                                                                (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                                                (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                                                (double)Mth.nextInt(RandomSource.create(), -10, 10)
                                                                                             )
                                                                                          );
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
                                                                                                   entityiterator.setDeltaMovement(
                                                                                                      new Vec3(
                                                                                                         (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                                                         (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                                                         (double)Mth.nextInt(RandomSource.create(), -10, 10)
                                                                                                      )
                                                                                                   );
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
                                                                                                         for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                            this.world.players()
                                                                                                         )) {
                                                                                                            entityiterator.setDeltaMovement(
                                                                                                               new Vec3(
                                                                                                                  (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                                                                  (double)Mth.nextInt(RandomSource.create(), -10, 10),
                                                                                                                  (double)Mth.nextInt(RandomSource.create(), -10, 10)
                                                                                                               )
                                                                                                            );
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
                                                                                                                  for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                     this.world.players()
                                                                                                                  )) {
                                                                                                                     entityiterator.setDeltaMovement(
                                                                                                                        new Vec3(
                                                                                                                           (double)Mth.nextInt(
                                                                                                                              RandomSource.create(), -10, 10
                                                                                                                           ),
                                                                                                                           (double)Mth.nextInt(
                                                                                                                              RandomSource.create(), -10, 10
                                                                                                                           ),
                                                                                                                           (double)Mth.nextInt(
                                                                                                                              RandomSource.create(), -10, 10
                                                                                                                           )
                                                                                                                        )
                                                                                                                     );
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
                                                                                                                           for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                              this.world.players()
                                                                                                                           )) {
                                                                                                                              entityiterator.setDeltaMovement(
                                                                                                                                 new Vec3(
                                                                                                                                    (double)Mth.nextInt(
                                                                                                                                       RandomSource.create(), -10, 10
                                                                                                                                    ),
                                                                                                                                    (double)Mth.nextInt(
                                                                                                                                       RandomSource.create(), -10, 10
                                                                                                                                    ),
                                                                                                                                    (double)Mth.nextInt(
                                                                                                                                       RandomSource.create(), -10, 10
                                                                                                                                    )
                                                                                                                                 )
                                                                                                                              );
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
                                                                                                                                    for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                       this.world.players()
                                                                                                                                    )) {
                                                                                                                                       entityiterator.setDeltaMovement(
                                                                                                                                          new Vec3(
                                                                                                                                             (double)Mth.nextInt(
                                                                                                                                                RandomSource.create(),
                                                                                                                                                -10,
                                                                                                                                                10
                                                                                                                                             ),
                                                                                                                                             (double)Mth.nextInt(
                                                                                                                                                RandomSource.create(),
                                                                                                                                                -10,
                                                                                                                                                10
                                                                                                                                             ),
                                                                                                                                             (double)Mth.nextInt(
                                                                                                                                                RandomSource.create(),
                                                                                                                                                -10,
                                                                                                                                                10
                                                                                                                                             )
                                                                                                                                          )
                                                                                                                                       );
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
                                                                                                                                             for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                this.world
                                                                                                                                                   .players()
                                                                                                                                             )) {
                                                                                                                                                entityiterator.setDeltaMovement(
                                                                                                                                                   new Vec3(
                                                                                                                                                      (double)Mth.nextInt(
                                                                                                                                                         RandomSource.create(),
                                                                                                                                                         -10,
                                                                                                                                                         10
                                                                                                                                                      ),
                                                                                                                                                      (double)Mth.nextInt(
                                                                                                                                                         RandomSource.create(),
                                                                                                                                                         -10,
                                                                                                                                                         10
                                                                                                                                                      ),
                                                                                                                                                      (double)Mth.nextInt(
                                                                                                                                                         RandomSource.create(),
                                                                                                                                                         -10,
                                                                                                                                                         10
                                                                                                                                                      )
                                                                                                                                                   )
                                                                                                                                                );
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
                                                                                                                                                      for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                         this.world
                                                                                                                                                            .players()
                                                                                                                                                      )) {
                                                                                                                                                         entityiterator.setDeltaMovement(
                                                                                                                                                            new Vec3(
                                                                                                                                                               (double)Mth.nextInt(
                                                                                                                                                                  RandomSource.create(),
                                                                                                                                                                  -10,
                                                                                                                                                                  10
                                                                                                                                                               ),
                                                                                                                                                               (double)Mth.nextInt(
                                                                                                                                                                  RandomSource.create(),
                                                                                                                                                                  -10,
                                                                                                                                                                  10
                                                                                                                                                               ),
                                                                                                                                                               (double)Mth.nextInt(
                                                                                                                                                                  RandomSource.create(),
                                                                                                                                                                  -10,
                                                                                                                                                                  10
                                                                                                                                                               )
                                                                                                                                                            )
                                                                                                                                                         );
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
                                                                                                                                                               for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                  this.world
                                                                                                                                                                     .players()
                                                                                                                                                               )) {
                                                                                                                                                                  entityiterator.setDeltaMovement(
                                                                                                                                                                     new Vec3(
                                                                                                                                                                        (double)Mth.nextInt(
                                                                                                                                                                           RandomSource.create(),
                                                                                                                                                                           -10,
                                                                                                                                                                           10
                                                                                                                                                                        ),
                                                                                                                                                                        (double)Mth.nextInt(
                                                                                                                                                                           RandomSource.create(),
                                                                                                                                                                           -10,
                                                                                                                                                                           10
                                                                                                                                                                        ),
                                                                                                                                                                        (double)Mth.nextInt(
                                                                                                                                                                           RandomSource.create(),
                                                                                                                                                                           -10,
                                                                                                                                                                           10
                                                                                                                                                                        )
                                                                                                                                                                     )
                                                                                                                                                                  );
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
                                                                                                                                                                        for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                           this.world
                                                                                                                                                                              .players()
                                                                                                                                                                        )) {
                                                                                                                                                                           entityiterator.setDeltaMovement(
                                                                                                                                                                              new Vec3(
                                                                                                                                                                                 (double)Mth.nextInt(
                                                                                                                                                                                    RandomSource.create(),
                                                                                                                                                                                    -10,
                                                                                                                                                                                    10
                                                                                                                                                                                 ),
                                                                                                                                                                                 (double)Mth.nextInt(
                                                                                                                                                                                    RandomSource.create(),
                                                                                                                                                                                    -10,
                                                                                                                                                                                    10
                                                                                                                                                                                 ),
                                                                                                                                                                                 (double)Mth.nextInt(
                                                                                                                                                                                    RandomSource.create(),
                                                                                                                                                                                    -10,
                                                                                                                                                                                    10
                                                                                                                                                                                 )
                                                                                                                                                                              )
                                                                                                                                                                           );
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
                                                                                                                                                                                 for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                    this.world
                                                                                                                                                                                       .players()
                                                                                                                                                                                 )) {
                                                                                                                                                                                    entityiterator.setDeltaMovement(
                                                                                                                                                                                       new Vec3(
                                                                                                                                                                                          (double)Mth.nextInt(
                                                                                                                                                                                             RandomSource.create(),
                                                                                                                                                                                             -10,
                                                                                                                                                                                             10
                                                                                                                                                                                          ),
                                                                                                                                                                                          (double)Mth.nextInt(
                                                                                                                                                                                             RandomSource.create(),
                                                                                                                                                                                             -10,
                                                                                                                                                                                             10
                                                                                                                                                                                          ),
                                                                                                                                                                                          (double)Mth.nextInt(
                                                                                                                                                                                             RandomSource.create(),
                                                                                                                                                                                             -10,
                                                                                                                                                                                             10
                                                                                                                                                                                          )
                                                                                                                                                                                       )
                                                                                                                                                                                    );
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
                                                                                                                                                                                          for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                             this.world
                                                                                                                                                                                                .players()
                                                                                                                                                                                          )) {
                                                                                                                                                                                             entityiterator.setDeltaMovement(
                                                                                                                                                                                                new Vec3(
                                                                                                                                                                                                   (double)Mth.nextInt(
                                                                                                                                                                                                      RandomSource.create(),
                                                                                                                                                                                                      -10,
                                                                                                                                                                                                      10
                                                                                                                                                                                                   ),
                                                                                                                                                                                                   (double)Mth.nextInt(
                                                                                                                                                                                                      RandomSource.create(),
                                                                                                                                                                                                      -10,
                                                                                                                                                                                                      10
                                                                                                                                                                                                   ),
                                                                                                                                                                                                   (double)Mth.nextInt(
                                                                                                                                                                                                      RandomSource.create(),
                                                                                                                                                                                                      -10,
                                                                                                                                                                                                      10
                                                                                                                                                                                                   )
                                                                                                                                                                                                )
                                                                                                                                                                                             );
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
                                                                                                                                                                                                   for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                      this.world
                                                                                                                                                                                                         .players()
                                                                                                                                                                                                   )) {
                                                                                                                                                                                                      entityiterator.setDeltaMovement(
                                                                                                                                                                                                         new Vec3(
                                                                                                                                                                                                            (double)Mth.nextInt(
                                                                                                                                                                                                               RandomSource.create(),
                                                                                                                                                                                                               -10,
                                                                                                                                                                                                               10
                                                                                                                                                                                                            ),
                                                                                                                                                                                                            (double)Mth.nextInt(
                                                                                                                                                                                                               RandomSource.create(),
                                                                                                                                                                                                               -10,
                                                                                                                                                                                                               10
                                                                                                                                                                                                            ),
                                                                                                                                                                                                            (double)Mth.nextInt(
                                                                                                                                                                                                               RandomSource.create(),
                                                                                                                                                                                                               -10,
                                                                                                                                                                                                               10
                                                                                                                                                                                                            )
                                                                                                                                                                                                         )
                                                                                                                                                                                                      );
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
                                                                                                                                                                                                            for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                               this.world
                                                                                                                                                                                                                  .players()
                                                                                                                                                                                                            )) {
                                                                                                                                                                                                               entityiterator.setDeltaMovement(
                                                                                                                                                                                                                  new Vec3(
                                                                                                                                                                                                                     (double)Mth.nextInt(
                                                                                                                                                                                                                        RandomSource.create(),
                                                                                                                                                                                                                        -10,
                                                                                                                                                                                                                        10
                                                                                                                                                                                                                     ),
                                                                                                                                                                                                                     (double)Mth.nextInt(
                                                                                                                                                                                                                        RandomSource.create(),
                                                                                                                                                                                                                        -10,
                                                                                                                                                                                                                        10
                                                                                                                                                                                                                     ),
                                                                                                                                                                                                                     (double)Mth.nextInt(
                                                                                                                                                                                                                        RandomSource.create(),
                                                                                                                                                                                                                        -10,
                                                                                                                                                                                                                        10
                                                                                                                                                                                                                     )
                                                                                                                                                                                                                  )
                                                                                                                                                                                                               );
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
                                                                                                                                                                                                                     for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                        this.world
                                                                                                                                                                                                                           .players()
                                                                                                                                                                                                                     )) {
                                                                                                                                                                                                                        entityiterator.setDeltaMovement(
                                                                                                                                                                                                                           new Vec3(
                                                                                                                                                                                                                              (double)Mth.nextInt(
                                                                                                                                                                                                                                 RandomSource.create(),
                                                                                                                                                                                                                                 -10,
                                                                                                                                                                                                                                 10
                                                                                                                                                                                                                              ),
                                                                                                                                                                                                                              (double)Mth.nextInt(
                                                                                                                                                                                                                                 RandomSource.create(),
                                                                                                                                                                                                                                 -10,
                                                                                                                                                                                                                                 10
                                                                                                                                                                                                                              ),
                                                                                                                                                                                                                              (double)Mth.nextInt(
                                                                                                                                                                                                                                 RandomSource.create(),
                                                                                                                                                                                                                                 -10,
                                                                                                                                                                                                                                 10
                                                                                                                                                                                                                              )
                                                                                                                                                                                                                           )
                                                                                                                                                                                                                        );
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
                                                                                                                                                                                                                              for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                                 this.world
                                                                                                                                                                                                                                    .players()
                                                                                                                                                                                                                              )) {
                                                                                                                                                                                                                                 entityiterator.setDeltaMovement(
                                                                                                                                                                                                                                    new Vec3(
                                                                                                                                                                                                                                       (double)Mth.nextInt(
                                                                                                                                                                                                                                          RandomSource.create(),
                                                                                                                                                                                                                                          -10,
                                                                                                                                                                                                                                          10
                                                                                                                                                                                                                                       ),
                                                                                                                                                                                                                                       (double)Mth.nextInt(
                                                                                                                                                                                                                                          RandomSource.create(),
                                                                                                                                                                                                                                          -10,
                                                                                                                                                                                                                                          10
                                                                                                                                                                                                                                       ),
                                                                                                                                                                                                                                       (double)Mth.nextInt(
                                                                                                                                                                                                                                          RandomSource.create(),
                                                                                                                                                                                                                                          -10,
                                                                                                                                                                                                                                          10
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                 );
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
                                                                                                                                                                                                                                       for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                                          this.world
                                                                                                                                                                                                                                             .players()
                                                                                                                                                                                                                                       )) {
                                                                                                                                                                                                                                          entityiterator.setDeltaMovement(
                                                                                                                                                                                                                                             new Vec3(
                                                                                                                                                                                                                                                (double)Mth.nextInt(
                                                                                                                                                                                                                                                   RandomSource.create(),
                                                                                                                                                                                                                                                   -10,
                                                                                                                                                                                                                                                   10
                                                                                                                                                                                                                                                ),
                                                                                                                                                                                                                                                (double)Mth.nextInt(
                                                                                                                                                                                                                                                   RandomSource.create(),
                                                                                                                                                                                                                                                   -10,
                                                                                                                                                                                                                                                   10
                                                                                                                                                                                                                                                ),
                                                                                                                                                                                                                                                (double)Mth.nextInt(
                                                                                                                                                                                                                                                   RandomSource.create(),
                                                                                                                                                                                                                                                   -10,
                                                                                                                                                                                                                                                   10
                                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                          );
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
                                                                                                                                                                                                                                                for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                                                   this.world
                                                                                                                                                                                                                                                      .players()
                                                                                                                                                                                                                                                )) {
                                                                                                                                                                                                                                                   entityiterator.setDeltaMovement(
                                                                                                                                                                                                                                                      new Vec3(
                                                                                                                                                                                                                                                         (double)Mth.nextInt(
                                                                                                                                                                                                                                                            RandomSource.create(),
                                                                                                                                                                                                                                                            -10,
                                                                                                                                                                                                                                                            10
                                                                                                                                                                                                                                                         ),
                                                                                                                                                                                                                                                         (double)Mth.nextInt(
                                                                                                                                                                                                                                                            RandomSource.create(),
                                                                                                                                                                                                                                                            -10,
                                                                                                                                                                                                                                                            10
                                                                                                                                                                                                                                                         ),
                                                                                                                                                                                                                                                         (double)Mth.nextInt(
                                                                                                                                                                                                                                                            RandomSource.create(),
                                                                                                                                                                                                                                                            -10,
                                                                                                                                                                                                                                                            10
                                                                                                                                                                                                                                                         )
                                                                                                                                                                                                                                                      )
                                                                                                                                                                                                                                                   );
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
                                                                                                                                                                                                                                                         for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                                                            this.world
                                                                                                                                                                                                                                                               .players()
                                                                                                                                                                                                                                                         )) {
                                                                                                                                                                                                                                                            entityiterator.setDeltaMovement(
                                                                                                                                                                                                                                                               new Vec3(
                                                                                                                                                                                                                                                                  (double)Mth.nextInt(
                                                                                                                                                                                                                                                                     RandomSource.create(),
                                                                                                                                                                                                                                                                     -10,
                                                                                                                                                                                                                                                                     10
                                                                                                                                                                                                                                                                  ),
                                                                                                                                                                                                                                                                  (double)Mth.nextInt(
                                                                                                                                                                                                                                                                     RandomSource.create(),
                                                                                                                                                                                                                                                                     -10,
                                                                                                                                                                                                                                                                     10
                                                                                                                                                                                                                                                                  ),
                                                                                                                                                                                                                                                                  (double)Mth.nextInt(
                                                                                                                                                                                                                                                                     RandomSource.create(),
                                                                                                                                                                                                                                                                     -10,
                                                                                                                                                                                                                                                                     10
                                                                                                                                                                                                                                                                  )
                                                                                                                                                                                                                                                               )
                                                                                                                                                                                                                                                            );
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
                                                                                                                                                                                                                                                                  for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                                                                     this.world
                                                                                                                                                                                                                                                                        .players()
                                                                                                                                                                                                                                                                  )) {
                                                                                                                                                                                                                                                                     entityiterator.setDeltaMovement(
                                                                                                                                                                                                                                                                        new Vec3(
                                                                                                                                                                                                                                                                           (double)Mth.nextInt(
                                                                                                                                                                                                                                                                              RandomSource.create(),
                                                                                                                                                                                                                                                                              -10,
                                                                                                                                                                                                                                                                              10
                                                                                                                                                                                                                                                                           ),
                                                                                                                                                                                                                                                                           (double)Mth.nextInt(
                                                                                                                                                                                                                                                                              RandomSource.create(),
                                                                                                                                                                                                                                                                              -10,
                                                                                                                                                                                                                                                                              10
                                                                                                                                                                                                                                                                           ),
                                                                                                                                                                                                                                                                           (double)Mth.nextInt(
                                                                                                                                                                                                                                                                              RandomSource.create(),
                                                                                                                                                                                                                                                                              -10,
                                                                                                                                                                                                                                                                              10
                                                                                                                                                                                                                                                                           )
                                                                                                                                                                                                                                                                        )
                                                                                                                                                                                                                                                                     );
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
                                                                                                                                                                                                                                                                           for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                                                                              this.world
                                                                                                                                                                                                                                                                                 .players()
                                                                                                                                                                                                                                                                           )) {
                                                                                                                                                                                                                                                                              entityiterator.setDeltaMovement(
                                                                                                                                                                                                                                                                                 new Vec3(
                                                                                                                                                                                                                                                                                    (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                       RandomSource.create(),
                                                                                                                                                                                                                                                                                       -10,
                                                                                                                                                                                                                                                                                       10
                                                                                                                                                                                                                                                                                    ),
                                                                                                                                                                                                                                                                                    (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                       RandomSource.create(),
                                                                                                                                                                                                                                                                                       -10,
                                                                                                                                                                                                                                                                                       10
                                                                                                                                                                                                                                                                                    ),
                                                                                                                                                                                                                                                                                    (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                       RandomSource.create(),
                                                                                                                                                                                                                                                                                       -10,
                                                                                                                                                                                                                                                                                       10
                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                 )
                                                                                                                                                                                                                                                                              );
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
                                                                                                                                                                                                                                                                                    for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                                                                                       this.world
                                                                                                                                                                                                                                                                                          .players()
                                                                                                                                                                                                                                                                                    )) {
                                                                                                                                                                                                                                                                                       entityiterator.setDeltaMovement(
                                                                                                                                                                                                                                                                                          new Vec3(
                                                                                                                                                                                                                                                                                             (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                                RandomSource.create(),
                                                                                                                                                                                                                                                                                                -10,
                                                                                                                                                                                                                                                                                                10
                                                                                                                                                                                                                                                                                             ),
                                                                                                                                                                                                                                                                                             (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                                RandomSource.create(),
                                                                                                                                                                                                                                                                                                -10,
                                                                                                                                                                                                                                                                                                10
                                                                                                                                                                                                                                                                                             ),
                                                                                                                                                                                                                                                                                             (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                                RandomSource.create(),
                                                                                                                                                                                                                                                                                                -10,
                                                                                                                                                                                                                                                                                                10
                                                                                                                                                                                                                                                                                             )
                                                                                                                                                                                                                                                                                          )
                                                                                                                                                                                                                                                                                       );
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
                                                                                                                                                                                                                                                                                             for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                                                                                                this.world
                                                                                                                                                                                                                                                                                                   .players()
                                                                                                                                                                                                                                                                                             )) {
                                                                                                                                                                                                                                                                                                entityiterator.setDeltaMovement(
                                                                                                                                                                                                                                                                                                   new Vec3(
                                                                                                                                                                                                                                                                                                      (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                                         RandomSource.create(),
                                                                                                                                                                                                                                                                                                         -10,
                                                                                                                                                                                                                                                                                                         10
                                                                                                                                                                                                                                                                                                      ),
                                                                                                                                                                                                                                                                                                      (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                                         RandomSource.create(),
                                                                                                                                                                                                                                                                                                         -10,
                                                                                                                                                                                                                                                                                                         10
                                                                                                                                                                                                                                                                                                      ),
                                                                                                                                                                                                                                                                                                      (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                                         RandomSource.create(),
                                                                                                                                                                                                                                                                                                         -10,
                                                                                                                                                                                                                                                                                                         10
                                                                                                                                                                                                                                                                                                      )
                                                                                                                                                                                                                                                                                                   )
                                                                                                                                                                                                                                                                                                );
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
                                                                                                                                                                                                                                                                                                      for (Entity entityiterator : new ArrayList<Entity>(
                                                                                                                                                                                                                                                                                                         this.world
                                                                                                                                                                                                                                                                                                            .players()
                                                                                                                                                                                                                                                                                                      )) {
                                                                                                                                                                                                                                                                                                         entityiterator.setDeltaMovement(
                                                                                                                                                                                                                                                                                                            new Vec3(
                                                                                                                                                                                                                                                                                                               (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                                                  RandomSource.create(),
                                                                                                                                                                                                                                                                                                                  -10,
                                                                                                                                                                                                                                                                                                                  10
                                                                                                                                                                                                                                                                                                               ),
                                                                                                                                                                                                                                                                                                               (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                                                  RandomSource.create(),
                                                                                                                                                                                                                                                                                                                  -10,
                                                                                                                                                                                                                                                                                                                  10
                                                                                                                                                                                                                                                                                                               ),
                                                                                                                                                                                                                                                                                                               (double)Mth.nextInt(
                                                                                                                                                                                                                                                                                                                  RandomSource.create(),
                                                                                                                                                                                                                                                                                                                  -10,
                                                                                                                                                                                                                                                                                                                  10
                                                                                                                                                                                                                                                                                                               )
                                                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                                                         );
                                                                                                                                                                                                                                                                                                      }

                                                                                                                                                                                                                                                                                                      MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                                         .unregister(
                                                                                                                                                                                                                                                                                                            this
                                                                                                                                                                                                                                                                                                         );
                                                                                                                                                                                                                                                                                                   }
                                                                                                                                                                                                                                                                                                })
                                                                                                                                                                                                                                                                                                .start(
                                                                                                                                                                                                                                                                                                   this.world,
                                                                                                                                                                                                                                                                                                   1
                                                                                                                                                                                                                                                                                                );
                                                                                                                                                                                                                                                                                             MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                                .unregister(
                                                                                                                                                                                                                                                                                                   this
                                                                                                                                                                                                                                                                                                );
                                                                                                                                                                                                                                                                                          }
                                                                                                                                                                                                                                                                                       })
                                                                                                                                                                                                                                                                                       .start(
                                                                                                                                                                                                                                                                                          this.world,
                                                                                                                                                                                                                                                                                          1
                                                                                                                                                                                                                                                                                       );
                                                                                                                                                                                                                                                                                    MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                                       .unregister(
                                                                                                                                                                                                                                                                                          this
                                                                                                                                                                                                                                                                                       );
                                                                                                                                                                                                                                                                                 }
                                                                                                                                                                                                                                                                              })
                                                                                                                                                                                                                                                                              .start(
                                                                                                                                                                                                                                                                                 this.world,
                                                                                                                                                                                                                                                                                 1
                                                                                                                                                                                                                                                                              );
                                                                                                                                                                                                                                                                           MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                              .unregister(
                                                                                                                                                                                                                                                                                 this
                                                                                                                                                                                                                                                                              );
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                     })
                                                                                                                                                                                                                                                                     .start(
                                                                                                                                                                                                                                                                        this.world,
                                                                                                                                                                                                                                                                        1
                                                                                                                                                                                                                                                                     );
                                                                                                                                                                                                                                                                  MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                                     .unregister(
                                                                                                                                                                                                                                                                        this
                                                                                                                                                                                                                                                                     );
                                                                                                                                                                                                                                                               }
                                                                                                                                                                                                                                                            })
                                                                                                                                                                                                                                                            .start(
                                                                                                                                                                                                                                                               this.world,
                                                                                                                                                                                                                                                               1
                                                                                                                                                                                                                                                            );
                                                                                                                                                                                                                                                         MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                            .unregister(
                                                                                                                                                                                                                                                               this
                                                                                                                                                                                                                                                            );
                                                                                                                                                                                                                                                      }
                                                                                                                                                                                                                                                   })
                                                                                                                                                                                                                                                   .start(
                                                                                                                                                                                                                                                      this.world,
                                                                                                                                                                                                                                                      1
                                                                                                                                                                                                                                                   );
                                                                                                                                                                                                                                                MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                                   .unregister(
                                                                                                                                                                                                                                                      this
                                                                                                                                                                                                                                                   );
                                                                                                                                                                                                                                             }
                                                                                                                                                                                                                                          })
                                                                                                                                                                                                                                          .start(
                                                                                                                                                                                                                                             this.world,
                                                                                                                                                                                                                                             1
                                                                                                                                                                                                                                          );
                                                                                                                                                                                                                                       MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                          .unregister(
                                                                                                                                                                                                                                             this
                                                                                                                                                                                                                                          );
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                 })
                                                                                                                                                                                                                                 .start(
                                                                                                                                                                                                                                    this.world,
                                                                                                                                                                                                                                    1
                                                                                                                                                                                                                                 );
                                                                                                                                                                                                                              MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                                 .unregister(
                                                                                                                                                                                                                                    this
                                                                                                                                                                                                                                 );
                                                                                                                                                                                                                           }
                                                                                                                                                                                                                        })
                                                                                                                                                                                                                        .start(
                                                                                                                                                                                                                           this.world,
                                                                                                                                                                                                                           1
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                     MinecraftForge.EVENT_BUS
                                                                                                                                                                                                                        .unregister(
                                                                                                                                                                                                                           this
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                  }
                                                                                                                                                                                                               })
                                                                                                                                                                                                               .start(
                                                                                                                                                                                                                  this.world,
                                                                                                                                                                                                                  1
                                                                                                                                                                                                               );
                                                                                                                                                                                                            MinecraftForge.EVENT_BUS
                                                                                                                                                                                                               .unregister(
                                                                                                                                                                                                                  this
                                                                                                                                                                                                               );
                                                                                                                                                                                                         }
                                                                                                                                                                                                      })
                                                                                                                                                                                                      .start(
                                                                                                                                                                                                         this.world,
                                                                                                                                                                                                         1
                                                                                                                                                                                                      );
                                                                                                                                                                                                   MinecraftForge.EVENT_BUS
                                                                                                                                                                                                      .unregister(
                                                                                                                                                                                                         this
                                                                                                                                                                                                      );
                                                                                                                                                                                                }
                                                                                                                                                                                             })
                                                                                                                                                                                             .start(
                                                                                                                                                                                                this.world,
                                                                                                                                                                                                1
                                                                                                                                                                                             );
                                                                                                                                                                                          MinecraftForge.EVENT_BUS
                                                                                                                                                                                             .unregister(
                                                                                                                                                                                                this
                                                                                                                                                                                             );
                                                                                                                                                                                       }
                                                                                                                                                                                    })
                                                                                                                                                                                    .start(
                                                                                                                                                                                       this.world,
                                                                                                                                                                                       1
                                                                                                                                                                                    );
                                                                                                                                                                                 MinecraftForge.EVENT_BUS
                                                                                                                                                                                    .unregister(
                                                                                                                                                                                       this
                                                                                                                                                                                    );
                                                                                                                                                                              }
                                                                                                                                                                           })
                                                                                                                                                                           .start(
                                                                                                                                                                              this.world,
                                                                                                                                                                              1
                                                                                                                                                                           );
                                                                                                                                                                        MinecraftForge.EVENT_BUS
                                                                                                                                                                           .unregister(
                                                                                                                                                                              this
                                                                                                                                                                           );
                                                                                                                                                                     }
                                                                                                                                                                  })
                                                                                                                                                                  .start(
                                                                                                                                                                     this.world,
                                                                                                                                                                     1
                                                                                                                                                                  );
                                                                                                                                                               MinecraftForge.EVENT_BUS
                                                                                                                                                                  .unregister(
                                                                                                                                                                     this
                                                                                                                                                                  );
                                                                                                                                                            }
                                                                                                                                                         })
                                                                                                                                                         .start(
                                                                                                                                                            this.world,
                                                                                                                                                            1
                                                                                                                                                         );
                                                                                                                                                      MinecraftForge.EVENT_BUS
                                                                                                                                                         .unregister(
                                                                                                                                                            this
                                                                                                                                                         );
                                                                                                                                                   }
                                                                                                                                                })
                                                                                                                                                .start(
                                                                                                                                                   this.world,
                                                                                                                                                   1
                                                                                                                                                );
                                                                                                                                             MinecraftForge.EVENT_BUS
                                                                                                                                                .unregister(
                                                                                                                                                   this
                                                                                                                                                );
                                                                                                                                          }
                                                                                                                                       })
                                                                                                                                       .start(this.world, 1);
                                                                                                                                    MinecraftForge.EVENT_BUS
                                                                                                                                       .unregister(this);
                                                                                                                                 }
                                                                                                                              })
                                                                                                                              .start(this.world, 1);
                                                                                                                           MinecraftForge.EVENT_BUS
                                                                                                                              .unregister(this);
                                                                                                                        }
                                                                                                                     })
                                                                                                                     .start(this.world, 1);
                                                                                                                  MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                               }
                                                                                                            })
                                                                                                            .start(this.world, 1);
                                                                                                         MinecraftForge.EVENT_BUS.unregister(this);
                                                                                                      }
                                                                                                   })
                                                                                                   .start(this.world, 1);
                                                                                                MinecraftForge.EVENT_BUS.unregister(this);
                                                                                             }
                                                                                          })
                                                                                          .start(this.world, 1);
                                                                                       MinecraftForge.EVENT_BUS.unregister(this);
                                                                                    }
                                                                                 })
                                                                                 .start(this.world, 1);
                                                                              MinecraftForge.EVENT_BUS.unregister(this);
                                                                           }
                                                                        })
                                                                        .start(this.world, 1);
                                                                     MinecraftForge.EVENT_BUS.unregister(this);
                                                                  }
                                                               })
                                                               .start(this.world, 1);
                                                            MinecraftForge.EVENT_BUS.unregister(this);
                                                         }
                                                      })
                                                      .start(this.world, 1);
                                                   MinecraftForge.EVENT_BUS.unregister(this);
                                                }
                                             })
                                             .start(this.world, 1);
                                          MinecraftForge.EVENT_BUS.unregister(this);
                                       }
                                    })
                                    .start(this.world, 1);
                                 MinecraftForge.EVENT_BUS.unregister(this);
                              }
                           })
                           .start(this.world, 1);
                        MinecraftForge.EVENT_BUS.unregister(this);
                     }
                  })
                  .start(this.world, 1);
               MinecraftForge.EVENT_BUS.unregister(this);
            }
         })
         .start(world, 1);
   }
}
