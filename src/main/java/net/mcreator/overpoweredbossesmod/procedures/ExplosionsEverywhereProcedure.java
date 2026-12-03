package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ExplosionsEverywhereProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      for (int index0 = 0; index0 < 5; index0++) {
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
                     _level.explode(
                        null,
                        x + (double)Mth.nextInt(RandomSource.create(), -50, 50),
                        y + (double)Mth.nextInt(RandomSource.create(), -50, 50),
                        z + (double)Mth.nextInt(RandomSource.create(), -50, 50),
                        20.0F,
                        Level.ExplosionInteraction.TNT
                     );
                  }

                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, Mth.nextInt(RandomSource.create(), 0, 100));
      }

      if (world instanceof ServerLevel _level) {
         _level.getServer()
            .getCommands()
            .performPrefixedCommand(
               new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null)
                  .withSuppressedOutput(),
               "kill @e[type=item]"
            );
      }
   }
}
