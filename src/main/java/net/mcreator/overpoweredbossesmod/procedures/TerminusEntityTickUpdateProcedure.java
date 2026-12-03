package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.mcreator.overpoweredbossesmod.entity.FinalDragonEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.mcreator.overpoweredbossesmod.entity.RedBeastEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodStageTwoEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.server.ServerLifecycleHooks;

public class TerminusEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         TheStrongestModVariables.MapVariables.get(world).TerminusAttacks++;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         world.getLevelData().setRaining(true);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 7000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 250, false, false));
         }

         if (world instanceof ServerLevel _level) {
            _level.setDayTime(1L);
         }

         ExplosionsEverywhereProcedure.execute(world, x, y, z);
         if (0.0 == TheStrongestModVariables.MapVariables.get(world).TerminusAttacks % 20.0) {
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
               && !(entityiterator instanceof AncientGuardianEntity)
               && !(entityiterator instanceof RedBeastEntity)) {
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

         if (0.01 > TheStrongestModVariables.MapVariables.get(world).TermisHP) {
            entity.hurt(entity.damageSources().fellOutOfWorld(), 2.0E9F);
         }

         TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).WorldEnderHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         if (799.0 == TheStrongestModVariables.MapVariables.get(world).TerminusAttacks % 800.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS> Not bad, player."), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal(" /kill @e"), false);
               }
            }

            Vec3 _center2 = new Vec3(x, y, z);

            for (Entity entityiteratorx : world.getEntitiesOfClass(Entity.class, new AABB(_center2, _center2).inflate(50000.0), e -> true)
               .stream()
               .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center2)))
               .collect(Collectors.toList())) {
               if (entity != entityiteratorx
                  && !(entityiteratorx instanceof WitherGodEntity)
                  && !(entityiteratorx instanceof WitherGodStageTwoEntity)
                  && !(entityiteratorx instanceof OmniGodEntity)
                  && !(entityiteratorx instanceof TheTranscendentGodEntity)
                  && !(entityiteratorx instanceof TheTranscendentSoulEntity)
                  && !(entityiteratorx instanceof Player)
                  && !(entityiteratorx instanceof TheTranscendentSoulEntity)
                  && !(entityiteratorx instanceof FinalDragonEntity)
                  && !(entityiteratorx instanceof AncientGuardianEntity)) {
                  entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                  entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                  entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                  if (!entityiteratorx.level().isClientSide()) {
                     entityiteratorx.discard();
                  }

                  entityiteratorx.clearFire();
               }

               if (entityiteratorx instanceof Player) {
                  if (!(entityiteratorx instanceof Player _playerHasItem1)
                     || !_playerHasItem1.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.OMNIPOTENT_ARMOR_BOOTS.get()))) {
                     entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                     entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                     entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                     if (!entityiteratorx.level().isClientSide()) {
                        entityiteratorx.discard();
                     }

                     entityiteratorx.clearFire();
                     continue;
                  }

                  if (!(entityiteratorx instanceof Player _playerHasItem2)
                     || !_playerHasItem2.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.OMNIPOTENT_ARMOR_LEGGINGS.get()))) {
                     entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                     entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                     entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                     if (!entityiteratorx.level().isClientSide()) {
                        entityiteratorx.discard();
                     }

                     entityiteratorx.clearFire();
                     continue;
                  }

                  if (!(entityiteratorx instanceof Player _playerHasItem3)
                     || !_playerHasItem3.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.OMNIPOTENT_ARMOR_CHESTPLATE.get()))) {
                     entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                     entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                     entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                     if (!entityiteratorx.level().isClientSide()) {
                        entityiteratorx.discard();
                     }

                     entityiteratorx.clearFire();
                     continue;
                  }

                  if (entityiteratorx instanceof Player _playerHasItem4
                     && _playerHasItem4.getInventory().contains(new ItemStack((ItemLike)TheStrongestModItems.OMNIPOTENT_ARMOR_HELMET.get()))) {
                     entityiteratorx.hurt(entityiteratorx.damageSources().generic(), 2.0E9F);
                     continue;
                  }

                  entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                  entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                  entityiteratorx.hurt(entityiteratorx.damageSources().fellOutOfWorld(), 2.0E9F);
                  if (!entityiteratorx.level().isClientSide()) {
                     entityiteratorx.discard();
                  }

                  entityiteratorx.clearFire();
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("Killed 4 entities"), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS>... Four? Huh, looks like most have already died."), false);
               }
            }
         }

         if (323.0 == TheStrongestModVariables.MapVariables.get(world).TerminusAttacks % 800.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS> How about... This?"), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal(" /fill ~-3 ~-3 ~-3 ~3 ~3 ~3 lava"), false);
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
                     "fill ~-3 ~-3 ~-3 ~3 ~3 ~3 lava"
                  );
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("343 blocks filled"), false);
               }
            }
         }

         if (7698.0 == TheStrongestModVariables.MapVariables.get(world).TerminusAttacks % 8000.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS> You cannot escape me."), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(Component.literal(" /execute at @a run fill ~-3 ~-3 ~-3 ~3 ~3 ~3 barrier hollow"), false);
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
                     "execute at @a run fill ~-3 ~-3 ~-3 ~3 ~3 ~3 barrier hollow"
                  );
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("218 blocks filled"), false);
               }
            }
         }

         if (8000.0 == TheStrongestModVariables.MapVariables.get(world).TerminusAttacks % 8000.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS> Time for your doom. HAHAHAHA!!!"), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal(" /execute at @a run fill ~-15 ~-15 ~-15 ~15 ~15 ~15 barrier"), false);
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
                     "/execute at @a run fill ~-15 ~-15 ~-15 ~15 ~15 ~15 barrier"
                  );
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("29791 blocks filled"), false);
               }
            }
         }

         if (8400.0 == TheStrongestModVariables.MapVariables.get(world).TerminusAttacks % 9000.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<TERMINUS> Heh, it isn't really fun keeping you trapped inside an invisible box. Here."), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal(" /tp @a @s"), false);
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
                     "tp @a ~ ~ ~"
                  );
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("Teleporte- <TERMINUS> System, I don't need the results. I can clearly see they've teleported to me."), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("OK"), false);
               }
            }
         }

         if (8800.0 == TheStrongestModVariables.MapVariables.get(world).TerminusAttacks % 9000.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS> You know what DOES hurt creative mode players?"), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal(" /tp @a ~ -70 ~"), false);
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
                     "tp @a ~ -70 ~"
                  );
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS> It's the VOID."), false);
               }
            }

            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS> Now, time to die."), false);
               }
            }
         }

         if (400.0 == TheStrongestModVariables.MapVariables.get(world).TerminusAttacks % 401.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<TERMINUS> MINIONS... RISE."), false);
               }
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new RedBeastEntity((EntityType<RedBeastEntity>)TheStrongestModEntities.RED_BEAST.get(), _level);
               entityToSpawn.moveTo(x, y, z, 0.0F, 0.0F);
               entityToSpawn.setYBodyRot(0.0F);
               entityToSpawn.setYHeadRot(0.0F);
               entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new RedBeastEntity((EntityType<RedBeastEntity>)TheStrongestModEntities.RED_BEAST.get(), _level);
               entityToSpawn.moveTo(x, y, z, 0.0F, 0.0F);
               entityToSpawn.setYBodyRot(0.0F);
               entityToSpawn.setYHeadRot(0.0F);
               entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new RedBeastEntity((EntityType<RedBeastEntity>)TheStrongestModEntities.RED_BEAST.get(), _level);
               entityToSpawn.moveTo(x, y, z, 0.0F, 0.0F);
               entityToSpawn.setYBodyRot(0.0F);
               entityToSpawn.setYHeadRot(0.0F);
               entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }
      }
   }
}
