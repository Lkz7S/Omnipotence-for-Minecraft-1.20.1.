package net.mcreator.overpoweredbossesmod.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import java.util.HashMap;
import net.mcreator.overpoweredbossesmod.TheStrongestMod;
import net.mcreator.overpoweredbossesmod.network.DimensionalSealGUIButtonMessage;
import net.mcreator.overpoweredbossesmod.world.inventory.DimensionalSealGUIMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class DimensionalSealGUIScreen extends AbstractContainerScreen<DimensionalSealGUIMenu> {
   private static final HashMap<String, Object> guistate = DimensionalSealGUIMenu.guistate;
   private final Level world;
   private final int x;
   private final int y;
   private final int z;
   private final Player entity;
   Button button_activate;
   private static final ResourceLocation texture = new ResourceLocation("the_strongest:textures/screens/dimensional_seal_gui.png");

   public DimensionalSealGUIScreen(DimensionalSealGUIMenu container, Inventory inventory, Component text) {
      super(container, inventory, text);
      this.world = container.world;
      this.x = container.x;
      this.y = container.y;
      this.z = container.z;
      this.entity = container.entity;
      this.imageWidth = 176;
      this.imageHeight = 166;
   }

   @Override
   public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
      this.renderBackground(guiGraphics);
      super.render(guiGraphics, mouseX, mouseY, partialTicks);
      this.renderTooltip(guiGraphics, mouseX, mouseY);
   }

   @Override
   protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      guiGraphics.blit(texture, this.leftPos, this.topPos, 0.0F, 0.0F, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
      RenderSystem.disableBlend();
   }

   @Override
   public boolean keyPressed(int key, int b, int c) {
      if (key == 256) {
         this.minecraft.player.closeContainer();
         return true;
      } else {
         return super.keyPressed(key, b, c);
      }
   }

   @Override
   public void containerTick() {
      super.containerTick();
   }

   @Override
   protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
      guiGraphics.drawString(this.font, Component.translatable("gui.the_strongest.dimensional_seal_gui.label_dimensional_seal"), 47, 16, -65281, false);
   }

   @Override
   public void onClose() {
      super.onClose();
   }

   @Override
   public void init() {
      super.init();
      this.button_activate = Button.builder(Component.translatable("gui.the_strongest.dimensional_seal_gui.button_activate"), e -> {
            TheStrongestMod.PACKET_HANDLER.sendToServer(new DimensionalSealGUIButtonMessage(0, this.x, this.y, this.z));
            DimensionalSealGUIButtonMessage.handleButtonAction(this.entity, 0, this.x, this.y, this.z);
         }).bounds(this.leftPos + 56, this.topPos + 57, 67, 20).build();
      guistate.put("button:button_activate", this.button_activate);
      this.addRenderableWidget(this.button_activate);
   }
}
