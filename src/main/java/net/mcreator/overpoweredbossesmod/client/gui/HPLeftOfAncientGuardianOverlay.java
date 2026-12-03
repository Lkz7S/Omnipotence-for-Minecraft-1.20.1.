package net.mcreator.overpoweredbossesmod.client.gui;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.procedures.HPLeftOfAncientGuardianDisplayOverlayIngameProcedure;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber({Dist.CLIENT})
public class HPLeftOfAncientGuardianOverlay {
   @SubscribeEvent(
      priority = EventPriority.HIGH
   )
   public static void eventHandler(RenderGuiEvent.Pre event) {
      {
         ResourceLocation _tex = null;
         int w = event.getWindow().getGuiScaledWidth();
         int h = event.getWindow().getGuiScaledHeight();
         int posX = w / 2;
         int posY = h / 2;
         Level world = null;
         double x = 0.0;
         double y = 0.0;
         double z = 0.0;
         Player entity = Minecraft.getInstance().player;
         if (entity != null) {
            world = entity.level();
            x = entity.getX();
            y = entity.getY();
            z = entity.getZ();
         }

         if (HPLeftOfAncientGuardianDisplayOverlayIngameProcedure.execute(world)) {
            event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.the_strongest.hp_left_of_ancient_guardian.label_varancientguardianhpe100400e"), (int)(posX + -210), (int)(posY + -9), -65536, false);
            event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.the_strongest.hp_left_of_ancient_guardian.label_the_ancient_guardian"), (int)(posX + -209), (int)(posY + -20), -16737793, false);
         }
      }
   }
}
