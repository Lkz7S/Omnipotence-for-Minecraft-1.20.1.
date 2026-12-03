package net.mcreator.overpoweredbossesmod.procedures;

import javax.annotation.Nullable;
import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.mcreator.overpoweredbossesmod.entity.DenebEntity;
import net.mcreator.overpoweredbossesmod.entity.FinalDragonEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TheBoxEntity;
import net.mcreator.overpoweredbossesmod.entity.TheCreatorEntity;
import net.mcreator.overpoweredbossesmod.entity.TheDestroyerEntity;
import net.mcreator.overpoweredbossesmod.entity.TheParadoxEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.entity.TheWorldEnderEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodStageTwoEntity;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class EntityHurtProcedure {
   @SubscribeEvent
   public static void onEntityAttacked(LivingAttackEvent event) {
      if (event != null && event.getEntity() != null) {
         execute(event, event.getEntity().level(), event.getEntity(), event.getSource().getEntity());
      }
   }

   public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
      execute(null, world, entity, sourceentity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
      if (entity != null && sourceentity != null) {
         double hp_digits = 0.0;
         double hp_amount = 0.0;
         double dmg_level = 0.0;
         double dmg_digits = 0.0;
         double hp_level = 0.0;
         double dmg_amount = 0.0;
         if (entity.getPersistentData().getBoolean("nbt_hp_extension")) {
            hp_amount = entity.getPersistentData().getDouble("nbt_hp_amount");
            hp_digits = entity.getPersistentData().getDouble("nbt_hp_digits");
            hp_level = entity.getPersistentData().getDouble("nbt_hp_level");
            if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().getBoolean("nbt_dmg_extension")) {
               dmg_amount = (sourceentity instanceof LivingEntity _livEntx ? _livEntx.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("nbt_dmg_amount");
               dmg_digits = (sourceentity instanceof LivingEntity _livEntxx ? _livEntxx.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("nbt_dmg_digits");
               dmg_level = (sourceentity instanceof LivingEntity _livEntxxx ? _livEntxxx.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("nbt_dmg_level");
               if (hp_level < dmg_level) {
                  hp_amount = 0.0 - dmg_amount;
                  hp_digits = dmg_digits;
                  hp_level = dmg_level;
               } else if (hp_level == dmg_level) {
                  if (hp_digits == dmg_digits) {
                     hp_amount -= dmg_amount;
                  } else if (hp_digits > dmg_digits) {
                     hp_amount -= Math.pow(10.0, dmg_digits - hp_digits) * dmg_amount;
                  } else {
                     hp_amount = 0.0 - (dmg_amount - Math.pow(10.0, hp_digits - dmg_digits) * hp_amount);
                  }
               }

               if (hp_amount != 0.0) {
                  if (hp_amount >= 10.0) {
                     while (hp_amount >= 10.0) {
                        hp_amount = 0.1 * hp_amount;
                        hp_digits++;
                     }
                  } else {
                     while (hp_amount < 1.0) {
                        hp_amount = 10.0 * hp_amount;
                        hp_digits--;
                     }
                  }
               }
            }

            if (sourceentity.getPersistentData().getBoolean("nbt_dmg_extension")) {
               dmg_amount = sourceentity.getPersistentData().getDouble("nbt_dmg_amount");
               dmg_digits = sourceentity.getPersistentData().getDouble("nbt_dmg_digits");
               dmg_level = sourceentity.getPersistentData().getDouble("nbt_dmg_level");
               if (hp_level < dmg_level) {
                  hp_amount = 0.0 - dmg_amount;
                  hp_digits = dmg_digits;
                  hp_level = dmg_level;
               } else if (hp_level == dmg_level) {
                  if (hp_digits == dmg_digits) {
                     hp_amount -= dmg_amount;
                  } else if (hp_digits > dmg_digits) {
                     hp_amount -= Math.pow(10.0, dmg_digits - hp_digits) * dmg_amount;
                  } else {
                     hp_amount = 0.0 - (dmg_amount - Math.pow(10.0, hp_digits - dmg_digits) * hp_amount);
                  }
               }

               if (hp_amount != 0.0) {
                  if (hp_amount >= 10.0) {
                     while (hp_amount >= 10.0) {
                        hp_amount = 0.1 * hp_amount;
                        hp_digits++;
                     }
                  } else {
                     while (hp_amount < 1.0) {
                        hp_amount = 10.0 * hp_amount;
                        hp_digits--;
                     }
                  }
               }
            }

            entity.getPersistentData().putDouble("nbt_hp_amount", hp_amount);
            entity.getPersistentData().putDouble("nbt_hp_digits", hp_digits);
            entity.getPersistentData().putDouble("nbt_hp_level", hp_level);
            if (hp_digits >= Math.pow(10.0, 307.0)) {
               entity.getPersistentData().putDouble("nbt_hp_amount", 1.0);
               entity.getPersistentData().putDouble("nbt_hp_digits", 0.0);
               entity.getPersistentData().putDouble("nbt_hp_level", hp_level + 1.0);
            }

            if (entity.getPersistentData().getBoolean("nbt_hp_extension") && entity.getPersistentData().getDouble("nbt_hp_amount") <= 0.01) {
               if (entity instanceof OmniGodEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesExistOmniGod = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).OmniGodHP = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof TheTranscendentSoulEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesExistTranscendentSoul = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).TranscendentSoulHPLeft = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof AncientGuardianEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesExistAncientGuardian = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).AncientGuardianHP = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof WitherGodStageTwoEntity || entity instanceof WitherGodEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesExistWitherGod = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).WitherGodHP = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof TheWorldEnderEntity) {
                  TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).WorldEnderHP = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof FinalDragonEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesExistFinalDragon = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).FinalDragonHPLeft = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof TheParadoxEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesTheParadoxExist = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).ParadoxHP = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof TheCreatorEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesCreatorExist = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).CreatorHP = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof TheDestroyerEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesDestroyerExist = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).DestroyerHP = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof TheBoxEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesBoxExist = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.MapVariables.get(world).BoxHP = 0.0;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
               }

               if (entity instanceof DenebEntity) {
                  TheStrongestModVariables.MapVariables.get(world).DoesExistDeneb = false;
                  TheStrongestModVariables.MapVariables.get(world).syncData(world);
                  TheStrongestModVariables.WorldVariables.get(world).DenebHP = 0.0;
                  TheStrongestModVariables.WorldVariables.get(world).syncData(world);
               }
            }
         }
      }
   }
}
