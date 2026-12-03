package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.mcreator.overpoweredbossesmod.entity.FinalDragonEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.entity.TranscendentBowEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodStageTwoEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class AncientGuardianOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         TheStrongestModVariables.MapVariables.get(world).AncientguardianAttacks++;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         world.getLevelData().setRaining(true);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 7000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 255, false, false));
         }

         if (10.0 == TheStrongestModVariables.MapVariables.get(world).AncientguardianAttacks % 20.0) {
            Level projectileLevel = entity.level();
            if (!projectileLevel.isClientSide()) {
               Projectile _entityToSpawn = (new Object() {
                     public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) {
                        AbstractArrow entityToSpawn = new TranscendentBowEntity(
                           (EntityType<? extends TranscendentBowEntity>)TheStrongestModEntities.TRANSCENDENT_BOW.get(), level
                        );
                        entityToSpawn.setOwner(shooter);
                        entityToSpawn.setBaseDamage((double)damage);
                        entityToSpawn.setKnockback(knockback);
                        entityToSpawn.setSilent(true);
                        return entityToSpawn;
                     }
                  })
                  .getArrow(projectileLevel, entity, 5000.0F, 10);
               _entityToSpawn.setPos(entity.getX(), entity.getEyeY() - 0.1, entity.getZ());
               _entityToSpawn.shoot(entity.getLookAngle().x, entity.getLookAngle().y, entity.getLookAngle().z, 3.0F, 0.0F);
               projectileLevel.addFreshEntity(_entityToSpawn);
            }
         }

         if (world instanceof ServerLevel _level) {
            _level.setDayTime(1L);
         }

         if (0.0 == TheStrongestModVariables.MapVariables.get(world).AncientguardianAttacks % 20.0) {
            for (int index0 = 0; index0 < 10; index0++) {
               if (world instanceof ServerLevel _level) {
                  LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                  entityToSpawn.moveTo(
                     Vec3.atBottomCenterOf(
                        BlockPos.containing(
                           x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                           y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
                           z + (double)Mth.nextInt(RandomSource.create(), -100, 100)
                        )
                     )
                  );
                  entityToSpawn.setVisualOnly(false);
                  _level.addFreshEntity(entityToSpawn);
               }
            }
         }

         Vec3 _center = new Vec3(x, y, z);

         for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(500.0), e -> true)
            .stream()
            .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
            .collect(Collectors.toList())) {
            if (entity != entityiterator
               && !(entityiterator instanceof WitherGodEntity)
               && !(entityiterator instanceof WitherGodStageTwoEntity)
               && !(entityiterator instanceof OmniGodEntity)
               && !(entityiterator instanceof TheTranscendentGodEntity)
               && !(entityiterator instanceof TheTranscendentSoulEntity)
               && !(entityiterator instanceof Player)
               && !(entityiterator instanceof TheTranscendentSoulEntity)
               && !(entityiterator instanceof FinalDragonEntity)
               && !(entityiterator instanceof AncientGuardianEntity)) {
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               if (!entityiterator.level().isClientSide()) {
                  entityiterator.discard();
               }

               entityiterator.clearFire();
            }
         }

         if (world instanceof ServerLevel _level) {
            _level.getServer()
               .getCommands()
               .performPrefixedCommand(
                  new CommandSourceStack(
                        CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null
                     )
                     .withSuppressedOutput(),
                  "kill @e[type=item]"
               );
         }

         if (26000.0 == TheStrongestModVariables.MapVariables.get(world).AncientguardianAttacks) {
            DestroyDimensionAsAncientGuardianProcedure.execute(world, x, y, z, entity);
         }

         if (0.01 > TheStrongestModVariables.MapVariables.get(world).AncientGuardianHP) {
            entity.hurt(entity.damageSources().fellOutOfWorld(), 2.0E9F);
         }

         TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).WorldEnderHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).TerminusLives = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).TerminusAttacks = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesTerminusExist = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
      }
   }
}
