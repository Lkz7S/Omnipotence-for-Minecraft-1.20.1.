package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class OmniGodReleasedSpawnsProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      if (!world.isClientSide()) {
         MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
         if (_mcserv != null) {
            _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> You've helped me release 1% of my energy..."), false);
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
                     _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> My EYES have awakened."), false);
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
                                    Component.literal("<Omnipotent God> Mortal, you have no idea what you have done bringing me here into the world..."), false);
                           }
                        }

                        if (this.world instanceof Level _level && !_level.isClientSide()) {
                           _level.explode(null, x, y, z, 10.0F, Level.ExplosionInteraction.TNT);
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
                                          .broadcastSystemMessage(Component.literal("<Omnipotent God> I warned you. You should've ran."), false);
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
                                                   .broadcastSystemMessage(Component.literal("<Omnipotent God> Now, you must be punished."), false);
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
                                                                  "<Omnipotent God> Not just you, mortal. This entire dimension. No, this entire UNIVERSE will be punished."
                                                               ), false);
                                                      }
                                                   }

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
         .start(world, 100);
   }
}
