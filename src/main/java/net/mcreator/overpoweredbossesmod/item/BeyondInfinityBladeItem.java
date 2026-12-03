package net.mcreator.overpoweredbossesmod.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableMultimap.Builder;
import java.util.List;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTabs;
import net.mcreator.overpoweredbossesmod.procedures.BeyondInfinityBladeHitEntityProcedure;
import net.mcreator.overpoweredbossesmod.procedures.BeyondInfinityBladeTickProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class BeyondInfinityBladeItem extends Item {
   public BeyondInfinityBladeItem() {
      super(new Properties().durability(0).fireResistant());
   }

   @Override
   public float getDestroySpeed(ItemStack itemstack, BlockState blockstate) {
      return List.of().contains(blockstate.getBlock()) ? 4.0F : 1.0F;
   }

   @Override
   public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
      itemstack.hurtAndBreak(1, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
      return true;
   }

   @Override
   public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      itemstack.hurtAndBreak(2, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
      BeyondInfinityBladeHitEntityProcedure.execute(entity.level(), entity);
      return true;
   }

   @Override
   public int getEnchantmentValue() {
      return 128000;
   }

   @Override
   public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot equipmentSlot) {
      if (equipmentSlot == EquipmentSlot.MAINHAND) {
         Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
         builder.putAll(super.getDefaultAttributeModifiers(equipmentSlot));
         builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", 127998.0, Operation.ADDITION));
         builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", -2.0, Operation.ADDITION));
         return builder.build();
      } else {
         return super.getDefaultAttributeModifiers(equipmentSlot);
      }
   }

   @Override
   public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, world, list, flag);
      list.add(Component.literal("+1e100 omnipotent damage"));
      list.add(Component.literal("+Despawns any entity other than Omnipotent God and Transcendent Soul"));
      list.add(Component.literal("+Strength 10000"));
      list.add(Component.literal("+Ω Damage to all non-omnipotent beings"));
      list.add(
         Component.literal(
            "Forged from the ends of worlds, the Boundless Blade transcends space. The Boundless Blade is made up of seven legendary universes, and the Boundless Blade has a soul of its own. This blade can one shot the World Ender, and even harm the Ancient Guardian. Just like the Omniversal Blade, the Boundless Blade was created by Fortissimus, the strongest mortal to ever live."
         )
      );
   }

   @Override
   public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
      super.inventoryTick(itemstack, world, entity, slot, selected);
      if (selected) {
         BeyondInfinityBladeTickProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, itemstack);
      }
   }
}
