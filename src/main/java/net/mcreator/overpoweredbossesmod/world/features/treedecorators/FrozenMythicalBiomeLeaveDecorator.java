package net.mcreator.overpoweredbossesmod.world.features.treedecorators;

import com.mojang.serialization.Codec;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTreeDecorators;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public class FrozenMythicalBiomeLeaveDecorator extends TreeDecorator {
   public static final FrozenMythicalBiomeLeaveDecorator INSTANCE = new FrozenMythicalBiomeLeaveDecorator();
   public static final Codec<FrozenMythicalBiomeLeaveDecorator> CODEC = Codec.unit(() -> INSTANCE);

   @Override
   protected TreeDecoratorType<?> type() {
      return TheStrongestModTreeDecorators.FROZEN_MYTHICAL_BIOME_TREE_LEAVE_DECORATOR.get();
   }

   @Override
   public void place(TreeDecorator.Context context) {
      context.leaves().forEach(blockpos -> {
         if (context.random().nextInt(4) == 0) {
            BlockPos bp = blockpos.below();
            if (context.isAir(bp)) {
               addVine(context, bp);
            }
         }
      });
   }

   private static void addVine(TreeDecorator.Context context, BlockPos blockPos) {
      context.setBlock(blockPos, Blocks.CAVE_VINES.defaultBlockState());
      int i = 4;

      for (BlockPos blockpos = blockPos.below(); context.isAir(blockpos) && i > 0; i--) {
         context.setBlock(blockpos, Blocks.CAVE_VINES.defaultBlockState());
         blockpos = blockpos.below();
      }
   }
}
