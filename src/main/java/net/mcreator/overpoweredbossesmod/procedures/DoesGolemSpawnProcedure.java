package net.mcreator.overpoweredbossesmod.procedures;

import javax.annotation.Nullable;
import net.mcreator.overpoweredbossesmod.entity.DiamondGolemEntity;
import net.mcreator.overpoweredbossesmod.entity.EnderGolemEntity;
import net.mcreator.overpoweredbossesmod.entity.GlowGolemEntity;
import net.mcreator.overpoweredbossesmod.entity.NetherGolemEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.level.BlockEvent.EntityPlaceEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class DoesGolemSpawnProcedure {
   @SubscribeEvent
   public static void onBlockPlace(EntityPlaceEvent event) {
      execute(event, event.getLevel(), (double)event.getPos().getX(), (double)event.getPos().getY(), (double)event.getPos().getZ());
   }

   public static void execute(LevelAccessor world, double x, double y, double z) {
      execute(null, world, x, y, z);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
      if (Blocks.JACK_O_LANTERN == world.getBlockState(BlockPos.containing(x, y, z)).getBlock()) {
         if (Blocks.OBSIDIAN == world.getBlockState(BlockPos.containing(x, y - 1.0, z)).getBlock()) {
            if (Blocks.CRYING_OBSIDIAN == world.getBlockState(BlockPos.containing(x, y - 2.0, z)).getBlock()) {
               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new EnderGolemEntity((EntityType<EnderGolemEntity>)TheStrongestModEntities.ENDER_GOLEM.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }

               world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
               world.setBlock(BlockPos.containing(x, y - 1.0, z), Blocks.AIR.defaultBlockState(), 3);
               world.setBlock(BlockPos.containing(x, y - 2.0, z), Blocks.AIR.defaultBlockState(), 3);
               if (world instanceof Level _level && !_level.isClientSide()) {
                  _level.addFreshEntity(new ExperienceOrb(_level, x, y, z, 1000));
               }
            }
         } else if (Blocks.NETHERRACK == world.getBlockState(BlockPos.containing(x, y - 1.0, z)).getBlock()) {
            if (Blocks.SOUL_SAND == world.getBlockState(BlockPos.containing(x, y - 2.0, z)).getBlock()) {
               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new NetherGolemEntity((EntityType<NetherGolemEntity>)TheStrongestModEntities.NETHER_GOLEM.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }

               world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
               world.setBlock(BlockPos.containing(x, y - 1.0, z), Blocks.AIR.defaultBlockState(), 3);
               world.setBlock(BlockPos.containing(x, y - 2.0, z), Blocks.AIR.defaultBlockState(), 3);
               if (world instanceof Level _level && !_level.isClientSide()) {
                  _level.addFreshEntity(new ExperienceOrb(_level, x, y, z, 800));
               }
            }
         } else if (Blocks.DIAMOND_BLOCK == world.getBlockState(BlockPos.containing(x, y - 1.0, z)).getBlock()) {
            if (Blocks.DIAMOND_BLOCK == world.getBlockState(BlockPos.containing(x, y - 2.0, z)).getBlock()) {
               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new DiamondGolemEntity((EntityType<DiamondGolemEntity>)TheStrongestModEntities.DIAMOND_GOLEM.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }

               world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
               world.setBlock(BlockPos.containing(x, y - 1.0, z), Blocks.AIR.defaultBlockState(), 3);
               world.setBlock(BlockPos.containing(x, y - 2.0, z), Blocks.AIR.defaultBlockState(), 3);
               if (world instanceof Level _level && !_level.isClientSide()) {
                  _level.addFreshEntity(new ExperienceOrb(_level, x, y, z, 600));
               }
            }
         } else if (Blocks.GLOWSTONE == world.getBlockState(BlockPos.containing(x, y - 1.0, z)).getBlock()
            && Blocks.GLOWSTONE == world.getBlockState(BlockPos.containing(x, y - 2.0, z)).getBlock()) {
            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new GlowGolemEntity((EntityType<GlowGolemEntity>)TheStrongestModEntities.GLOW_GOLEM.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
            world.setBlock(BlockPos.containing(x, y - 1.0, z), Blocks.AIR.defaultBlockState(), 3);
            world.setBlock(BlockPos.containing(x, y - 2.0, z), Blocks.AIR.defaultBlockState(), 3);
            if (world instanceof Level _level && !_level.isClientSide()) {
               _level.addFreshEntity(new ExperienceOrb(_level, x, y, z, 600));
            }
         }
      }
   }
}
