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

public abstract class IcyArmorItem extends ArmorItem {
   public IcyArmorItem(ArmorItem.Type type, Properties properties) {
      super(new ArmorMaterial() {
         @Override
         public int getDurabilityForType(ArmorItem.Type type) {
            return new int[]{13, 15, 16, 11}[type.getSlot().getIndex()] * 45;
         }

         @Override
         public int getDefenseForType(ArmorItem.Type type) {
            return new int[]{6, 18, 15, 6}[type.getSlot().getIndex()];
         }

         @Override
         public int getEnchantmentValue() {
            return 27;
         }

         @Override
         public SoundEvent getEquipSound() {
            return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(""));
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.ULTRA_ICE.get())});
         }

         @Override
         public String getName() {
            return "icy_armor";
         }

         @Override
         public float getToughness() {
            return 0.0F;
         }

         @Override
         public float getKnockbackResistance() {
            return 0.0F;
         }
      }, type, properties);
   }

   public static class Boots extends IcyArmorItem {
      public Boots() {
         super(ArmorItem.Type.BOOTS, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/icy_layer_1.png";
      }
   }

   public static class Chestplate extends IcyArmorItem {
      public Chestplate() {
         super(ArmorItem.Type.CHESTPLATE, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/icy_layer_1.png";
      }
   }

   public static class Helmet extends IcyArmorItem {
      public Helmet() {
         super(ArmorItem.Type.HELMET, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/icy_layer_1.png";
      }
   }

   public static class Leggings extends IcyArmorItem {
      public Leggings() {
         super(ArmorItem.Type.LEGGINGS, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/icy_layer_2.png";
      }
   }
}
