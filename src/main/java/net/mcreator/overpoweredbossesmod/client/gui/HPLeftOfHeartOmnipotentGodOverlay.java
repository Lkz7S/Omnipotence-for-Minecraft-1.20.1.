package net.mcreator.overpoweredbossesmod.client.gui;

import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import net.mcreator.overpoweredbossesmod.procedures.HeartOfOmnipotentGodOverlayDisplayConditionProcedure;
import net.mcreator.overpoweredbossesmod.procedures.IsOmniHpLessThanNinetyProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniEightProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniElevenProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniFiveProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniFourProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniNineProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniOneProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniSevenProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniSixProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniTenProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniThreeProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniTwelveProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniTwoProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmniZeroProcedure;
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
public class HPLeftOfHeartOmnipotentGodOverlay {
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
         if (HeartOfOmnipotentGodOverlayDisplayConditionProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/omniheartbossbar.png");
            event.getGuiGraphics().blit(_tex, posX + -235, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (IsOmniHpLessThanNinetyProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -235, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniTwelveProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -244, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniElevenProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -253, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniTenProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -262, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniNineProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -271, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniEightProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -279, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniSevenProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -288, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniSixProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -297, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniFiveProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -306, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniFourProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -315, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniThreeProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -324, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniTwoProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -333, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniOneProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -337, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (OmniZeroProcedure.execute(world)) {
            _tex = new ResourceLocation("the_strongest:textures/screens/hptakenaway.png");
            event.getGuiGraphics().blit(_tex, posX + -346, posY + -138, 0.0F, 0.0F, 160, 160, 160, 160);
         }

         if (HeartOfOmnipotentGodOverlayDisplayConditionProcedure.execute(world)) {
            event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.the_strongest.hp_left_of_heart_omnipotent_god.label_varintegeromnipotenthearte10"), (int)(posX + -211), (int)(posY + -65), -1, false);
         }

         if (HeartOfOmnipotentGodOverlayDisplayConditionProcedure.execute(world)) {
            event.getGuiGraphics().drawString(Minecraft.getInstance().font, Component.translatable("gui.the_strongest.hp_left_of_heart_omnipotent_god.label_heart_of_omnipotent_god"), (int)(posX + -211), (int)(posY + -116), -13057, false);
         }

         RenderSystem.depthMask(true);
         RenderSystem.defaultBlendFunc();
         RenderSystem.enableDepthTest();
         RenderSystem.disableBlend();
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }
}
