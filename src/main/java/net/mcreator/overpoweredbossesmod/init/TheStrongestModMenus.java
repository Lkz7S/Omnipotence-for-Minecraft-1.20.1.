package net.mcreator.overpoweredbossesmod.init;

import net.mcreator.overpoweredbossesmod.world.inventory.DimensionalSealGUIMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TheStrongestModMenus {
   public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, "the_strongest");
   public static final RegistryObject<MenuType<DimensionalSealGUIMenu>> DIMENSIONAL_SEAL_GUI = REGISTRY.register(
      "dimensional_seal_gui", () -> IForgeMenuType.create(DimensionalSealGUIMenu::new)
   );
}
