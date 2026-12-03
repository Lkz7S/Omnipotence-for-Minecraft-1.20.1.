package net.mcreator.theomnipotentmod.procedures;

import net.mcreator.theomnipotentmod.entity.TheOmnipotentKingEntity;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;

public class TheOmnipotentKingEntityDiesProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (world instanceof ServerLevel _level) {
            TheOmnipotentKingEntity entityToSpawn = new TheOmnipotentKingEntity((EntityType<TheOmnipotentKingEntity>)((EntityType)TheOmnipotentModModEntities.THE_OMNIPOTENT_GOD.get()), (Level)_level);
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0f, 0.0f);
            {
                Mob _mobToSpawn = entityToSpawn;
                _mobToSpawn.finalizeSpawn((ServerLevelAccessor)_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }
            world.addFreshEntity((Entity)entityToSpawn);
        }
    }
}

