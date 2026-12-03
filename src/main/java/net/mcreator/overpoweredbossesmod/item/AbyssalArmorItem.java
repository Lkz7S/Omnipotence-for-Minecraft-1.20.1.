package net.mcreator.overpoweredbossesmod.item;

import net.minecraft.sounds.SoundEvents;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;

public abstract class AbyssalArmorItem extends ArmorItem {
   public AbyssalArmorItem(ArmorItem.Type type, Properties properties) {
      super(new ArmorMaterial() {
         @Override
         public int getDurabilityForType(ArmorItem.Type type) {
            return new int[]{13, 15, 16, 11}[type.getSlot().getIndex()] * 1024;
         }

         @Override
         public int getDefenseForType(ArmorItem.Type type) {
            return new int[]{1024, 1024, 1024, 1024}[type.getSlot().getIndex()];
         }

         @Override
         public int getEnchantmentValue() {
            return 100;
         }

         @Override
         public SoundEvent getEquipSound() {
            return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.end_portal.spawn"));
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.ABYSSAL.get())});
         }

         @Override
         public String getName() {
            return "abyssal_armor";
         }

         @Override
         public float getToughness() {
            return 5.0F;
         }

         @Override
         public float getKnockbackResistance() {
            return 2.5F;
         }
      }, type, properties);
   }

   public static class Boots extends AbyssalArmorItem {
      public Boots() {
         super(ArmorItem.Type.BOOTS, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/new_abyssal_layer_1.png";
      }
   }

   public static class Chestplate extends AbyssalArmorItem {
      public Chestplate() {
         super(ArmorItem.Type.CHESTPLATE, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/new_abyssal_layer_1.png";
      }
   }

   public static class Helmet extends AbyssalArmorItem {
      public Helmet() {
         super(ArmorItem.Type.HELMET, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/new_abyssal_layer_1.png";
      }
   }

   public static class Leggings extends AbyssalArmorItem {
      public Leggings() {
         super(ArmorItem.Type.LEGGINGS, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/new_abyssal_layer_2.png";
      }
   }
}
