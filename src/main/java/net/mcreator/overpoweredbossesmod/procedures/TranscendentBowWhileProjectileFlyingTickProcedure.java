package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class TranscendentBowWhileProjectileFlyingTickProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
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
            if (this.world instanceof Level _level && !_level.isClientSide()) {
               _level.explode(null, x, y, z, 10.0F, Level.ExplosionInteraction.TNT);
            }

            MinecraftForge.EVENT_BUS.unregister(this);
         }
      }).start(world, 20);
   }
}
