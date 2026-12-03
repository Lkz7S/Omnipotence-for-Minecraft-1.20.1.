package net.mcreator.overpoweredbossesmod.init;

import net.mcreator.overpoweredbossesmod.client.model.ModelDyingOmnipotent;
import net.mcreator.overpoweredbossesmod.client.model.ModelTheDimensionalPortal;
import net.mcreator.overpoweredbossesmod.client.model.Modelbig_player;
import net.mcreator.overpoweredbossesmod.client.model.Modelbiggestslime;
import net.mcreator.overpoweredbossesmod.client.model.Modelcreator;
import net.mcreator.overpoweredbossesmod.client.model.Modelcustom_model;
import net.mcreator.overpoweredbossesmod.client.model.Modelelemental_god;
import net.mcreator.overpoweredbossesmod.client.model.Modelfinaldragon;
import net.mcreator.overpoweredbossesmod.client.model.Modelgargantuan_silverfish;
import net.mcreator.overpoweredbossesmod.client.model.Modelgiant;
import net.mcreator.overpoweredbossesmod.client.model.ModelgiantWither;
import net.mcreator.overpoweredbossesmod.client.model.Modelgiant_asteroid;
import net.mcreator.overpoweredbossesmod.client.model.Modelgiant_dragon;
import net.mcreator.overpoweredbossesmod.client.model.Modelgiant_enderman;
import net.mcreator.overpoweredbossesmod.client.model.Modelgiantguardian;
import net.mcreator.overpoweredbossesmod.client.model.Modelgiantslime;
import net.mcreator.overpoweredbossesmod.client.model.Modelgod;
import net.mcreator.overpoweredbossesmod.client.model.Modelhellish_blaze;
import net.mcreator.overpoweredbossesmod.client.model.Modelhuge_endermite;
import net.mcreator.overpoweredbossesmod.client.model.Modelhuman;
import net.mcreator.overpoweredbossesmod.client.model.Modelirongolem;
import net.mcreator.overpoweredbossesmod.client.model.Modelminiverse;
import net.mcreator.overpoweredbossesmod.client.model.Modelnether_god;
import net.mcreator.overpoweredbossesmod.client.model.Modelnigh_omnipotent_blackhole;
import net.mcreator.overpoweredbossesmod.client.model.Modelnigh_omnipotent_core;
import net.mcreator.overpoweredbossesmod.client.model.Modelomegagolem;
import net.mcreator.overpoweredbossesmod.client.model.Modelprettygiantslime;
import net.mcreator.overpoweredbossesmod.client.model.Modelsea_king;
import net.mcreator.overpoweredbossesmod.client.model.Modelskygoddragon;
import net.mcreator.overpoweredbossesmod.client.model.Modelspiderqueen;
import net.mcreator.overpoweredbossesmod.client.model.Modelstorm_creeper;
import net.mcreator.overpoweredbossesmod.client.model.Modelsuper_blaze;
import net.mcreator.overpoweredbossesmod.client.model.Modelsuperbigslime;
import net.mcreator.overpoweredbossesmod.client.model.Modelsupergiant;
import net.mcreator.overpoweredbossesmod.client.model.ModelsupergiantWither;
import net.mcreator.overpoweredbossesmod.client.model.Modelsupergiant_asteroid;
import net.mcreator.overpoweredbossesmod.client.model.Modelsupergiantslime;
import net.mcreator.overpoweredbossesmod.client.model.Modelthe_beast_one;
import net.mcreator.overpoweredbossesmod.client.model.Modelthe_beast_three;
import net.mcreator.overpoweredbossesmod.client.model.Modelthe_beast_two;
import net.mcreator.overpoweredbossesmod.client.model.Modelthe_box_entity;
import net.mcreator.overpoweredbossesmod.client.model.Modelthe_dimensional_god;
import net.mcreator.overpoweredbossesmod.client.model.Modelthe_enchanter;
import net.mcreator.overpoweredbossesmod.client.model.Modelthe_paradox;
import net.mcreator.overpoweredbossesmod.client.model.Modelthedestroyer;
import net.mcreator.overpoweredbossesmod.client.model.Modeltheordinal;
import net.mcreator.overpoweredbossesmod.client.model.Modeltranscendent_god;
import net.mcreator.overpoweredbossesmod.client.model.Modeltremendous_zombie;
import net.mcreator.overpoweredbossesmod.client.model.Modelwitherzilla;
import net.mcreator.overpoweredbossesmod.client.model.Modelworld_ender;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent.RegisterLayerDefinitions;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(
   bus = Bus.MOD,
   value = {Dist.CLIENT}
)
public class TheStrongestModModels {
   @SubscribeEvent
   public static void registerLayerDefinitions(RegisterLayerDefinitions event) {
      event.registerLayerDefinition(Modelthe_enchanter.LAYER_LOCATION, Modelthe_enchanter::createBodyLayer);
      event.registerLayerDefinition(Modelgod.LAYER_LOCATION, Modelgod::createBodyLayer);
      event.registerLayerDefinition(Modelthe_dimensional_god.LAYER_LOCATION, Modelthe_dimensional_god::createBodyLayer);
      event.registerLayerDefinition(Modelgiant.LAYER_LOCATION, Modelgiant::createBodyLayer);
      event.registerLayerDefinition(Modelsupergiantslime.LAYER_LOCATION, Modelsupergiantslime::createBodyLayer);
      event.registerLayerDefinition(Modelgargantuan_silverfish.LAYER_LOCATION, Modelgargantuan_silverfish::createBodyLayer);
      event.registerLayerDefinition(Modeltremendous_zombie.LAYER_LOCATION, Modeltremendous_zombie::createBodyLayer);
      event.registerLayerDefinition(Modeltheordinal.LAYER_LOCATION, Modeltheordinal::createBodyLayer);
      event.registerLayerDefinition(Modelnether_god.LAYER_LOCATION, Modelnether_god::createBodyLayer);
      event.registerLayerDefinition(Modelsea_king.LAYER_LOCATION, Modelsea_king::createBodyLayer);
      event.registerLayerDefinition(Modelthe_paradox.LAYER_LOCATION, Modelthe_paradox::createBodyLayer);
      event.registerLayerDefinition(ModelsupergiantWither.LAYER_LOCATION, ModelsupergiantWither::createBodyLayer);
      event.registerLayerDefinition(Modelspiderqueen.LAYER_LOCATION, Modelspiderqueen::createBodyLayer);
      event.registerLayerDefinition(Modelbiggestslime.LAYER_LOCATION, Modelbiggestslime::createBodyLayer);
      event.registerLayerDefinition(Modelnigh_omnipotent_core.LAYER_LOCATION, Modelnigh_omnipotent_core::createBodyLayer);
      event.registerLayerDefinition(Modelthe_beast_one.LAYER_LOCATION, Modelthe_beast_one::createBodyLayer);
      event.registerLayerDefinition(Modelsuper_blaze.LAYER_LOCATION, Modelsuper_blaze::createBodyLayer);
      event.registerLayerDefinition(Modelgiantslime.LAYER_LOCATION, Modelgiantslime::createBodyLayer);
      event.registerLayerDefinition(ModelTheDimensionalPortal.LAYER_LOCATION, ModelTheDimensionalPortal::createBodyLayer);
      event.registerLayerDefinition(Modelthedestroyer.LAYER_LOCATION, Modelthedestroyer::createBodyLayer);
      event.registerLayerDefinition(Modelelemental_god.LAYER_LOCATION, Modelelemental_god::createBodyLayer);
      event.registerLayerDefinition(Modelhuge_endermite.LAYER_LOCATION, Modelhuge_endermite::createBodyLayer);
      event.registerLayerDefinition(Modelbig_player.LAYER_LOCATION, Modelbig_player::createBodyLayer);
      event.registerLayerDefinition(Modelthe_box_entity.LAYER_LOCATION, Modelthe_box_entity::createBodyLayer);
      event.registerLayerDefinition(Modelthe_beast_three.LAYER_LOCATION, Modelthe_beast_three::createBodyLayer);
      event.registerLayerDefinition(Modelworld_ender.LAYER_LOCATION, Modelworld_ender::createBodyLayer);
      event.registerLayerDefinition(Modelcreator.LAYER_LOCATION, Modelcreator::createBodyLayer);
      event.registerLayerDefinition(Modelgiant_asteroid.LAYER_LOCATION, Modelgiant_asteroid::createBodyLayer);
      event.registerLayerDefinition(Modelgiant_enderman.LAYER_LOCATION, Modelgiant_enderman::createBodyLayer);
      event.registerLayerDefinition(Modelnigh_omnipotent_blackhole.LAYER_LOCATION, Modelnigh_omnipotent_blackhole::createBodyLayer);
      event.registerLayerDefinition(Modelfinaldragon.LAYER_LOCATION, Modelfinaldragon::createBodyLayer);
      event.registerLayerDefinition(Modelstorm_creeper.LAYER_LOCATION, Modelstorm_creeper::createBodyLayer);
      event.registerLayerDefinition(Modelprettygiantslime.LAYER_LOCATION, Modelprettygiantslime::createBodyLayer);
      event.registerLayerDefinition(ModelDyingOmnipotent.LAYER_LOCATION, ModelDyingOmnipotent::createBodyLayer);
      event.registerLayerDefinition(Modelsupergiant_asteroid.LAYER_LOCATION, Modelsupergiant_asteroid::createBodyLayer);
      event.registerLayerDefinition(ModelgiantWither.LAYER_LOCATION, ModelgiantWither::createBodyLayer);
      event.registerLayerDefinition(Modelwitherzilla.LAYER_LOCATION, Modelwitherzilla::createBodyLayer);
      event.registerLayerDefinition(Modelirongolem.LAYER_LOCATION, Modelirongolem::createBodyLayer);
      event.registerLayerDefinition(Modelgiantguardian.LAYER_LOCATION, Modelgiantguardian::createBodyLayer);
      event.registerLayerDefinition(Modelhellish_blaze.LAYER_LOCATION, Modelhellish_blaze::createBodyLayer);
      event.registerLayerDefinition(Modeltranscendent_god.LAYER_LOCATION, Modeltranscendent_god::createBodyLayer);
      event.registerLayerDefinition(Modelcustom_model.LAYER_LOCATION, Modelcustom_model::createBodyLayer);
      event.registerLayerDefinition(Modelskygoddragon.LAYER_LOCATION, Modelskygoddragon::createBodyLayer);
      event.registerLayerDefinition(Modelsupergiant.LAYER_LOCATION, Modelsupergiant::createBodyLayer);
      event.registerLayerDefinition(Modelsuperbigslime.LAYER_LOCATION, Modelsuperbigslime::createBodyLayer);
      event.registerLayerDefinition(Modelthe_beast_two.LAYER_LOCATION, Modelthe_beast_two::createBodyLayer);
      event.registerLayerDefinition(Modelminiverse.LAYER_LOCATION, Modelminiverse::createBodyLayer);
      event.registerLayerDefinition(Modelhuman.LAYER_LOCATION, Modelhuman::createBodyLayer);
      event.registerLayerDefinition(Modelomegagolem.LAYER_LOCATION, Modelomegagolem::createBodyLayer);
      event.registerLayerDefinition(Modelgiant_dragon.LAYER_LOCATION, Modelgiant_dragon::createBodyLayer);
   }
}
