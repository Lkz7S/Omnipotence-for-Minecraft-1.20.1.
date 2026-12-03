package net.mcreator.overpoweredbossesmod.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableMultimap.Builder;
import java.util.List;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTabs;
import net.mcreator.overpoweredbossesmod.procedures.CursedBladeOfShiBlockDestroyedWithToolProcedure;
import net.mcreator.overpoweredbossesmod.procedures.CursedBladeOfShiHitsLivingEntityProcedure;
import net.mcreator.overpoweredbossesmod.procedures.CursedBladeOfShiToolInHandTickProcedure;
import net.mcreator.overpoweredbossesmod.procedures.ParadeisosRightclickedOnBlockProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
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
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class CursedBladeOfShiItem extends Item {
   public CursedBladeOfShiItem() {
      super(new Properties().durability(0).fireResistant());
   }

   @Override
   public float getDestroySpeed(ItemStack itemstack, BlockState blockstate) {
      return List.of().contains(blockstate.getBlock()) ? 4.0F : 1.0F;
   }

   @Override
   public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
      itemstack.hurtAndBreak(1, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
      CursedBladeOfShiBlockDestroyedWithToolProcedure.execute(world, (double)pos.getX(), (double)pos.getY(), (double)pos.getZ(), entity);
      return true;
   }

   @Override
   public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      itemstack.hurtAndBreak(2, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
      CursedBladeOfShiHitsLivingEntityProcedure.execute(entity.level(), entity);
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
         builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", 96.0, Operation.ADDITION));
         return builder.build();
      } else {
         return super.getDefaultAttributeModifiers(equipmentSlot);
      }
   }

   @Override
   public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, world, list, flag);
      list.add(Component.literal("+1e10000000000 Omnipotent damage"));
      list.add(Component.literal("+Despawns any entity other than Omnipotent God and Transcendent Soul"));
      list.add(Component.literal("+Strength 1000000"));
      list.add(Component.literal("Instant kill any mob except Transcendent Soul"));
      list.add(Component.literal("Wither 5000 on any entity hit"));
      list.add(Component.literal("Poison 5000 on any entity hit"));
      list.add(Component.literal("+Ω Damage to all non-omnipotent beings"));
      list.add(
         Component.literal(
            "The cursed blade of Shi was originally created by Timui, in order to try and take down Fortissimum. The cursed Blade of Shi is cursed with Death itself, killing anything it hits. This blade is able to kill even the Omnipotent God, and can even save you in dangerous situations. How can it save you, you ask? This blade has a spirit of its own, and will become an offensive weapon with unimaginable power in your mainhand, but a defensive shield in your offhand. It will give you regeneration or extra hearts when you are low."
         )
      );
   }

   @Override
   public InteractionResult useOn(UseOnContext context) {
      super.useOn(context);
      ParadeisosRightclickedOnBlockProcedure.execute(
         context.getLevel(), (double)context.getClickedPos().getX(), (double)context.getClickedPos().getY(), (double)context.getClickedPos().getZ()
      );
      return InteractionResult.SUCCESS;
   }

   @Override
   public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
      super.inventoryTick(itemstack, world, entity, slot, selected);
      if (selected) {
         CursedBladeOfShiToolInHandTickProcedure.execute(world, entity, itemstack);
      }
   }
}
