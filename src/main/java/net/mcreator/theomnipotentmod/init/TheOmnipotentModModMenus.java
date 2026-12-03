package net.mcreator.theomnipotentmod.init;

import net.mcreator.theomnipotentmod.world.inventory.PiqueKakGuiMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class TheOmnipotentModModMenus {
    public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, "the_omnipotent_mod");
    public static final RegistryObject<MenuType<PiqueKakGuiMenu>> PIQUE_KAK_GUI = REGISTRY.register("pique_kak_gui",
            () -> IForgeMenuType.create(PiqueKakGuiMenu::new));
}
