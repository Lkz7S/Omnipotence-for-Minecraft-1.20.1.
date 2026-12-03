package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class OmnipotentHeartOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, final Entity entity) {
      if (entity != null) {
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
               Entity _ent = entity;
               _ent.teleportTo(0.0, 100.0, 0.0);
               if (_ent instanceof ServerPlayer _serverPlayer) {
                  _serverPlayer.connection.teleport(0.0, 100.0, 0.0, _ent.getYRot(), _ent.getXRot());
               }

               if (TheStrongestModVariables.WorldVariables.get(this.world).OmnipotentHeart < 0.01) {
                  TheStrongestModVariables.WorldVariables.get(this.world).OmnipotentHeart = 0.0;
                  TheStrongestModVariables.WorldVariables.get(this.world).syncData(this.world);
                  entity.clearFire();
                  if (!entity.level().isClientSide()) {
                     entity.discard();
                  }
               } else {
                  if (entity instanceof LivingEntity _entity) {
                     _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 255, false, false));
                  }

                  if (entity instanceof LivingEntity _entity) {
                     _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60, 255, false, false));
                  }
               }

               MinecraftForge.EVENT_BUS.unregister(this);
            }
         }).start(world, 1);
      }
   }
}
