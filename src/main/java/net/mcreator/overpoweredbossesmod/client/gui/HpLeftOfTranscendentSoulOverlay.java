package net.mcreator.overpoweredbossesmod.client.gui;

import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.mcreator.overpoweredbossesmod.procedures.TranscendentSoulBossbarShownProcedure;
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
public class HpLeftOfTranscendentSoulOverlay {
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

         RenderSystem.disableDepthTest();
         RenderSystem.depthMask(false);
         RenderSystem.enableBlend();
         RenderSystem.setShader(GameRenderer::getPositionTexShader);
         RenderSystem.blendFuncSeparate(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         if (TranscendentSoulBossbarShownProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/transcendentsoulhp.png");
            event.getGuiGraphics().blit(_tex, posX + 57, posY + -125, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (TranscendentSoulBossbarShownProcedure.execute(world)) {
            event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.the_strongest.hp_left_of_transcendent_soul.label_the_transcendent_soul"), (int)(posX + 83), (int)(posY + -117), -1, false);
         }

         if (TranscendentSoulBossbarShownProcedure.execute(world)) {
            event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.the_strongest.hp_left_of_transcendent_soul.label_varintegertranscendentsoulhpl"), (int)(posX + 62), (int)(posY + -43), -4854785, false);
         }

         RenderSystem.depthMask(true);
         RenderSystem.defaultBlendFunc();
         RenderSystem.enableDepthTest();
         RenderSystem.disableBlend();
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }
}
