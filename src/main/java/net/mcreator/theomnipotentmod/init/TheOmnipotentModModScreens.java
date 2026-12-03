package net.mcreator.theomnipotentmod.init;

import net.mcreator.theomnipotentmod.client.gui.PiqueKakGuiScreen;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class TheOmnipotentModModScreens {
    @SubscribeEvent
    public static void clientLoad(FMLClientSetupEvent event) {
        event.enqueueWork(() -> MenuScreens.register(TheOmnipotentModModMenus.PIQUE_KAK_GUI.get(), PiqueKakGuiScreen::new));
    }
}

