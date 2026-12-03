package net.mcreator.overpoweredbossesmod.item;

import net.minecraft.sounds.SoundEvents;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.procedures.GodlyArmorBodyTickEventProcedure;
import net.mcreator.overpoweredbossesmod.procedures.GodlyArmorBootsTickEventProcedure;
import net.mcreator.overpoweredbossesmod.procedures.GodlyArmorHelmetTickEventProcedure;
import net.mcreator.overpoweredbossesmod.procedures.GodlyArmorLeggingsTickEventProcedure;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

public abstract class GodlyArmorItem extends ArmorItem {
   public GodlyArmorItem(ArmorItem.Type type, Properties properties) {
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
            return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.netherite_block.fall"));
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.GODLY.get())});
         }

         @Override
         public String getName() {
            return "godly_armor";
         }

         @Override
         public float getToughness() {
            return 10.0F;
         }

         @Override
         public float getKnockbackResistance() {
            return 5.0F;
         }
      }, type, properties);
   }

   public static class Boots extends GodlyArmorItem {
      public Boots() {
         super(ArmorItem.Type.BOOTS, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/godly_layer_1.png";
      }

      @Override
      public void onArmorTick(ItemStack itemstack, Level world, Player entity) {
         GodlyArmorBootsTickEventProcedure.execute(entity);
      }
   }

   public static class Chestplate extends GodlyArmorItem {
      public Chestplate() {
         super(ArmorItem.Type.CHESTPLATE, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/godly_layer_1.png";
      }

      @Override
      public void onArmorTick(ItemStack itemstack, Level world, Player entity) {
         GodlyArmorBodyTickEventProcedure.execute(entity);
      }
   }

   public static class Helmet extends GodlyArmorItem {
      public Helmet() {
         super(ArmorItem.Type.HELMET, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/godly_layer_1.png";
      }

      @Override
      public void onArmorTick(ItemStack itemstack, Level world, Player entity) {
         GodlyArmorHelmetTickEventProcedure.execute(entity);
      }
   }

   public static class Leggings extends GodlyArmorItem {
      public Leggings() {
         super(ArmorItem.Type.LEGGINGS, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/godly_layer_2.png";
      }

      @Override
      public void onArmorTick(ItemStack itemstack, Level world, Player entity) {
         GodlyArmorLeggingsTickEventProcedure.execute(entity);
      }
   }
}
