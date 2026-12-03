package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;

public class IcyPickaxeBlockDestroyedWithToolProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      world.setBlock(BlockPos.containing(x, y, z), Blocks.ICE.defaultBlockState(), 3);
   }
}
