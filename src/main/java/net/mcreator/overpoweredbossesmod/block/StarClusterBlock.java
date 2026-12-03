package net.mcreator.overpoweredbossesmod.block;

import java.util.Collections;
import java.util.List;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.util.ForgeSoundType;

public class StarClusterBlock extends Block {
   public StarClusterBlock() {
      super(
         Properties.of()
            .sound(
               new ForgeSoundType(
                  1.0F,
                  1.0F,
                  () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("entity.generic.explode")),
                  () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("block.fire.ambient")),
                  () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("block.fire.extinguish")),
                  () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("entity.generic.explode")),
                  () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("entity.generic.explode"))
               )
            )
            .strength(64000.0F)
            .lightLevel(s -> 15)
            .hasPostProcess((bs, br, bp) -> true)
            .emissiveRendering((bs, br, bp) -> true)
      );
   }

   @Override
   public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
      return true;
   }

   @Override
   public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
      return 0;
   }

   @Override
   public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
      List<ItemStack> dropsOriginal = super.getDrops(state, builder);
      return !dropsOriginal.isEmpty() ? dropsOriginal : Collections.singletonList(new ItemStack(this, 1));
   }

   @OnlyIn(Dist.CLIENT)
   public static void registerRenderLayer() {
      ItemBlockRenderTypes.setRenderLayer((Block)TheStrongestModBlocks.STAR_CLUSTER.get(), renderType -> renderType == RenderType.translucent());
   }
}
