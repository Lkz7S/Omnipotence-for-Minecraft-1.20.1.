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
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodStageTwoEntity;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class TheWorldEnderOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 6000, false, false));
         }

         TheStrongestModVariables.MapVariables.get(world).WorldenderAttacks++;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         if (world instanceof Level _level && !_level.isClientSide()) {
            _level.explode(
               null,
               x + (double)Mth.nextInt(RandomSource.create(), -500, 500),
               y + (double)Mth.nextInt(RandomSource.create(), -500, 500),
               z + (double)Mth.nextInt(RandomSource.create(), -500, 500),
               10.0F,
               Level.ExplosionInteraction.TNT
            );
         }

         if (world instanceof ServerLevel _level) {
            _level.getServer()
               .getCommands()
               .performPrefixedCommand(
                  new CommandSourceStack(
                        CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null
                     )
                     .withSuppressedOutput(),
                  "kill @e[type=item\\"
               );
         }

         world.getLevelData().setRaining(false);
         Vec3 _center = new Vec3(x, y, z);

         for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(250.0), e -> true)
            .stream()
            .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
            .collect(Collectors.toList())) {
            if (entity != entityiterator
               && !(entityiterator instanceof Player)
               && entity != entityiterator
               && !(entityiterator instanceof AncientGuardianEntity)
               && !(entityiterator instanceof WitherGodEntity)
               && !(entityiterator instanceof WitherGodStageTwoEntity)
               && !(entityiterator instanceof OmniGodEntity)
               && !(entityiterator instanceof TheTranscendentGodEntity)
               && !(entityiterator instanceof TheTranscendentSoulEntity)
               && !(entityiterator instanceof FinalDragonEntity)) {
               if (entityiterator instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 60, 20, false, false));
               }

               entityiterator.setSecondsOnFire(60);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
               if (!entityiterator.level().isClientSide()) {
                  entityiterator.discard();
               }

               entityiterator.clearFire();
            }
         }

         if (66666.0 == TheStrongestModVariables.MapVariables.get(world).WorldenderAttacks) {
            DestroyDimensionAsWorldEnderProcedure.execute(world, x, y, z, entity);
            TheStrongestModVariables.MapVariables.get(world).WorldenderAttacks = 0.0;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         }

         if (0.01 > TheStrongestModVariables.MapVariables.get(world).WorldEnderHP) {
            for (int index0 = 0; index0 < 10; index0++) {
               entity.hurt(entity.damageSources().generic(), 1.0E9F);
               entity.hurt(entity.damageSources().fellOutOfWorld(), 1.0E9F);
               entity.hurt(entity.damageSources().fellOutOfWorld(), 1.0E9F);
               entity.hurt(entity.damageSources().fellOutOfWorld(), 1.0E9F);
            }
         }
      }
   }
}
