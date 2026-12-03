package net.mcreator.theomnipotentmod.potion;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.client.extensions.common.IClientMobEffectExtensions;
import java.util.function.Consumer;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;

public class TheOmnipotentGodEffectMobEffect
extends MobEffect {
    public TheOmnipotentGodEffectMobEffect() {
        super(MobEffectCategory.NEUTRAL, -1);
    }

    @Override
    public String getDescriptionId() {
        return "effect.the_omnipotent_mod.the_omnipotent_god_effect";
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public void initializeClient(Consumer<IClientMobEffectExtensions> consumer) {
        consumer.accept(new IClientMobEffectExtensions() {
            @Override
            public boolean isVisibleInInventory(MobEffectInstance effect) {
                return false;
            }

            @Override
            public boolean renderInventoryText(MobEffectInstance instance, EffectRenderingInventoryScreen<?> screen, GuiGraphics guiGraphics, int x, int y, int blitOffset) {
                return true;
            }

            @Override
            public boolean isVisibleInGui(MobEffectInstance effect) {
                return false;
            }
        });
    }
}
