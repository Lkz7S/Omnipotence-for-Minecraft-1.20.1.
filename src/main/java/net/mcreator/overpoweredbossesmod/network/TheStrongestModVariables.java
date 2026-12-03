package net.mcreator.overpoweredbossesmod.network;

import java.util.function.Supplier;
import net.mcreator.overpoweredbossesmod.TheStrongestMod;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.NetworkEvent.Context;

@EventBusSubscriber(
   bus = Bus.MOD
)
public class TheStrongestModVariables {
   @SubscribeEvent
   public static void init(FMLCommonSetupEvent event) {
      TheStrongestMod.addNetworkMessage(
         TheStrongestModVariables.SavedDataSyncMessage.class,
         TheStrongestModVariables.SavedDataSyncMessage::buffer,
         TheStrongestModVariables.SavedDataSyncMessage::new,
         TheStrongestModVariables.SavedDataSyncMessage::handler
      );
   }

   @EventBusSubscriber
   public static class EventBusVariableHandlers {
      @SubscribeEvent
      public static void onPlayerLoggedIn(PlayerLoggedInEvent event) {
         if (!event.getEntity().level().isClientSide()) {
            SavedData mapdata = TheStrongestModVariables.MapVariables.get(event.getEntity().level());
            SavedData worlddata = TheStrongestModVariables.WorldVariables.get(event.getEntity().level());
            if (mapdata != null) {
               TheStrongestMod.PACKET_HANDLER
                  .send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new TheStrongestModVariables.SavedDataSyncMessage(0, mapdata));
            }

            if (worlddata != null) {
               TheStrongestMod.PACKET_HANDLER
                  .send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new TheStrongestModVariables.SavedDataSyncMessage(1, worlddata));
            }
         }
      }

      @SubscribeEvent
      public static void onPlayerChangedDimension(PlayerChangedDimensionEvent event) {
         if (!event.getEntity().level().isClientSide()) {
            SavedData worlddata = TheStrongestModVariables.WorldVariables.get(event.getEntity().level());
            if (worlddata != null) {
               TheStrongestMod.PACKET_HANDLER
                  .send(PacketDistributor.PLAYER.with(() -> (ServerPlayer)event.getEntity()), new TheStrongestModVariables.SavedDataSyncMessage(1, worlddata));
            }
         }
      }
   }

   public static class MapVariables extends SavedData {
      public static final String DATA_NAME = "the_strongest_mapvars";
      public boolean IsOverworldDestroyed = false;
      public boolean IsNetherDestroyed = false;
      public boolean IsEndDestroyed = false;
      public boolean IsDimensionBeingDestroyed = false;
      public boolean DoesExistOmniGod = false;
      public boolean DoesExistTranscendentSoul = false;
      public boolean DoesExistAncientGuardian = false;
      public boolean DoesExistWitherGod = false;
      public boolean IsWorldEnderDestroyingUniverse = false;
      public double EnchanterGrowth = 0.0;
      public double TranscendentSoulHPLeft = 0.0;
      public double AncientguardianAttacks = 0.0;
      public double WorldenderAttacks = 0.0;
      public double doesexisttranscendentgod = 0.0;
      public boolean DoesExistTranscendentGod = false;
      public double OmniGodHP = 0.0;
      public double WitherGodHP = 0.0;
      public double AncientGuardianHP = 0.0;
      public double WorldEnderHP = 0.0;
      public double FinalDragonHPLeft = 0.0;
      public boolean DoesExistFinalDragon = false;
      public boolean DoesTheParadoxExist = false;
      public double ParadoxHP = 0.0;
      public boolean IsAllOfCreationDestroyed = false;
      public double ParadoxMoves = 0.0;
      public boolean DoesCreatorExist = false;
      public double CreatorHP = 0.0;
      public double CreatorMoves = 0.0;
      public boolean DoesDestroyerExist = false;
      public double DestroyerMoves = 0.0;
      public double DestroyerHP = 0.0;
      public boolean DoesBoxExist = false;
      public double BoxHP = 0.0;
      public double BoxMoves = 0.0;
      public boolean DoesExistDeneb = false;
      public boolean DoesExistPollux = false;
      public boolean DoesExistSagittarius = false;
      public boolean DoesExistAndromeda = false;
      public double PlayerConceptLevel = 0.0;
      public boolean DoesTerminusExist = false;
      public double TermisHP = 0.0;
      public double TerminusLives = 0.0;
      public double TerminusAttacks = 0.0;
      static TheStrongestModVariables.MapVariables clientSide = new TheStrongestModVariables.MapVariables();

      public static TheStrongestModVariables.MapVariables load(CompoundTag tag) {
         TheStrongestModVariables.MapVariables data = new TheStrongestModVariables.MapVariables();
         data.read(tag);
         return data;
      }

      public void read(CompoundTag nbt) {
         this.IsOverworldDestroyed = nbt.getBoolean("IsOverworldDestroyed");
         this.IsNetherDestroyed = nbt.getBoolean("IsNetherDestroyed");
         this.IsEndDestroyed = nbt.getBoolean("IsEndDestroyed");
         this.IsDimensionBeingDestroyed = nbt.getBoolean("IsDimensionBeingDestroyed");
         this.DoesExistOmniGod = nbt.getBoolean("DoesExistOmniGod");
         this.DoesExistTranscendentSoul = nbt.getBoolean("DoesExistTranscendentSoul");
         this.DoesExistAncientGuardian = nbt.getBoolean("DoesExistAncientGuardian");
         this.DoesExistWitherGod = nbt.getBoolean("DoesExistWitherGod");
         this.IsWorldEnderDestroyingUniverse = nbt.getBoolean("IsWorldEnderDestroyingUniverse");
         this.EnchanterGrowth = nbt.getDouble("EnchanterGrowth");
         this.TranscendentSoulHPLeft = nbt.getDouble("TranscendentSoulHPLeft");
         this.AncientguardianAttacks = nbt.getDouble("AncientguardianAttacks");
         this.WorldenderAttacks = nbt.getDouble("WorldenderAttacks");
         this.doesexisttranscendentgod = nbt.getDouble("doesexisttranscendentgod");
         this.DoesExistTranscendentGod = nbt.getBoolean("DoesExistTranscendentGod");
         this.OmniGodHP = nbt.getDouble("OmniGodHP");
         this.WitherGodHP = nbt.getDouble("WitherGodHP");
         this.AncientGuardianHP = nbt.getDouble("AncientGuardianHP");
         this.WorldEnderHP = nbt.getDouble("WorldEnderHP");
         this.FinalDragonHPLeft = nbt.getDouble("FinalDragonHPLeft");
         this.DoesExistFinalDragon = nbt.getBoolean("DoesExistFinalDragon");
         this.DoesTheParadoxExist = nbt.getBoolean("DoesTheParadoxExist");
         this.ParadoxHP = nbt.getDouble("ParadoxHP");
         this.IsAllOfCreationDestroyed = nbt.getBoolean("IsAllOfCreationDestroyed");
         this.ParadoxMoves = nbt.getDouble("ParadoxMoves");
         this.DoesCreatorExist = nbt.getBoolean("DoesCreatorExist");
         this.CreatorHP = nbt.getDouble("CreatorHP");
         this.CreatorMoves = nbt.getDouble("CreatorMoves");
         this.DoesDestroyerExist = nbt.getBoolean("DoesDestroyerExist");
         this.DestroyerMoves = nbt.getDouble("DestroyerMoves");
         this.DestroyerHP = nbt.getDouble("DestroyerHP");
         this.DoesBoxExist = nbt.getBoolean("DoesBoxExist");
         this.BoxHP = nbt.getDouble("BoxHP");
         this.BoxMoves = nbt.getDouble("BoxMoves");
         this.DoesExistDeneb = nbt.getBoolean("DoesExistDeneb");
         this.DoesExistPollux = nbt.getBoolean("DoesExistPollux");
         this.DoesExistSagittarius = nbt.getBoolean("DoesExistSagittarius");
         this.DoesExistAndromeda = nbt.getBoolean("DoesExistAndromeda");
         this.PlayerConceptLevel = nbt.getDouble("PlayerConceptLevel");
         this.DoesTerminusExist = nbt.getBoolean("DoesTerminusExist");
         this.TermisHP = nbt.getDouble("TermisHP");
         this.TerminusLives = nbt.getDouble("TerminusLives");
         this.TerminusAttacks = nbt.getDouble("TerminusAttacks");
      }

      @Override
      public CompoundTag save(CompoundTag nbt) {
         nbt.putBoolean("IsOverworldDestroyed", this.IsOverworldDestroyed);
         nbt.putBoolean("IsNetherDestroyed", this.IsNetherDestroyed);
         nbt.putBoolean("IsEndDestroyed", this.IsEndDestroyed);
         nbt.putBoolean("IsDimensionBeingDestroyed", this.IsDimensionBeingDestroyed);
         nbt.putBoolean("DoesExistOmniGod", this.DoesExistOmniGod);
         nbt.putBoolean("DoesExistTranscendentSoul", this.DoesExistTranscendentSoul);
         nbt.putBoolean("DoesExistAncientGuardian", this.DoesExistAncientGuardian);
         nbt.putBoolean("DoesExistWitherGod", this.DoesExistWitherGod);
         nbt.putBoolean("IsWorldEnderDestroyingUniverse", this.IsWorldEnderDestroyingUniverse);
         nbt.putDouble("EnchanterGrowth", this.EnchanterGrowth);
         nbt.putDouble("TranscendentSoulHPLeft", this.TranscendentSoulHPLeft);
         nbt.putDouble("AncientguardianAttacks", this.AncientguardianAttacks);
         nbt.putDouble("WorldenderAttacks", this.WorldenderAttacks);
         nbt.putDouble("doesexisttranscendentgod", this.doesexisttranscendentgod);
         nbt.putBoolean("DoesExistTranscendentGod", this.DoesExistTranscendentGod);
         nbt.putDouble("OmniGodHP", this.OmniGodHP);
         nbt.putDouble("WitherGodHP", this.WitherGodHP);
         nbt.putDouble("AncientGuardianHP", this.AncientGuardianHP);
         nbt.putDouble("WorldEnderHP", this.WorldEnderHP);
         nbt.putDouble("FinalDragonHPLeft", this.FinalDragonHPLeft);
         nbt.putBoolean("DoesExistFinalDragon", this.DoesExistFinalDragon);
         nbt.putBoolean("DoesTheParadoxExist", this.DoesTheParadoxExist);
         nbt.putDouble("ParadoxHP", this.ParadoxHP);
         nbt.putBoolean("IsAllOfCreationDestroyed", this.IsAllOfCreationDestroyed);
         nbt.putDouble("ParadoxMoves", this.ParadoxMoves);
         nbt.putBoolean("DoesCreatorExist", this.DoesCreatorExist);
         nbt.putDouble("CreatorHP", this.CreatorHP);
         nbt.putDouble("CreatorMoves", this.CreatorMoves);
         nbt.putBoolean("DoesDestroyerExist", this.DoesDestroyerExist);
         nbt.putDouble("DestroyerMoves", this.DestroyerMoves);
         nbt.putDouble("DestroyerHP", this.DestroyerHP);
         nbt.putBoolean("DoesBoxExist", this.DoesBoxExist);
         nbt.putDouble("BoxHP", this.BoxHP);
         nbt.putDouble("BoxMoves", this.BoxMoves);
         nbt.putBoolean("DoesExistDeneb", this.DoesExistDeneb);
         nbt.putBoolean("DoesExistPollux", this.DoesExistPollux);
         nbt.putBoolean("DoesExistSagittarius", this.DoesExistSagittarius);
         nbt.putBoolean("DoesExistAndromeda", this.DoesExistAndromeda);
         nbt.putDouble("PlayerConceptLevel", this.PlayerConceptLevel);
         nbt.putBoolean("DoesTerminusExist", this.DoesTerminusExist);
         nbt.putDouble("TermisHP", this.TermisHP);
         nbt.putDouble("TerminusLives", this.TerminusLives);
         nbt.putDouble("TerminusAttacks", this.TerminusAttacks);
         return nbt;
      }

      public void syncData(LevelAccessor world) {
         this.setDirty();
         if (world instanceof Level && !world.isClientSide()) {
            TheStrongestMod.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new TheStrongestModVariables.SavedDataSyncMessage(0, this));
         }
      }

      public static TheStrongestModVariables.MapVariables get(LevelAccessor world) {
         return world instanceof ServerLevelAccessor serverLevelAcc
            ? (TheStrongestModVariables.MapVariables)serverLevelAcc.getLevel()
               .getServer()
               .getLevel(Level.OVERWORLD)
               .getDataStorage()
               .computeIfAbsent(e -> load(e), TheStrongestModVariables.MapVariables::new, "the_strongest_mapvars")
            : clientSide;
      }
   }

   public static class SavedDataSyncMessage {
      public int type;
      public SavedData data;

      public SavedDataSyncMessage(FriendlyByteBuf buffer) {
         this.type = buffer.readInt();
         this.data = (SavedData)(this.type == 0 ? new TheStrongestModVariables.MapVariables() : new TheStrongestModVariables.WorldVariables());
         if (this.data instanceof TheStrongestModVariables.MapVariables _mapvars) {
            _mapvars.read(buffer.readNbt());
         } else if (this.data instanceof TheStrongestModVariables.WorldVariables _worldvars) {
            _worldvars.read(buffer.readNbt());
         }
      }

      public SavedDataSyncMessage(int type, SavedData data) {
         this.type = type;
         this.data = data;
      }

      public static void buffer(TheStrongestModVariables.SavedDataSyncMessage message, FriendlyByteBuf buffer) {
         buffer.writeInt(message.type);
         buffer.writeNbt(message.data.save(new CompoundTag()));
      }

      public static void handler(TheStrongestModVariables.SavedDataSyncMessage message, Supplier<Context> contextSupplier) {
         Context context = contextSupplier.get();
         context.enqueueWork(() -> {
            if (!context.getDirection().getReceptionSide().isServer()) {
               if (message.type == 0) {
                  TheStrongestModVariables.MapVariables.clientSide = (TheStrongestModVariables.MapVariables)message.data;
               } else {
                  TheStrongestModVariables.WorldVariables.clientSide = (TheStrongestModVariables.WorldVariables)message.data;
               }
            }
         });
         context.setPacketHandled(true);
      }
   }

   public static class WorldVariables extends SavedData {
      public static final String DATA_NAME = "the_strongest_worldvars";
      public double OmnipotentHeart = 0.0;
      public double OmnipotentAttacks = 0.0;
      public double TranscendentAttacks = 0.0;
      public double WithergodAttacks = 0.0;
      public double FinalDragonAttacks = 0.0;
      public double DenebHP = 0.0;
      public double PolluxHP = 0.0;
      public double SagittariusHP = 0.0;
      public double AndromedaHP = 0.0;
      static TheStrongestModVariables.WorldVariables clientSide = new TheStrongestModVariables.WorldVariables();

      public static TheStrongestModVariables.WorldVariables load(CompoundTag tag) {
         TheStrongestModVariables.WorldVariables data = new TheStrongestModVariables.WorldVariables();
         data.read(tag);
         return data;
      }

      public void read(CompoundTag nbt) {
         this.OmnipotentHeart = nbt.getDouble("OmnipotentHeart");
         this.OmnipotentAttacks = nbt.getDouble("OmnipotentAttacks");
         this.TranscendentAttacks = nbt.getDouble("TranscendentAttacks");
         this.WithergodAttacks = nbt.getDouble("WithergodAttacks");
         this.FinalDragonAttacks = nbt.getDouble("FinalDragonAttacks");
         this.DenebHP = nbt.getDouble("DenebHP");
         this.PolluxHP = nbt.getDouble("PolluxHP");
         this.SagittariusHP = nbt.getDouble("SagittariusHP");
         this.AndromedaHP = nbt.getDouble("AndromedaHP");
      }

      @Override
      public CompoundTag save(CompoundTag nbt) {
         nbt.putDouble("OmnipotentHeart", this.OmnipotentHeart);
         nbt.putDouble("OmnipotentAttacks", this.OmnipotentAttacks);
         nbt.putDouble("TranscendentAttacks", this.TranscendentAttacks);
         nbt.putDouble("WithergodAttacks", this.WithergodAttacks);
         nbt.putDouble("FinalDragonAttacks", this.FinalDragonAttacks);
         nbt.putDouble("DenebHP", this.DenebHP);
         nbt.putDouble("PolluxHP", this.PolluxHP);
         nbt.putDouble("SagittariusHP", this.SagittariusHP);
         nbt.putDouble("AndromedaHP", this.AndromedaHP);
         return nbt;
      }

      public void syncData(LevelAccessor world) {
         this.setDirty();
         if (world instanceof Level level && !level.isClientSide()) {
            TheStrongestMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(level::dimension), new TheStrongestModVariables.SavedDataSyncMessage(1, this));
         }
      }

      public static TheStrongestModVariables.WorldVariables get(LevelAccessor world) {
         return world instanceof ServerLevel level
            ? (TheStrongestModVariables.WorldVariables)level.getDataStorage()
               .computeIfAbsent(e -> load(e), TheStrongestModVariables.WorldVariables::new, "the_strongest_worldvars")
            : clientSide;
      }
   }
}
