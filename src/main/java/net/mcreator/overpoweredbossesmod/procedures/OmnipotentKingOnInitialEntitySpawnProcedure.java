package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class OmnipotentKingOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, Entity entity) {
      if (entity != null) {
         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal("<Omnipotent King> Hmph. I'll praise you for making it all the way here. However, you cannot defeat me."), false);
            }
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 999999, 1000000, false, false));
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
                              Component.literal("<Omnipotent King> I am the strongest. The strongest in the Multiverse."), false);
                     }
                  }

                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, 100);
      }
   }
}
