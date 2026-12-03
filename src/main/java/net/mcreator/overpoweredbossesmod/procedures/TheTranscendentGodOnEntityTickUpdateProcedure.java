package net.mcreator.overpoweredbossesmod.procedures;

import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class TheTranscendentGodOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         TotalAnnihilationProcedure.execute(world, x, y, z);
         StormCreeperOnEntityTickUpdateProcedure.execute(world, x, y, z, entity);
         TranscendentSoulOnEntityTickUpdateProcedure.execute(world, x, y, z, entity);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, Integer.MAX_VALUE, false, false));
         }

         Vec3 _center = new Vec3(x, y, z);

         for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(5000.0), e -> true)
            .stream()
            .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
            .collect(Collectors.toList())) {
            if (entity != entityiterator) {
               entityiterator.clearFire();
               entityiterator.hurt(entityiterator.damageSources().generic(), 2.1474836E9F);
               entityiterator.hurt(entityiterator.damageSources().lightningBolt(), 2.1474836E9F);
               if (entityiterator instanceof Player) {
                  Player _playerHasItem = (Player)entityiterator;
                  if (_playerHasItem.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.BEYOND_INFINITY_BLADE.get()))
                     && entityiterator instanceof Player) {
                     Player _playerHasItemx = (Player)entityiterator;
                     if (_playerHasItemx.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.PARADEISOS.get()))
                        && entityiterator instanceof Player) {
                        Player _playerHasItemxx = (Player)entityiterator;
                        if (_playerHasItemxx.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.KOLASI.get()))
                           && entityiterator instanceof Player) {
                           Player _playerHasItemxxx = (Player)entityiterator;
                           if (_playerHasItemxxx.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.GIANT_SWORD.get()))
                              && entityiterator instanceof Player) {
                              Player _playerHasItemxxxx = (Player)entityiterator;
                              if (_playerHasItemxxxx.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.BEYOND_INFINITY_BLADE.get()))
                                 && entityiterator instanceof Player) {
                                 Player _playerHasItemxxxxx = (Player)entityiterator;
                                 if (_playerHasItemxxxxx.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.PARADEISOS.get()))
                                    && entityiterator instanceof Player) {
                                    Player _playerHasItemxxxxxx = (Player)entityiterator;
                                    if (_playerHasItemxxxxxx.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.OMNIVERSAL_BLADE.get()))
                                       && entityiterator instanceof Player) {
                                       Player _playerHasItemxxxxxxx = (Player)entityiterator;
                                       if (_playerHasItemxxxxxxx.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.MILLIA_SWORD.get()))) {
                                          continue;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.1474836E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.1474836E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.1474836E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.1474836E9F);
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.1474836E9F);
               entityiterator.setSecondsOnFire(50);
            }
         }

         TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart = 0.0;
         TheStrongestModVariables.WorldVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).OmniGodHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).AncientGuardianHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).WitherGodHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).FinalDragonHPLeft = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).WorldEnderHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesExistOmniGod = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesExistAncientGuardian = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesExistWitherGod = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesExistFinalDragon = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
      }
   }
}
