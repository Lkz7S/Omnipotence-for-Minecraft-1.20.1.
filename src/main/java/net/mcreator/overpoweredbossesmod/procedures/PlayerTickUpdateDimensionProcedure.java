package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.core.registries.Registries;
import javax.annotation.Nullable;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.PlayerTickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class PlayerTickUpdateDimensionProcedure {
   @SubscribeEvent
   public static void onPlayerTick(PlayerTickEvent event) {
      if (event.phase == Phase.END) {
         execute(event, event.player.level(), event.player);
      }
   }

   public static void execute(LevelAccessor world, Entity entity) {
      execute(null, world, entity);
   }

   private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
      if (entity != null) {
         if (TheStrongestModVariables.MapVariables.get(world).IsOverworldDestroyed
            && Level.OVERWORLD == (world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)
            && entity instanceof ServerPlayer _player
            && !_player.level().isClientSide()) {
            ResourceKey<Level> destinationType = Level.NETHER;
            if (_player.level().dimension() == destinationType) {
               return;
            }

            ServerLevel nextLevel = _player.server.getLevel(destinationType);
            if (nextLevel != null) {
               _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
               _player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
               _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

               for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                  _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
               }

               _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).IsNetherDestroyed
            && Level.NETHER == (world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)
            && entity instanceof ServerPlayer _player
            && !_player.level().isClientSide()) {
            ResourceKey<Level> destinationTypex = Level.END;
            if (_player.level().dimension() == destinationTypex) {
               return;
            }

            ServerLevel nextLevel = _player.server.getLevel(destinationTypex);
            if (nextLevel != null) {
               _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
               _player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
               _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

               for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                  _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
               }

               _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).IsEndDestroyed
            && Level.END == (world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)
            && entity instanceof ServerPlayer _player
            && !_player.level().isClientSide()) {
            ResourceKey<Level> destinationTypexx = ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:cosmic_dimension"));
            if (_player.level().dimension() == destinationTypexx) {
               return;
            }

            ServerLevel nextLevel = _player.server.getLevel(destinationTypexx);
            if (nextLevel != null) {
               _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
               _player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
               _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

               for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                  _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
               }

               _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
            }
         }

         if (TheStrongestModVariables.MapVariables.get(world).IsAllOfCreationDestroyed
            && ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:the_end_of_creation"))
               != (world instanceof Level _lvl ? _lvl.dimension() : Level.OVERWORLD)
            && entity instanceof ServerPlayer _player
            && !_player.level().isClientSide()) {
            ResourceKey<Level> destinationTypexxx = ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:the_end_of_creation"));
            if (_player.level().dimension() == destinationTypexxx) {
               return;
            }

            ServerLevel nextLevel = _player.server.getLevel(destinationTypexxx);
            if (nextLevel != null) {
               _player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0F));
               _player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), _player.getYRot(), _player.getXRot());
               _player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));

               for (MobEffectInstance _effectinstance : _player.getActiveEffects()) {
                  _player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance));
               }

               _player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
            }
         }
      }
   }
}
