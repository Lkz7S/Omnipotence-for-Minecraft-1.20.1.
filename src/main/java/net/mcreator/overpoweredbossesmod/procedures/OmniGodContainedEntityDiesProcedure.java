package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.entity.OmniGodAwakenedEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class OmniGodContainedEntityDiesProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      if (!world.isClientSide()) {
         MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
         if (_mcserv != null) {
            _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<Omnipotent God> Well... Not bad."), false);
         }
      }

      (new Object() {
         private int ticks = 0;
         private float waitTicks;
         private LevelAccessor world;

         public void start(LevelAccessor world, int waitTicks) {
            this.waitTicks = (float)waitTicks;
            MinecraftForge.EVENT_BUS.register(this);
            this.world = world;
         }

         @SubscribeEvent
         public void tick(ServerTickEvent event) {
            if (event.phase == Phase.END) {
               this.ticks++;
               if ((float)this.ticks >= this.waitTicks) {
                  this.run();
               }
            }
         }

         private void run() {
            if (this.world instanceof ServerLevel _level) {
               Entity entityToSpawn = new OmniGodAwakenedEntity((EntityType<OmniGodAwakenedEntity>)TheStrongestModEntities.OMNI_GOD_AWAKENED.get(), _level);
               entityToSpawn.moveTo(x, y, z, this.world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               this.world.addFreshEntity(entityToSpawn);
            }

            MinecraftForge.EVENT_BUS.unregister(this);
         }
      }).start(world, 40);
   }
}
