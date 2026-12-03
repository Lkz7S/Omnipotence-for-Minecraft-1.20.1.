package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.entity.DyingOmnipotentGodEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class OmniGodEntityDiesProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      if (TheStrongestModVariables.MapVariables.get(world).DoesExistOmniGod) {
         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal("<Omnipotent God> Useless. All those attacks, are useless. Why? Because I... am omnipotent."), false);
            }
         }

         if (world instanceof ServerLevel _level) {
            Entity entityToSpawn = new OmniGodEntity((EntityType<OmniGodEntity>)TheStrongestModEntities.OMNI_GOD.get(), _level);
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
            if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
               _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }

            world.addFreshEntity(entityToSpawn);
         }
      } else {
         if (world instanceof ServerLevel _level) {
            Entity entityToSpawn = new DyingOmnipotentGodEntity(
               (EntityType<DyingOmnipotentGodEntity>)TheStrongestModEntities.DYING_OMNIPOTENT_GOD.get(), _level
            );
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
            if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
               _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }

            world.addFreshEntity(entityToSpawn);
         }

         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("THE OMNIPOTENT GOD HAS BEEN DEFEATED!!!"), false);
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
               if (this.world instanceof Level _level && !_level.isClientSide()) {
                  _level.addFreshEntity(new ExperienceOrb(_level, x, y, z, 2147483000));
               }

               for (int index0 = 0; index0 < (int)Math.round(Math.random()); index0++) {
                  LevelAccessor entityToSpawn = this.world;
                  if (entityToSpawn instanceof Level) {
                     Level _level = (Level)entityToSpawn;
                     if (!_level.isClientSide()) {
                        ItemEntity entityToSpawnx = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.MILLIA_STICK.get()));
                        entityToSpawnx.setPickUpDelay(10);
                        _level.addFreshEntity(entityToSpawnx);
                     }
                  }
               }

               for (int index1 = 0; index1 < (int)Math.round(Math.random()); index1++) {
                  LevelAccessor var23 = this.world;
                  if (var23 instanceof Level) {
                     Level _level = (Level)var23;
                     if (!_level.isClientSide()) {
                        ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.MILLIA_METAL.get()));
                        entityToSpawn.setPickUpDelay(10);
                        _level.addFreshEntity(entityToSpawn);
                     }
                  }
               }

               for (int index2 = 0; index2 < Mth.nextInt(RandomSource.create(), 20, 100); index2++) {
                  LevelAccessor var25 = this.world;
                  if (var25 instanceof Level) {
                     Level _level = (Level)var25;
                     if (!_level.isClientSide()) {
                        ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.TRANSCENDENT_SHARD.get()));
                        entityToSpawn.setPickUpDelay(10);
                        _level.addFreshEntity(entityToSpawn);
                     }
                  }
               }

               for (int index3 = 0; index3 < Mth.nextInt(RandomSource.create(), 10, 100); index3++) {
                  LevelAccessor var27 = this.world;
                  if (var27 instanceof Level) {
                     Level _level = (Level)var27;
                     if (!_level.isClientSide()) {
                        ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.TRANSCENDENT_ARROW.get()));
                        entityToSpawn.setPickUpDelay(10);
                        _level.addFreshEntity(entityToSpawn);
                     }
                  }
               }

               for (int index4 = 0; index4 < Mth.nextInt(RandomSource.create(), 1, 3); index4++) {
                  LevelAccessor var29 = this.world;
                  if (var29 instanceof Level) {
                     Level _level = (Level)var29;
                     if (!_level.isClientSide()) {
                        ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.GIANT_SWORD.get()));
                        entityToSpawn.setPickUpDelay(10);
                        _level.addFreshEntity(entityToSpawn);
                     }
                  }
               }

               for (int index5 = 0; index5 < Mth.nextInt(RandomSource.create(), 10, 100); index5++) {
                  LevelAccessor var31 = this.world;
                  if (var31 instanceof Level) {
                     Level _level = (Level)var31;
                     if (!_level.isClientSide()) {
                        ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.GODLY.get()));
                        entityToSpawn.setPickUpDelay(10);
                        _level.addFreshEntity(entityToSpawn);
                     }
                  }
               }

               for (int index6 = 0; index6 < Mth.nextInt(RandomSource.create(), 10, 100); index6++) {
                  LevelAccessor var33 = this.world;
                  if (var33 instanceof Level) {
                     Level _level = (Level)var33;
                     if (!_level.isClientSide()) {
                        ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(Items.NETHER_STAR));
                        entityToSpawn.setPickUpDelay(10);
                        _level.addFreshEntity(entityToSpawn);
                     }
                  }
               }

               for (int index7 = 0; index7 < Mth.nextInt(RandomSource.create(), 10, 100); index7++) {
                  LevelAccessor var35 = this.world;
                  if (var35 instanceof Level) {
                     Level _level = (Level)var35;
                     if (!_level.isClientSide()) {
                        ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.ABYSSAL.get()));
                        entityToSpawn.setPickUpDelay(10);
                        _level.addFreshEntity(entityToSpawn);
                     }
                  }
               }

               for (int index8 = 0; index8 < Mth.nextInt(RandomSource.create(), 1, 5); index8++) {
                  LevelAccessor var37 = this.world;
                  if (var37 instanceof Level) {
                     Level _level = (Level)var37;
                     if (!_level.isClientSide()) {
                        ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack((ItemLike)TheStrongestModItems.INFINITY_SWORD.get()));
                        entityToSpawn.setPickUpDelay(10);
                        _level.addFreshEntity(entityToSpawn);
                     }
                  }
               }

               MinecraftForge.EVENT_BUS.unregister(this);
            }
         }).start(world, 300);
      }
   }
}
