package net.mcreator.overpoweredbossesmod.world.features.treedecorators;

import com.mojang.serialization.Codec;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTreeDecorators;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public class MythicalBiomeOfLifeTrunkDecorator extends TreeDecorator {
   public static final MythicalBiomeOfLifeTrunkDecorator INSTANCE = new MythicalBiomeOfLifeTrunkDecorator();
   public static final Codec<MythicalBiomeOfLifeTrunkDecorator> CODEC = Codec.unit(() -> INSTANCE);

   @Override
   protected TreeDecoratorType<?> type() {
      return TheStrongestModTreeDecorators.MYTHICAL_BIOME_OF_LIFE_TREE_TRUNK_DECORATOR.get();
   }

   @Override
   public void place(TreeDecorator.Context context) {
      context.logs().forEach(blockpos -> {
         if (context.random().nextInt(3) > 0) {
            BlockPos bp = blockpos.below();
            if (context.isAir(bp)) {
               context.setBlock(blockpos, Blocks.VINE.defaultBlockState());
            }
         }
      });
   }
}
