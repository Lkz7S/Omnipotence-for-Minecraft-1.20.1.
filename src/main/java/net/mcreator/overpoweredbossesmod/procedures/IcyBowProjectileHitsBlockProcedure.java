package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class IcyBowProjectileHitsBlockProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      world.setBlock(BlockPos.containing(x, y, z), Blocks.ICE.defaultBlockState(), 3);
      world.setBlock(BlockPos.containing(x, y + 1.0, z), Blocks.SNOW.defaultBlockState(), 3);

      for (int index0 = 0; index0 < 200; index0++) {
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
                  if (this.world instanceof ServerLevel _level) {
                     _level.sendParticles(ParticleTypes.CAMPFIRE_SIGNAL_SMOKE, x, y, z, 50, 10.0, 10.0, 10.0, 0.0);
                  }

                  for (int index1 = 0; index1 < 10; index1++) {
                     this.world
                        .addParticle(
                           ParticleTypes.SNOWFLAKE,
                           x + (double)Mth.nextInt(RandomSource.create(), -5, 5),
                           y + 10.0,
                           z + (double)Mth.nextInt(RandomSource.create(), -5, 5),
                           0.0,
                           -0.5,
                           0.0
                        );
                  }

                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            })
            .start(world, Mth.nextInt(RandomSource.create(), 1, 400));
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
            if (this.world instanceof ServerLevel _level) {
               _level.sendParticles(ParticleTypes.CAMPFIRE_SIGNAL_SMOKE, x, y, z, 50, 10.0, 10.0, 10.0, 0.0);
            }

            MinecraftForge.EVENT_BUS.unregister(this);
         }
      }).start(world, 5);
   }
}
