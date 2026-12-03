package net.mcreator.overpoweredbossesmod.init;

import net.mcreator.overpoweredbossesmod.world.features.BedrockTowerFeature;
import net.mcreator.overpoweredbossesmod.world.features.CosmicGuardIslandFeature;
import net.mcreator.overpoweredbossesmod.world.features.GalacticGuardIslandFeature;
import net.mcreator.overpoweredbossesmod.world.features.ObsidianTowerFeature;
import net.mcreator.overpoweredbossesmod.world.features.SeaKingLairFeature;
import net.mcreator.overpoweredbossesmod.world.features.SpiderQueenCaveFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Na 1.20 onde cada estrutura aparece fica nos dados (worldgen/configured_feature, worldgen/placed_feature e
 * forge/biome_modifier). Os minérios usam o tipo "minecraft:ore" direto nos dados, sem classe própria.
 */
public class TheStrongestModFeatures {
   public static final DeferredRegister<Feature<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.FEATURES, "the_strongest");
   public static final RegistryObject<Feature<?>> OBSIDIAN_TOWER = REGISTRY.register("obsidian_tower", ObsidianTowerFeature::new);
   public static final RegistryObject<Feature<?>> BEDROCK_TOWER = REGISTRY.register("bedrock_tower", BedrockTowerFeature::new);
   public static final RegistryObject<Feature<?>> SEA_KING_LAIR = REGISTRY.register("sea_king_lair", SeaKingLairFeature::new);
   public static final RegistryObject<Feature<?>> SPIDER_QUEEN_CAVE = REGISTRY.register("spider_queen_cave", SpiderQueenCaveFeature::new);
   public static final RegistryObject<Feature<?>> GALACTIC_GUARD_ISLAND = REGISTRY.register("galactic_guard_island", GalacticGuardIslandFeature::new);
   public static final RegistryObject<Feature<?>> COSMIC_GUARD_ISLAND = REGISTRY.register("cosmic_guard_island", CosmicGuardIslandFeature::new);
}
