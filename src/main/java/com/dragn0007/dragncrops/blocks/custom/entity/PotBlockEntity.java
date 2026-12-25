package com.dragn0007.dragncrops.blocks.custom.entity;


import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.common.gui.PotMenu;
import com.dragn0007.dragncrops.items.COItems;
import com.dragn0007.dragncrops.recipe.BrewingMachine;
import com.dragn0007.dragncrops.util.COTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;

public class PotBlockEntity extends BrewingBlockEntity {
   public static final int INGREDIENT_SLOT_LEFT = 0;
   public static final int INGREDIENT_SLOT_RIGHT = 1;
   public static final int OUTPUT_SLOT = 2;
   public static final int LIQUID_SLOT = 3;

   public PotBlockEntity(BlockPos pos, BlockState state) {
      super(COBlockEntities.POT.get(), pos, state, BrewingMachine.POT, 4, OUTPUT_SLOT);
   }

   public static boolean accepts(int slot, ItemStack stack) {
      return switch (slot) {
         case INGREDIENT_SLOT_LEFT, INGREDIENT_SLOT_RIGHT ->
                 stack.is(COTags.Items.VEGETABLES)
                         || stack.is(COTags.Items.RAW_MEATS)
                         || stack.is(COTags.Items.RICE)
                         || stack.is(COTags.Items.EGG)
                         || stack.is(COTags.Items.MILK)
                         || stack.is(COTags.Items.MUSHROOMS)
                         || stack.is(COTags.Items.HERBS);
         case LIQUID_SLOT ->
                 stack.is(COItems.STOCK.get())
                         || stack.is(Items.BOWL)
                         || stack.is(COTags.Items.MILK);
         default -> false; // output slot
      };
   }

   @Override
   public boolean canPlaceItem(int slot, ItemStack stack) {
      return accepts(slot, stack);
   }

   @Override
   protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
      return new PotMenu(containerId, inventory, this, dataAccess);
   }
}