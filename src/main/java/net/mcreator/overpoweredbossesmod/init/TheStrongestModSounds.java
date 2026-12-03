package net.mcreator.overpoweredbossesmod.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TheStrongestModSounds {
   public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, "the_strongest");
   public static final RegistryObject<SoundEvent> SEAKING_AMBIENT = som("seaking_ambient");
   public static final RegistryObject<SoundEvent> SEA_KING_HURT = som("sea_king_hurt");
   public static final RegistryObject<SoundEvent> SEA_KING_DEATH = som("sea_king_death");
   public static final RegistryObject<SoundEvent> CELESTIAL = som("celestial");

   private static RegistryObject<SoundEvent> som(String nome) {
      return REGISTRY.register(nome, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("the_strongest", nome)));
   }
}
