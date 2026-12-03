package net.mcreator.overpoweredbossesmod.world.features;

import net.minecraft.core.registries.Registries;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public class CosmicGuardIslandFeature extends Feature<NoneFeatureConfiguration> {
   private final Set<ResourceKey<Level>> generate_dimensions = Set.of(
      ResourceKey.create(Registries.DIMENSION, new ResourceLocation("the_strongest:cosmic_dimension"))
   );
   private StructureTemplate template = null;

   public CosmicGuardIslandFeature() {
      super(NoneFeatureConfiguration.CODEC);
   }

   @Override
   public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
      if (!this.generate_dimensions.contains(context.level().getLevel().dimension())) {
         return false;
      } else {
         if (this.template == null) {
            this.template = context.level().getLevel().getStructureManager().getOrCreate(new ResourceLocation("the_strongest", "cosmic_boss_lair"));
         }

         if (this.template == null) {
            return false;
         } else {
            boolean anyPlaced = false;
            if (context.random().nextInt(1000000) + 1 <= 50) {
               int count = context.random().nextInt(1) + 1;

               for (int a = 0; a < count; a++) {
                  int i = context.origin().getX() + context.random().nextInt(16);
                  int k = context.origin().getZ() + context.random().nextInt(16);
                  int j = context.level().getHeight(Types.OCEAN_FLOOR_WG, i, k);
                  j = Mth.nextInt(context.random(), 8 + context.level().getMinBuildHeight(), Math.max(j, 9 + context.level().getMinBuildHeight()));
                  BlockPos spawnTo = new BlockPos(i + 0, j + 0, k + 0);
                  if (this.template
                     .placeInWorld(
                        context.level(),
                        spawnTo,
                        spawnTo,
                        new StructurePlaceSettings()
                           .setMirror(Mirror.values()[context.random().nextInt(2)])
                           .setRotation(Rotation.values()[context.random().nextInt(3)])
                           .setRandom(context.random())
                           .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK)
                           .setIgnoreEntities(false),
                        context.random(),
                        2
                     )) {
                     anyPlaced = true;
                  }
               }
            }

            return anyPlaced;
         }
      }
   }
}
