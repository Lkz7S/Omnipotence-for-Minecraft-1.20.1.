package net.mcreator.overpoweredbossesmod.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import java.util.Optional;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlocks;
import net.mcreator.overpoweredbossesmod.world.teleporter.TheCelestialDimensionPortalShape;
import net.mcreator.overpoweredbossesmod.world.teleporter.TheCelestialDimensionTeleporter;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.registries.ForgeRegistries;

public class TheCelestialDimensionPortalBlock extends NetherPortalBlock {
   public TheCelestialDimensionPortalBlock() {
      super(Properties.of().pushReaction(PushReaction.BLOCK).noCollission().randomTicks().strength(-1.0F).sound(SoundType.GLASS).lightLevel(s -> 15).noLootTable());
   }

   @Override
   public void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
   }

   public static void portalSpawn(Level world, BlockPos pos) {
      Optional<TheCelestialDimensionPortalShape> optional = TheCelestialDimensionPortalShape.findEmptyPortalShape(world, pos, Axis.X);
      if (optional.isPresent()) {
         optional.get().createPortalBlocks();
      }
   }

   @Override
   public BlockState updateShape(BlockState p_54928_, Direction p_54929_, BlockState p_54930_, LevelAccessor p_54931_, BlockPos p_54932_, BlockPos p_54933_) {
      Axis direction$axis = p_54929_.getAxis();
      Axis direction$axis1 = (Axis)p_54928_.getValue(AXIS);
      boolean flag = direction$axis1 != direction$axis && direction$axis.isHorizontal();
      return !flag && !p_54930_.is(this) && !new TheCelestialDimensionPortalShape(p_54931_, p_54932_, direction$axis1).isComplete()
         ? Blocks.AIR.defaultBlockState()
         : super.updateShape(p_54928_, p_54929_, p_54930_, p_54931_, p_54932_, p_54933_);
   }

   @OnlyIn(Dist.CLIENT)
   @Override
   public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
      for (int i = 0; i < 4; i++) {
         double px = (double)((float)pos.getX() + random.nextFloat());
         double py = (double)((float)pos.getY() + random.nextFloat());
         double pz = (double)((float)pos.getZ() + random.nextFloat());
         double vx = ((double)random.nextFloat() - 0.5) / 2.0;
         double vy = ((double)random.nextFloat() - 0.5) / 2.0;
         double vz = ((double)random.nextFloat() - 0.5) / 2.0;
         int j = random.nextInt(4) - 1;
         if (world.getBlockState(pos.west()).getBlock() != this && world.getBlockState(pos.east()).getBlock() != this) {
            px = (double)pos.getX() + 0.5 + 0.25 * (double)j;
            vx = (double)(random.nextFloat() * 2.0F * (float)j);
         } else {
            pz = (double)pos.getZ() + 0.5 + 0.25 * (double)j;
            vz = (double)(random.nextFloat() * 2.0F * (float)j);
         }

         world.addParticle(ParticleTypes.PORTAL, px, py, pz, vx, vy, vz);
      }

      if (random.nextInt(110) == 0) {
         world.playSound(
            null,
            (double)pos.getX() + 0.5,
            (double)pos.getY() + 0.5,
            (double)pos.getZ() + 0.5,
            (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.portal.ambient")),
            SoundSource.BLOCKS,
            0.5F,
            random.nextFloat() * 0.4F + 0.8F
         );
      }
   }

   @Override
   public void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
      if (!entity.isPassenger() && !entity.isVehicle() && entity.canChangeDimensions() && !entity.level().isClientSide()) {
         if (entity.isOnPortalCooldown()) {
            entity.setPortalCooldown();
         } else if (entity.level().dimension() != ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:the_celestial_dimension"))) {
            entity.setPortalCooldown();
            this.teleportToDimension(entity, pos, ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:the_celestial_dimension")));
         } else {
            entity.setPortalCooldown();
            this.teleportToDimension(entity, pos, Level.OVERWORLD);
         }
      }
   }

   private void teleportToDimension(Entity entity, BlockPos pos, ResourceKey<Level> destinationType) {
      entity.changeDimension(
         entity.getServer().getLevel(destinationType), new TheCelestialDimensionTeleporter(entity.getServer().getLevel(destinationType), pos)
      );
   }

   @OnlyIn(Dist.CLIENT)
   public static void registerRenderLayer() {
      ItemBlockRenderTypes.setRenderLayer((Block)TheStrongestModBlocks.THE_CELESTIAL_DIMENSION_PORTAL.get(), renderType -> renderType == RenderType.translucent());
   }
}
