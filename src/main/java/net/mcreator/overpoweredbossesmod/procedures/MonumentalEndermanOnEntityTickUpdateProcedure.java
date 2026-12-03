package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class MonumentalEndermanOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 3, false, false));
         }

         if (!world.getEntitiesOfClass(EndCrystal.class, AABB.ofSize(new Vec3(x, y, z), 200.0, 200.0, 200.0), e -> true).isEmpty()) {
            if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 5000, false, false));
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.HEAL, 60, 5000, false, false));
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 10, 5, false, false));
            }
         }

         if (Math.random() < 0.01) {
            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new EnderDragon(EntityType.ENDER_DRAGON, _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new EnderDragon(EntityType.ENDER_DRAGON, _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new EnderDragon(EntityType.ENDER_DRAGON, _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new EnderDragon(EntityType.ENDER_DRAGON, _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new EnderDragon(EntityType.ENDER_DRAGON, _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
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
                  for (int index0 = 0; index0 < 20; index0++) {
                     LevelAccessor entityToSpawn = this.world;
                     if (entityToSpawn instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)entityToSpawn;
                        Entity entityToSpawnx = new EnderMan(EntityType.ENDERMAN, _level);
                        entityToSpawnx.moveTo(x, y, z, this.world.getRandom().nextFloat() * 360.0F, 0.0F);
                        if (entityToSpawnx instanceof Mob _mobToSpawn) {
                           _mobToSpawn.finalizeSpawn(_level, this.world.getCurrentDifficultyAt(entityToSpawnx.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                        }

                        this.world.addFreshEntity(entityToSpawnx);
                     }
                  }

                  for (int index1 = 0; index1 < 30; index1++) {
                     LevelAccessor var8 = this.world;
                     if (var8 instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)var8;
                        Entity entityToSpawn = new Endermite(EntityType.ENDERMITE, _level);
                        entityToSpawn.moveTo(x, y, z, this.world.getRandom().nextFloat() * 360.0F, 0.0F);
                        if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                           _mobToSpawn.finalizeSpawn(_level, this.world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                        }

                        this.world.addFreshEntity(entityToSpawn);
                     }
                  }

                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            }).start(world, 20);
         }

         BiomeDestructionProcedure.execute(world, x, y, z);
      }
   }
}
