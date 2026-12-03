package net.mcreator.overpoweredbossesmod.init;

import net.mcreator.overpoweredbossesmod.block.AbyssalBlockBlock;
import net.mcreator.overpoweredbossesmod.block.AbyssalOreBlock;
import net.mcreator.overpoweredbossesmod.block.CosmicDimensionPortalBlock;
import net.mcreator.overpoweredbossesmod.block.DimensionalSealBlock;
import net.mcreator.overpoweredbossesmod.block.FlamingMysticLeavesBlock;
import net.mcreator.overpoweredbossesmod.block.FrozenMysticLeavesBlock;
import net.mcreator.overpoweredbossesmod.block.GodlyBlockBlock;
import net.mcreator.overpoweredbossesmod.block.GodlyOreBlock;
import net.mcreator.overpoweredbossesmod.block.MultiDimensionalMatterBlock;
import net.mcreator.overpoweredbossesmod.block.MysticLeavesOfDeathBlock;
import net.mcreator.overpoweredbossesmod.block.MysticLeavesOfLifeBlock;
import net.mcreator.overpoweredbossesmod.block.MythicalLogsBlock;
import net.mcreator.overpoweredbossesmod.block.OmegaBlockBlock;
import net.mcreator.overpoweredbossesmod.block.OmegaOreBlock;
import net.mcreator.overpoweredbossesmod.block.QuintessenceBlock;
import net.mcreator.overpoweredbossesmod.block.StarClusterBlock;
import net.mcreator.overpoweredbossesmod.block.TheAbyssPortalBlock;
import net.mcreator.overpoweredbossesmod.block.TheCelestialDimensionPortalBlock;
import net.mcreator.overpoweredbossesmod.block.TheFirstPortalBlock;
import net.mcreator.overpoweredbossesmod.block.TheGatewayPortalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TheStrongestModBlocks {
   public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, "the_strongest");
   public static final RegistryObject<Block> ABYSSAL_BLOCK = REGISTRY.register("abyssal_block", () -> new AbyssalBlockBlock());
   public static final RegistryObject<Block> GODLY_ORE = REGISTRY.register("godly_ore", () -> new GodlyOreBlock());
   public static final RegistryObject<Block> GODLY_BLOCK = REGISTRY.register("godly_block", () -> new GodlyBlockBlock());
   public static final RegistryObject<Block> DIMENSIONAL_SEAL = REGISTRY.register("dimensional_seal", () -> new DimensionalSealBlock());
   public static final RegistryObject<Block> THE_FIRST_PORTAL = REGISTRY.register("the_first_portal", () -> new TheFirstPortalBlock());
   public static final RegistryObject<Block> THE_ABYSS_PORTAL = REGISTRY.register("the_abyss_portal", () -> new TheAbyssPortalBlock());
   public static final RegistryObject<Block> THE_CELESTIAL_DIMENSION_PORTAL = REGISTRY.register(
      "the_celestial_dimension_portal", () -> new TheCelestialDimensionPortalBlock()
   );
   public static final RegistryObject<Block> THE_GATEWAY_PORTAL = REGISTRY.register("the_gateway_portal", () -> new TheGatewayPortalBlock());
   public static final RegistryObject<Block> COSMIC_DIMENSION_PORTAL = REGISTRY.register("cosmic_dimension_portal", () -> new CosmicDimensionPortalBlock());
   public static final RegistryObject<Block> OMEGA_ORE = REGISTRY.register("omega_ore", () -> new OmegaOreBlock());
   public static final RegistryObject<Block> OMEGA_BLOCK = REGISTRY.register("omega_block", () -> new OmegaBlockBlock());
   public static final RegistryObject<Block> ABYSSAL_ORE = REGISTRY.register("abyssal_ore", () -> new AbyssalOreBlock());
   public static final RegistryObject<Block> QUINTESSENCE = REGISTRY.register("quintessence", () -> new QuintessenceBlock());
   public static final RegistryObject<Block> MULTI_DIMENSIONAL_MATTER = REGISTRY.register("multi_dimensional_matter", () -> new MultiDimensionalMatterBlock());
   public static final RegistryObject<Block> MYSTIC_LEAVES_OF_LIFE = REGISTRY.register("mystic_leaves_of_life", () -> new MysticLeavesOfLifeBlock());
   public static final RegistryObject<Block> MYSTIC_LEAVES_OF_DEATH = REGISTRY.register("mystic_leaves_of_death", () -> new MysticLeavesOfDeathBlock());
   public static final RegistryObject<Block> FROZEN_MYSTIC_LEAVES = REGISTRY.register("frozen_mystic_leaves", () -> new FrozenMysticLeavesBlock());
   public static final RegistryObject<Block> FLAMING_MYSTIC_LEAVES = REGISTRY.register("flaming_mystic_leaves", () -> new FlamingMysticLeavesBlock());
   public static final RegistryObject<Block> MYTHICAL_LOGS = REGISTRY.register("mythical_logs", () -> new MythicalLogsBlock());
   public static final RegistryObject<Block> STAR_CLUSTER = REGISTRY.register("star_cluster", () -> new StarClusterBlock());

   @EventBusSubscriber(
      bus = Bus.MOD,
      value = {Dist.CLIENT}
   )
   public static class ClientSideHandler {
      @SubscribeEvent
      public static void clientSetup(FMLClientSetupEvent event) {
         TheFirstPortalBlock.registerRenderLayer();
         TheAbyssPortalBlock.registerRenderLayer();
         TheCelestialDimensionPortalBlock.registerRenderLayer();
         TheGatewayPortalBlock.registerRenderLayer();
         CosmicDimensionPortalBlock.registerRenderLayer();
         StarClusterBlock.registerRenderLayer();
      }
   }
}
