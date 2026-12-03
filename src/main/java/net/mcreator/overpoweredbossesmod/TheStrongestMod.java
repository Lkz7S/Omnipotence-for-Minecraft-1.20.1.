package net.mcreator.overpoweredbossesmod;

import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlockEntities;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlocks;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModFeatures;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTabs;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModMenus;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTreeDecorators;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModSounds;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.NetworkEvent.Context;
import net.minecraftforge.network.simple.SimpleChannel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("the_strongest")
public class TheStrongestMod {
   public static final Logger LOGGER = LogManager.getLogger(TheStrongestMod.class);
   public static final String MODID = "the_strongest";
   private static final String PROTOCOL_VERSION = "1";
   public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel(
      new ResourceLocation("the_strongest", "the_strongest"), () -> "1", "1"::equals, "1"::equals
   );
   private static int messageID = 0;

   public TheStrongestMod() {
      IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
      TheStrongestModSounds.REGISTRY.register(bus);
      TheStrongestModBlocks.REGISTRY.register(bus);
      TheStrongestModItems.REGISTRY.register(bus);
      TheStrongestModEntities.REGISTRY.register(bus);
      TheStrongestModBlockEntities.REGISTRY.register(bus);
      TheStrongestModFeatures.REGISTRY.register(bus);
      TheStrongestModTreeDecorators.REGISTRY.register(bus);
      TheStrongestModMenus.REGISTRY.register(bus);
      TheStrongestModTabs.REGISTRY.register(bus);
      net.mcreator.overpoweredbossesmod.world.teleporter.TheFirstTeleporter.REGISTRY.register(bus);
      net.mcreator.overpoweredbossesmod.world.teleporter.TheAbyssTeleporter.REGISTRY.register(bus);
      net.mcreator.overpoweredbossesmod.world.teleporter.TheGatewayTeleporter.REGISTRY.register(bus);
      net.mcreator.overpoweredbossesmod.world.teleporter.CosmicDimensionTeleporter.REGISTRY.register(bus);
      net.mcreator.overpoweredbossesmod.world.teleporter.TheCelestialDimensionTeleporter.REGISTRY.register(bus);
   }

   public static <T> void addNetworkMessage(
      Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<Context>> messageConsumer
   ) {
      PACKET_HANDLER.registerMessage(messageID, messageType, encoder, decoder, messageConsumer);
      messageID++;
   }
}
