package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import java.util.Map;
import java.util.function.Supplier;
import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.mcreator.overpoweredbossesmod.entity.GargantuanSilverfishEntity;
import net.mcreator.overpoweredbossesmod.entity.GiantWitherEntity;
import net.mcreator.overpoweredbossesmod.entity.GodEntity;
import net.mcreator.overpoweredbossesmod.entity.HellishBlazeEntity;
import net.mcreator.overpoweredbossesmod.entity.HugeEndermiteEntity;
import net.mcreator.overpoweredbossesmod.entity.HypergiantSlimeEntity;
import net.mcreator.overpoweredbossesmod.entity.MonumentalEndermanEntity;
import net.mcreator.overpoweredbossesmod.entity.OmegaIronGolemEntity;
import net.mcreator.overpoweredbossesmod.entity.OmniGodContainedEntity;
import net.mcreator.overpoweredbossesmod.entity.StormCreeperEntity;
import net.mcreator.overpoweredbossesmod.entity.TheCosmicRulerEntity;
import net.mcreator.overpoweredbossesmod.entity.TheEnchanterEntity;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.mcreator.overpoweredbossesmod.entity.TheWorldEnderEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlocks;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class DimensionalSealUsedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:cosmic_dimension"))
            == (world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)) {
            ItemStack var148;
            label349: {
               if (entity instanceof ServerPlayer _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt) {
                  var148 = ((Slot)_slt.get(0)).getItem();
                  break label349;
               }

               var148 = ItemStack.EMPTY;
            }

            if (var148.getItem() == ((Block)TheStrongestModBlocks.STAR_CLUSTER.get()).asItem()) {
               if (entity instanceof ServerPlayer _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
                  ((Slot)_slots.get(0)).set(ItemStack.EMPTY);
                  _player.containerMenu.broadcastChanges();
               }

               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new TheCosmicRulerEntity((EntityType<TheCosmicRulerEntity>)TheStrongestModEntities.THE_COSMIC_RULER.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }
         }

         if (ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:the_abyss"))
            == (world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)) {
            ItemStack var150;
            label340: {
               if (entity instanceof ServerPlayer _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt) {
                  var150 = ((Slot)_slt.get(0)).getItem();
                  break label340;
               }

               var150 = ItemStack.EMPTY;
            }

            if (var150.getItem() == TheStrongestModItems.TRANSCENDENT_ORB.get()) {
               if (entity instanceof ServerPlayer _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
                  ((Slot)_slots.get(0)).set(ItemStack.EMPTY);
                  _player.containerMenu.broadcastChanges();
               }

               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new TheTranscendentSoulEntity(
                     (EntityType<TheTranscendentSoulEntity>)TheStrongestModEntities.THE_TRANSCENDENT_SOUL.get(), _level
                  );
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }

            label333: {
               if (entity instanceof ServerPlayer _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt) {
                  var150 = ((Slot)_slt.get(0)).getItem();
                  break label333;
               }

               var150 = ItemStack.EMPTY;
            }

            if (var150.getItem() == Blocks.BEACON.asItem()) {
               if (entity instanceof ServerPlayer _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
                  ((Slot)_slots.get(0)).set(ItemStack.EMPTY);
                  _player.containerMenu.broadcastChanges();
               }

               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new TheEnchanterEntity((EntityType<TheEnchanterEntity>)TheStrongestModEntities.THE_ENCHANTER.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }

            label326: {
               if (entity instanceof ServerPlayer _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt) {
                  var150 = ((Slot)_slt.get(0)).getItem();
                  break label326;
               }

               var150 = ItemStack.EMPTY;
            }

            if (var150.getItem() == TheStrongestModItems.GIANT_WITHER_SUMMONER.get()) {
               if (entity instanceof ServerPlayer _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
                  ((Slot)_slots.get(0)).set(ItemStack.EMPTY);
                  _player.containerMenu.broadcastChanges();
               }

               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new GiantWitherEntity((EntityType<GiantWitherEntity>)TheStrongestModEntities.GIANT_WITHER.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }

            label319: {
               if (entity instanceof ServerPlayer _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt) {
                  var150 = ((Slot)_slt.get(0)).getItem();
                  break label319;
               }

               var150 = ItemStack.EMPTY;
            }

            if (var150.getItem() == TheStrongestModItems.ANCIENT_GUARDIAN_SUMMONER.get()) {
               if (entity instanceof ServerPlayer _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
                  ((Slot)_slots.get(0)).set(ItemStack.EMPTY);
                  _player.containerMenu.broadcastChanges();
               }

               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new AncientGuardianEntity((EntityType<AncientGuardianEntity>)TheStrongestModEntities.ANCIENT_GUARDIAN.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }

            label312: {
               if (entity instanceof ServerPlayer _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt) {
                  var150 = ((Slot)_slt.get(0)).getItem();
                  break label312;
               }

               var150 = ItemStack.EMPTY;
            }

            if (var150.getItem() == TheStrongestModItems.ORB_OF_OMNIPOTENCE.get()) {
               if (entity instanceof ServerPlayer _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
                  ((Slot)_slots.get(0)).set(ItemStack.EMPTY);
                  _player.containerMenu.broadcastChanges();
               }

               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new OmniGodContainedEntity(
                     (EntityType<OmniGodContainedEntity>)TheStrongestModEntities.OMNI_GOD_CONTAINED.get(), _level
                  );
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }

            label305: {
               if (entity instanceof ServerPlayer _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt) {
                  var150 = ((Slot)_slt.get(0)).getItem();
                  break label305;
               }

               var150 = ItemStack.EMPTY;
            }

            if (var150.getItem() == TheStrongestModItems.TRANSCENDENT_SHARD.get()) {
               if (entity instanceof ServerPlayer _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
                  ((Slot)_slots.get(0)).set(ItemStack.EMPTY);
                  _player.containerMenu.broadcastChanges();
               }

               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new GodEntity((EntityType<GodEntity>)TheStrongestModEntities.GOD.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }

            label298: {
               if (entity instanceof ServerPlayer _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt) {
                  var150 = ((Slot)_slt.get(0)).getItem();
                  break label298;
               }

               var150 = ItemStack.EMPTY;
            }

            if (var150.getItem() == TheStrongestModItems.WORLD_ENDER_SUMMONER.get()) {
               if (entity instanceof ServerPlayer _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
                  ((Slot)_slots.get(0)).set(ItemStack.EMPTY);
                  _player.containerMenu.broadcastChanges();
               }

               if (world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new TheWorldEnderEntity((EntityType<TheWorldEnderEntity>)TheStrongestModEntities.THE_WORLD_ENDER.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }

            label291: {
               if (entity instanceof ServerPlayer _plrSlotItem && _plrSlotItem.containerMenu instanceof Supplier _splr && _splr.get() instanceof Map _slt) {
                  var150 = ((Slot)_slt.get(0)).getItem();
                  break label291;
               }

               var150 = ItemStack.EMPTY;
            }

            if (var150.getItem() == TheStrongestModItems.GIANT_DNA.get()) {
               if (entity instanceof ServerPlayer _player && _player.containerMenu instanceof Supplier _current && _current.get() instanceof Map _slots) {
                  ((Slot)_slots.get(0)).set(ItemStack.EMPTY);
                  _player.containerMenu.broadcastChanges();
               }

               if (Mth.nextInt(RandomSource.create(), 1, 8) == 1) {
                  if (world instanceof ServerLevel _level) {
                     Entity entityToSpawn = new GargantuanSilverfishEntity(
                        (EntityType<GargantuanSilverfishEntity>)TheStrongestModEntities.GARGANTUAN_SILVERFISH.get(), _level
                     );
                     entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                     if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                        _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                     }

                     world.addFreshEntity(entityToSpawn);
                  }
               } else if (Mth.nextInt(RandomSource.create(), 1, 7) == 1) {
                  if (world instanceof ServerLevel _level) {
                     Entity entityToSpawn = new HellishBlazeEntity((EntityType<HellishBlazeEntity>)TheStrongestModEntities.HELLISH_BLAZE.get(), _level);
                     entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                     if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                        _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                     }

                     world.addFreshEntity(entityToSpawn);
                  }
               } else if (Mth.nextInt(RandomSource.create(), 1, 6) == 1) {
                  if (world instanceof ServerLevel _level) {
                     Entity entityToSpawn = new HugeEndermiteEntity((EntityType<HugeEndermiteEntity>)TheStrongestModEntities.HUGE_ENDERMITE.get(), _level);
                     entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                     if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                        _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                     }

                     world.addFreshEntity(entityToSpawn);
                  }
               } else if (Mth.nextInt(RandomSource.create(), 1, 5) == 1) {
                  if (world instanceof ServerLevel _level) {
                     Entity entityToSpawn = new HypergiantSlimeEntity((EntityType<HypergiantSlimeEntity>)TheStrongestModEntities.HYPERGIANT_SLIME.get(), _level);
                     entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                     if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                        _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                     }

                     world.addFreshEntity(entityToSpawn);
                  }
               } else if (Mth.nextInt(RandomSource.create(), 1, 4) == 1) {
                  if (world instanceof ServerLevel _level) {
                     Entity entityToSpawn = new MonumentalEndermanEntity(
                        (EntityType<MonumentalEndermanEntity>)TheStrongestModEntities.MONUMENTAL_ENDERMAN.get(), _level
                     );
                     entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                     if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                        _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                     }

                     world.addFreshEntity(entityToSpawn);
                  }
               } else if (Mth.nextInt(RandomSource.create(), 1, 3) == 1) {
                  if (world instanceof ServerLevel _level) {
                     Entity entityToSpawn = new OmegaIronGolemEntity((EntityType<OmegaIronGolemEntity>)TheStrongestModEntities.OMEGA_IRON_GOLEM.get(), _level);
                     entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                     if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                        _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                     }

                     world.addFreshEntity(entityToSpawn);
                  }
               } else if (Mth.nextInt(RandomSource.create(), 1, 2) == 1) {
                  if (world instanceof ServerLevel _level) {
                     Entity entityToSpawn = new StormCreeperEntity((EntityType<StormCreeperEntity>)TheStrongestModEntities.STORM_CREEPER.get(), _level);
                     entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                     if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                        _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                     }

                     world.addFreshEntity(entityToSpawn);
                  }
               } else if (Mth.nextInt(RandomSource.create(), 1, 1) == 1 && world instanceof ServerLevel _level) {
                  Entity entityToSpawn = new WitherGodEntity((EntityType<WitherGodEntity>)TheStrongestModEntities.WITHER_GOD.get(), _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }
         }
      }
   }
}
