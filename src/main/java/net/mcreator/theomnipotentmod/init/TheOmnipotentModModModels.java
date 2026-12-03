package net.mcreator.theomnipotentmod.init;

import net.mcreator.theomnipotentmod.client.model.ModelCustomModel;
import net.mcreator.theomnipotentmod.client.model.ModelXtrotost;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class TheOmnipotentModModModels {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModelCustomModel.LAYER_LOCATION, ModelCustomModel::createBodyLayer);
        event.registerLayerDefinition(ModelXtrotost.LAYER_LOCATION, ModelXtrotost::createBodyLayer);
    }
}

