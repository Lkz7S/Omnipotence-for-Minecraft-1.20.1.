package net.mcreator.overpoweredbossesmod.client.gui;

import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.mcreator.overpoweredbossesmod.procedures.TranscendentGodExistanceDisplayOverlayIngameProcedure;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber({Dist.CLIENT})
public class HPLeftOfTranscendentGodOverlay {
   @SubscribeEvent(
      priority = EventPriority.HIGHEST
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

         RenderSystem.disableDepthTest();
         RenderSystem.depthMask(false);
         RenderSystem.enableBlend();
         RenderSystem.setShader(GameRenderer::getPositionTexShader);
         RenderSystem.blendFuncSeparate(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         if (TranscendentGodExistanceDisplayOverlayIngameProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/trannscendent_god_bossbar.png");
            event.getGuiGraphics().blit(_tex, posX + -80, posY + -122, 0.0F, 0.0F, 160, 160, 160, 160);
            _tex = new ResourceLocation("the_strongest:textures/screens/dark_energy.png");
            event.getGuiGraphics().blit(_tex, posX + 75, posY + -95, 0.0F, 0.0F, 16, 16, 16, 16);
            _tex = new ResourceLocation("the_strongest:textures/screens/dark_energy.png");
            event.getGuiGraphics().blit(_tex, posX + -95, posY + -49, 0.0F, 0.0F, 16, 16, 16, 16);
            event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.the_strongest.hp_left_of_transcendent_god.label_the_transcendent_god"), (int)(posX + -78), (int)(posY + -118), -1, false);
            event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.the_strongest.hp_left_of_transcendent_god.label_infinityinfinity_hp"), (int)(posX + -54), (int)(posY + -47), -4854785, false);
         }

         RenderSystem.depthMask(true);
         RenderSystem.defaultBlendFunc();
         RenderSystem.enableDepthTest();
         RenderSystem.disableBlend();
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }
}
