package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.entity.GiantDragonFireballEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentOrbEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentGodEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodStageTwoEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class FinalDragonOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, final Entity entity) {
      if (entity != null) {
         world.getLevelData().setRaining(true);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 7000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 254, false, false));
         }

         TheStrongestModVariables.WorldVariables.get(world).FinalDragonAttacks++;
         TheStrongestModVariables.WorldVariables.get(world).syncData(world);
         if (10.0 == TheStrongestModVariables.WorldVariables.get(world).FinalDragonAttacks % 20.0) {
            Level projectileLevel = entity.level();
            if (!projectileLevel.isClientSide()) {
               Projectile _entityToSpawn = (new Object() {
                     public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) {
                        AbstractArrow entityToSpawn = new GiantDragonFireballEntity(
                           (EntityType<? extends GiantDragonFireballEntity>)TheStrongestModEntities.GIANT_DRAGON_FIREBALL.get(), level
                        );
                        entityToSpawn.setOwner(shooter);
                        entityToSpawn.setBaseDamage((double)damage);
                        entityToSpawn.setKnockback(knockback);
                        entityToSpawn.setSilent(true);
                        return entityToSpawn;
                     }
                  })
                  .getArrow(projectileLevel, entity, 5000000.0F, 10);
               _entityToSpawn.setPos(entity.getX(), entity.getEyeY() - 0.1, entity.getZ());
               _entityToSpawn.shoot(entity.getLookAngle().x, entity.getLookAngle().y, entity.getLookAngle().z, 3.0F, 0.0F);
               projectileLevel.addFreshEntity(_entityToSpawn);
            }
         }

         if (25.0 == TheStrongestModVariables.WorldVariables.get(world).FinalDragonAttacks % 40.0) {
            Level projectileLevel = entity.level();
            if (!projectileLevel.isClientSide()) {
               Projectile _entityToSpawn = (new Object() {
                     public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) {
                        AbstractArrow entityToSpawn = new OmnipotentOrbEntity(
                           (EntityType<? extends OmnipotentOrbEntity>)TheStrongestModEntities.OMNIPOTENT_ORB.get(), level
                        );
                        entityToSpawn.setOwner(shooter);
                        entityToSpawn.setBaseDamage((double)damage);
                        entityToSpawn.setKnockback(knockback);
                        entityToSpawn.setSilent(true);
                        return entityToSpawn;
                     }
                  })
                  .getArrow(projectileLevel, entity, 5000000.0F, 10);
               _entityToSpawn.setPos(entity.getX(), entity.getEyeY() - 0.1, entity.getZ());
               _entityToSpawn.shoot(entity.getLookAngle().x, entity.getLookAngle().y, entity.getLookAngle().z, 3.0F, 0.0F);
               projectileLevel.addFreshEntity(_entityToSpawn);
            }
         }

         if (world instanceof ServerLevel _level) {
            _level.setDayTime(1L);
         }

         if (0.0 == TheStrongestModVariables.WorldVariables.get(world).FinalDragonAttacks % 20.0) {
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
            if (entityiterator != entity
               && !(entityiterator instanceof WitherGodEntity)
               && !(entityiterator instanceof WitherGodStageTwoEntity)
               && !(entityiterator instanceof OmniGodEntity)
               && !(entityiterator instanceof TheTranscendentGodEntity)
               && !(entityiterator instanceof TheTranscendentSoulEntity)
               && !(entityiterator instanceof Player)) {
               entityiterator.hurt(entityiterator.damageSources().fellOutOfWorld(), 2.0E9F);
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

         if (TheStrongestModVariables.WorldVariables.get(world).FinalDragonAttacks == 50000.0) {
            DestroyDimensionAsTheFinalDragonProcedure.execute(world, x, y, z, entity);
            TheStrongestModVariables.WorldVariables.get(world).FinalDragonAttacks = 0.0;
            TheStrongestModVariables.WorldVariables.get(world).syncData(world);
         }

         TotalAnnihilationProcedure.execute(world, x, y, z);
         if (TheStrongestModVariables.MapVariables.get(world).FinalDragonHPLeft < 0.01) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<The Final Dragon> Heheh... You're definetely the strongest I've fough...t...."), false);
               }
            }

            TheStrongestModVariables.MapVariables.get(world).DoesExistFinalDragon = false;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
            if (!entity.level().isClientSide()) {
               entity.discard();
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
                  if (entity instanceof LivingEntity _entity) {
                     _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 999999, 1, false, false));
                  }

                  MinecraftForge.EVENT_BUS.unregister(this);
               }
            }).start(world, 20);
         }

         TheStrongestModVariables.MapVariables.get(world).DoesExistAncientGuardian = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).DoesTerminusExist = false;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).AncientGuardianHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).WorldEnderHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).TerminusLives = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.MapVariables.get(world).TermisHP = 0.0;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
      }
   }
}
