package net.mcreator.theomnipotentmod.procedures;

import net.mcreator.theomnipotentmod.entity.GodOfStoryEntity;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModEntities;
import net.minecraft.Util;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraftforge.server.ServerLifecycleHooks;

public class GodOfStoryEntityDiesProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        MinecraftServer _mcserv;
        if (world instanceof ServerLevel _level) {
            GodOfStoryEntity entityToSpawn = new GodOfStoryEntity((EntityType<GodOfStoryEntity>)((EntityType)TheOmnipotentModModEntities.GOD_OF_STORY.get()), (Level)_level);
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0f, 0.0f);
            {
                Mob _mobToSpawn = entityToSpawn;
                _mobToSpawn.finalizeSpawn((ServerLevelAccessor)_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }
            world.addFreshEntity((Entity)entityToSpawn);
        }
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("I am the God of Story. Nothing in this universe can destroy me."), false);
        }
    }
}

