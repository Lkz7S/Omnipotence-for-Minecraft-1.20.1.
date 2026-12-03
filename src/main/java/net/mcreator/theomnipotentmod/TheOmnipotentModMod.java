package net.mcreator.theomnipotentmod;

import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModEntities;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModItems;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModMenus;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModMobEffects;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModTabs;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(value="the_omnipotent_mod")
public class TheOmnipotentModMod {
    public static final Logger LOGGER = LogManager.getLogger(TheOmnipotentModMod.class);
    public static final String MODID = "the_omnipotent_mod";
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel((ResourceLocation)new ResourceLocation("the_omnipotent_mod", "the_omnipotent_mod"), () -> "1", "1"::equals, "1"::equals);
    private static int messageID = 0;

    public TheOmnipotentModMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        TheOmnipotentModModItems.REGISTRY.register(bus);
        TheOmnipotentModModEntities.REGISTRY.register(bus);
        TheOmnipotentModModMobEffects.REGISTRY.register(bus);
        TheOmnipotentModModTabs.REGISTRY.register(bus);
        TheOmnipotentModModMenus.REGISTRY.register(bus);
    }

    public static <T> void addNetworkMessage(Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<NetworkEvent.Context>> messageConsumer) {
        PACKET_HANDLER.registerMessage(messageID, messageType, encoder, decoder, messageConsumer);
        ++messageID;
    }
}

