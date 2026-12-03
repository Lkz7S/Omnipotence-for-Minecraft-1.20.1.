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

public class OmniGodAwakenedSpawnsProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      if (!world.isClientSide()) {
         MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
         if (_mcserv != null) {
            _mcserv.getPlayerList()
               .broadcastSystemMessage(
                  Component.literal("<Omnipotent God> I can say with confidence... You're definetely the strongest I've met."), false);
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
                     _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> After all..."), false);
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
                                    Component.literal("<Omnipotent God> You managed to destroy the powerful forcefield that contained my power..."), false);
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
                                          .broadcastSystemMessage(Component.literal("<Omnipotent God> I feel it... I'm... Stronger."), false);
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
                                                      Component.literal("<Omnipotent God> Just a bit more, and I'll restore my full power."), false);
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
                                                               Component.literal("<Omnipotent God> And I will destroy you, and any mortal who interferes."), false);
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
