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

public class OmniGodContainedSpawneProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      if (!world.isClientSide()) {
         MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
         if (_mcserv != null) {
            _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> The world is unbalanced because of you..."), false);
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
                        .broadcastSystemMessage(Component.literal("<Omnipotent God> One after another... You take down my creations..."), false);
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
                                    Component.literal("<Omnipotent God> You are going to destroy everything... So before that can happen..."), false);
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
                                       _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> I must DESTROY you."), false);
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
                                                      Component.literal("<Omnipotent God> I feel it... I feel it... You're stronger than anyone I've met."), false);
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
                                                               Component.literal("<Omnipotent God> All the more reason for me to destroy you."), false);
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
