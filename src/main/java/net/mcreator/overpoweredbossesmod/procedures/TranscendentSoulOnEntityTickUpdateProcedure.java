package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentHeartEntity;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class TranscendentSoulOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         double xdifference = 0.0;
         double zdifference = 0.0;
         ExplosionsEverywhereProcedure.execute(world, x, y, z);
         world.getLevelData().setRaining(true);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 10000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.HEAL, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 60, Integer.MAX_VALUE, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 5000, false, false));
         }

         TotalAnnihilationProcedure.execute(world, x, y, z);
         Vec3 _center = new Vec3(x, y, z);

         for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(500.0), e -> true)
            .stream()
            .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
            .collect(Collectors.toList())) {
            if (entity != entityiterator
               && !entityiterator.getType().is(TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("the_strongest:giant_asteroid")))
               && !entityiterator.getType().is(TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("the_strongest:supergiant_asteroid")))
               && !(entityiterator instanceof OmnipotentHeartEntity)
               && !(entityiterator instanceof Player)) {
               if (entityiterator instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 10000, false, false));
               }

               if (entityiterator instanceof LivingEntity _entity) {
                  _entity.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 10000, false, false));
               }

               entityiterator.hurt(entityiterator.damageSources().generic(), 1.0E9F);
               entityiterator.hurt(entityiterator.damageSources().inFire(), 1.0E9F);
               entityiterator.hurt(entityiterator.damageSources().lightningBolt(), 1.0E9F);
               entityiterator.hurt(entityiterator.damageSources().onFire(), 1.0E9F);
               entityiterator.hurt(entityiterator.damageSources().lava(), 1.0E9F);
               entityiterator.hurt(entityiterator.damageSources().hotFloor(), 1.0E9F);
               entityiterator.hurt(entityiterator.damageSources().inWall(), 1.0E9F);
               entityiterator.hurt(entityiterator.damageSources().cramming(), 1.0E9F);
               entityiterator.hurt(entityiterator.damageSources().drown(), 1.0E9F);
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

         TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart = 0.0;
         TheStrongestModVariables.WorldVariables.get(world).syncData(world);
      }
   }
}
