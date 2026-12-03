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

public class OmniGodTenPercentSpawnsProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      if (!world.isClientSide()) {
         MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
         if (_mcserv != null) {
            _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> Yes... It's leaking... My true power."), false);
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
                     _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> The seal is finally being broken..."), false);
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
                                    Component.literal("<Omnipotent God> Just a little more, mortal. Just a little more."), false);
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
                                          .broadcastSystemMessage(
                                             Component.literal("<Omnipotent God> You're only making things worse, and you don't even realize it, do you?"), false);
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
                                                      Component.literal("<Omnipotent God> You... I know you will break my seal."), false);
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
                                                                  "<Omnipotent God> And I will destroy everything... And rule the multiverse again."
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
