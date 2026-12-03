package net.mcreator.theomnipotentmod.client.gui;

import net.minecraftforge.client.event.RenderGuiEvent;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.mcreator.theomnipotentmod.procedures.TheOmnipotentGodOverlayDisplayOverlayIngameProcedure;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value={Dist.CLIENT})
public class TheOmnipotentGodOverlayOverlay {
    @SubscribeEvent(priority=EventPriority.NORMAL)
    public static void eventHandler(RenderGuiEvent.Pre event) {
        {
            ResourceLocation _tex = null;
            int w = event.getWindow().getGuiScaledWidth();
            int h = event.getWindow().getGuiScaledHeight();
            int posX = w / 2;
            int posY = h / 2;
            Level _world = null;
            double _x = 0.0;
            double _y = 0.0;
            double _z = 0.0;
            LocalPlayer entity = Minecraft.getInstance().player;
            if (entity != null) {
                _world = entity.level();
                _x = entity.getX();
                _y = entity.getY();
                _z = entity.getZ();
            }
            Level world = _world;
            double x = _x;
            double y = _y;
            double z = _z;
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask((boolean)false);
            RenderSystem.enableBlend();
            RenderSystem.setShader(GameRenderer::getPositionTexShader);
            RenderSystem.blendFuncSeparate((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, (GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ZERO);
            RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            if (TheOmnipotentGodOverlayDisplayOverlayIngameProcedure.execute((Entity)entity)) {
                _tex = new ResourceLocation("the_omnipotent_mod:textures/screens/theomnipotentgodoverlay.png");
                event.getGuiGraphics().blit(_tex, (int)0, (int)0, (float)0.0f, (float)0.0f, (int)w, (int)h, (int)w, (int)h);
            }
            RenderSystem.depthMask((boolean)true);
            RenderSystem.defaultBlendFunc();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        }
    }
}

