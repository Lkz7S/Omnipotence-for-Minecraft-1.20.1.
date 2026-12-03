package net.mcreator.overpoweredbossesmod.world.features.treedecorators;

import com.mojang.serialization.Codec;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTreeDecorators;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public class FrozenMythicalBiomeTrunkDecorator extends TreeDecorator {
   public static final FrozenMythicalBiomeTrunkDecorator INSTANCE = new FrozenMythicalBiomeTrunkDecorator();
   public static final Codec<FrozenMythicalBiomeTrunkDecorator> CODEC = Codec.unit(() -> INSTANCE);

   @Override
   protected TreeDecoratorType<?> type() {
      return TheStrongestModTreeDecorators.FROZEN_MYTHICAL_BIOME_TREE_TRUNK_DECORATOR.get();
   }

   @Override
   public void place(TreeDecorator.Context context) {
      context.logs().forEach(blockpos -> {
         if (context.random().nextInt(3) > 0) {
            BlockPos bp = blockpos.below();
            if (context.isAir(bp)) {
               context.setBlock(blockpos, Blocks.CAVE_VINES.defaultBlockState());
            }
         }
      });
   }
}
