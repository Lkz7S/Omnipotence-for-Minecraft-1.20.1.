package net.mcreator.theomnipotentmod.procedures;

import net.mcreator.theomnipotentmod.entity.StairwayToHeavenFinalFormEntity;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;

public class StairwayToHeavenEntityDiesProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (world instanceof ServerLevel _level) {
            StairwayToHeavenFinalFormEntity entityToSpawn = new StairwayToHeavenFinalFormEntity((EntityType<StairwayToHeavenFinalFormEntity>)((EntityType)TheOmnipotentModModEntities.STAIRWAY_TO_HEAVEN_FINAL_FORM.get()), (Level)_level);
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0f, 0.0f);
            {
                Mob _mobToSpawn = entityToSpawn;
                _mobToSpawn.finalizeSpawn((ServerLevelAccessor)_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }
            world.addFreshEntity((Entity)entityToSpawn);
        }
    }
}

