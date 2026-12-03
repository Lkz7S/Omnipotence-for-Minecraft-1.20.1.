package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlocks;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class HighGodTierEntityDiesProcedure {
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
            for (int index0 = 0; index0 < Mth.nextInt(RandomSource.create(), 1, 5); index0++) {
               LevelAccessor entityToSpawn = this.world;
               if (entityToSpawn instanceof Level) {
                  Level _level = (Level)entityToSpawn;
                  if (!_level.isClientSide()) {
                     ItemEntity entityToSpawnx = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.GODLY.get()));
                     entityToSpawnx.setPickUpDelay(10);
                     _level.addFreshEntity(entityToSpawnx);
                  }
               }
            }

            for (int index1 = 0; index1 < Mth.nextInt(RandomSource.create(), 1, 10); index1++) {
               LevelAccessor var11 = this.world;
               if (var11 instanceof Level) {
                  Level _level = (Level)var11;
                  if (!_level.isClientSide()) {
                     ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.ABYSSAL.get()));
                     entityToSpawn.setPickUpDelay(10);
                     _level.addFreshEntity(entityToSpawn);
                  }
               }
            }

            for (int index2 = 0; index2 < Mth.nextInt(RandomSource.create(), 1, 10); index2++) {
               LevelAccessor var13 = this.world;
               if (var13 instanceof Level) {
                  Level _level = (Level)var13;
                  if (!_level.isClientSide()) {
                     ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModBlocks.MULTI_DIMENSIONAL_MATTER.get()));
                     entityToSpawn.setPickUpDelay(10);
                     _level.addFreshEntity(entityToSpawn);
                  }
               }
            }

            for (int index3 = 0; index3 < Mth.nextInt(RandomSource.create(), 1, 10); index3++) {
               LevelAccessor var15 = this.world;
               if (var15 instanceof Level) {
                  Level _level = (Level)var15;
                  if (!_level.isClientSide()) {
                     ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModBlocks.STAR_CLUSTER.get()));
                     entityToSpawn.setPickUpDelay(10);
                     _level.addFreshEntity(entityToSpawn);
                  }
               }
            }

            MinecraftForge.EVENT_BUS.unregister(this);
         }
      }).start(world, 100);
   }
}
