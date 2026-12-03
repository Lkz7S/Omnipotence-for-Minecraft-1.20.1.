package net.mcreator.theomnipotentmod.procedures;

import net.mcreator.theomnipotentmod.entity.IAmThatIAmEntity;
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
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class IAmThatIAmEntityDiesProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, final Entity entity) {
        MinecraftServer _mcserv;
        if (entity == null) {
            return;
        }
        if (world instanceof ServerLevel _level) {
            IAmThatIAmEntity entityToSpawn = new IAmThatIAmEntity((EntityType<IAmThatIAmEntity>)((EntityType)TheOmnipotentModModEntities.I_AM_THAT_I_AM.get()), (Level)_level);
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0f, 0.0f);
            {
                Mob _mobToSpawn = entityToSpawn;
                _mobToSpawn.finalizeSpawn((ServerLevelAccessor)_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }
            world.addFreshEntity((Entity)entityToSpawn);
        }
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("\u00a7e\u00a7l[Debug] \u00a7f\u00a7lServer will shutdown in 10 second"), false);
        }
        new Object(){
            private int ticks = 0;
            private float waitTicks;
            private LevelAccessor world;

            public void start(LevelAccessor world, int waitTicks) {
                this.waitTicks = waitTicks;
                MinecraftForge.EVENT_BUS.register((Object)this);
                this.world = world;
            }

            @SubscribeEvent
            public void tick(TickEvent.ServerTickEvent event) {
                if (event.phase == TickEvent.Phase.END) {
                    ++this.ticks;
                    if ((float)this.ticks >= this.waitTicks) {
                        this.run();
                    }
                }
            }

            private void run() {
                Entity _ent = entity;
                if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                    _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kick @a");
                }
                MinecraftForge.EVENT_BUS.unregister((Object)this);
            }
        }.start(world, 200);
    }
}

