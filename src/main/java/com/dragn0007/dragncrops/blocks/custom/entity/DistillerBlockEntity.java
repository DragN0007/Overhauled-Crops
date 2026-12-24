package com.dragn0007.dragncrops.blocks.custom.entity;

import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.common.gui.DistillerMenu;
import com.dragn0007.dragncrops.datagen.compat.BrewingRecipeBuilder;
import com.dragn0007.dragncrops.items.COItems;
import com.dragn0007.dragncrops.recipe.BrewingMachine;
import com.dragn0007.dragncrops.recipe.BrewingRecipe;
import com.dragn0007.dragncrops.util.COTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.util.Optional;

public class DistillerBlockEntity extends BaseContainerBlockEntity implements WorldlyContainer {
   public NonNullList<ItemStack> items = NonNullList.withSize(4, ItemStack.EMPTY);
   int brewTime;
   int brewTimeTotal;
   public static final int ADD_IN_SLOT = 0;
   public static final int MASH_SLOT = 1;
   public static final int OUTPUT_SLOT = 2;
   public static final int LIQUID_SLOT = 3;
   public ItemStack brewingCurrently = null;

   private LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();

   protected final ContainerData dataAccess = new ContainerData() {
     public int get(int index) {
        return switch (index) {
           case 0 -> DistillerBlockEntity.this.brewTime;
           case 1 -> DistillerBlockEntity.this.brewTimeTotal;
           default -> 0;
        };
     }

     public void set(int index, int value) {
        switch (index) {
           case 0 -> DistillerBlockEntity.this.brewTime = value;
           case 1 -> DistillerBlockEntity.this.brewTimeTotal = value;
        }
     }

     public int getCount() {
        return  2;
     }
   };

   public DistillerBlockEntity(BlockPos pos, BlockState state) {
      super(COBlockEntities.DISTILLER.get(), pos, state);
   }

   protected Component getDefaultName() {
      return Component.translatable("blockentities.dragncrops.distiller");
   }

   public int getContainerSize() {
      return this.items.size();
   }

   public boolean isEmpty() {
      for(ItemStack itemstack : this.items) {
         if (!itemstack.isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public static void serverTick(Level level, BlockPos pos, BlockState state, DistillerBlockEntity entity) {
      ItemStack addInSlotItem = entity.getItem(ADD_IN_SLOT);
      ItemStack grainSlotItem = entity.getItem(MASH_SLOT);
      ItemStack outputSlotItem = entity.getItem(OUTPUT_SLOT);
      ItemStack liquidSlotItem = entity.getItem(LIQUID_SLOT);
      ItemStack potentialOutput = null;

      if (entity.brewingCurrently != null && entity.brewTime > 0) {
         --entity.brewTime;
         if (entity.brewTime == 0) {
            if (outputSlotItem.isEmpty()) {
               entity.setItem(OUTPUT_SLOT, entity.brewingCurrently);
            } else {
               outputSlotItem.grow(1);
            }
            entity.brewingCurrently = null;
            setChanged(level, pos, state);
         }
      } else if (entity.brewTime <= 0) {
         Optional<BrewingRecipe> recipe = level.getRecipeManager()
                 .getRecipeFor(BrewingMachine.DISTILLER.type(), entity, level);
         if (recipe.isEmpty()) {
            return;
         }
         potentialOutput = recipe.get().assemble(entity, level.registryAccess());

         if ((!outputSlotItem.isEmpty() && !ItemStack.isSameItemSameTags(potentialOutput, outputSlotItem)) || (outputSlotItem.getCount() >= outputSlotItem.getMaxStackSize())) {
            return;
         }

         entity.brewingCurrently = potentialOutput;

         if (!addInSlotItem.isEmpty()) {
            addInSlotItem.shrink(1);
         }
         grainSlotItem.shrink(1);
         ItemStack remainder = emptyContainerOf(liquidSlotItem);
         liquidSlotItem.shrink(1);
         if (liquidSlotItem.isEmpty()) {
            entity.setItem(LIQUID_SLOT, remainder);
         }
         entity.brewTime = recipe.get().getBrewTime();
         entity.brewTimeTotal = entity.brewTime;
         setChanged(level, pos, state);
      }
   }

   private static ItemStack emptyContainerOf(ItemStack liquid) {
      if (liquid.hasCraftingRemainingItem()) {
         return liquid.getCraftingRemainingItem();
      }
      if (liquid.is(Items.POTION)) {
         return new ItemStack(Items.GLASS_BOTTLE);
      }
      return ItemStack.EMPTY;
   }

   public static boolean isWater(ItemStack stack) {
      if (!stack.is(COTags.Items.WATER)) {
         return false;
      }
      return !stack.is(Items.POTION) || PotionUtils.getPotion(stack) == Potions.WATER;
   }

   public final ItemStackHandler itemHandler = new ItemStackHandler(3) {
      @Override
      protected void onContentsChanged(int slot) {
         setChanged();
         if(!level.isClientSide()) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 2);
         }
      }

      @Override
      public boolean isItemValid(int slot, @NotNull ItemStack stack) {
         return switch (slot) {
            case ADD_IN_SLOT -> stack.is(COTags.Items.BREWING_ADD_INS);
            case MASH_SLOT -> stack.is(COItems.MASH.get());
            case OUTPUT_SLOT -> false;
            case LIQUID_SLOT -> isWater(stack);
            default -> super.isItemValid(slot, stack);
         };
      }
   };

   @Nullable
   @Override
   public AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
      return new DistillerMenu(pContainerId, pPlayerInventory, this, dataAccess);
   }

   public void load(CompoundTag tag) {
      super.load(tag);
      this.items = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
      ContainerHelper.loadAllItems(tag, this.items);
      this.brewTime = tag.getShort("BrewTime");
      this.brewTimeTotal = tag.contains("BrewTimeTotal") ? tag.getShort("BrewTimeTotal") : BrewingMachine.DISTILLER.defaultBrewTime();

      if (tag.contains("BrewingCurrently")) {
         CompoundTag compoundTag = (CompoundTag) tag.get("BrewingCurrently");
         this.brewingCurrently = ItemStack.of(compoundTag);
      }
   }

   protected void saveAdditional(CompoundTag tag) {
      super.saveAdditional(tag);
      tag.putShort("BrewTime", (short) this.brewTime);
      tag.putShort("BrewTimeTotal", (short) this.brewTimeTotal);
      if (brewingCurrently != null) {
         CompoundTag compoundTag = new CompoundTag();
         this.brewingCurrently.save(compoundTag);
         tag.put("BrewingCurrently", compoundTag);
      }
      ContainerHelper.saveAllItems(tag, this.items);
   }

   public ItemStack getItem(int i) {
      return i >= 0 && i < this.items.size() ? this.items.get(i) : ItemStack.EMPTY;
   }

   public ItemStack removeItem(int i, int dunno) {
      return ContainerHelper.removeItem(this.items, i, dunno);
   }

   public ItemStack removeItemNoUpdate(int i) {
      return ContainerHelper.takeItem(this.items, i);
   }

   public void setItem(int p_58993_, ItemStack p_58994_) {
      if (p_58993_ >= 0 && p_58993_ < this.items.size()) {
         this.items.set(p_58993_, p_58994_);
      }

   }

   public boolean stillValid(Player player) {
      return Container.stillValidBlockEntity(this, player);
   }

   public void clearContent() {
      this.items.clear();
   }

   protected AbstractContainerMenu createMenu(int p_58990_, Inventory p_58991_) {
      return new DistillerMenu(p_58990_, p_58991_, this, this.dataAccess);
   }

   net.minecraftforge.common.util.LazyOptional<? extends net.minecraftforge.items.IItemHandler>[] handlers =
           net.minecraftforge.items.wrapper.SidedInvWrapper.create(this, Direction.UP, Direction.DOWN, Direction.NORTH);

   @Override
   public <T> net.minecraftforge.common.util.LazyOptional<T> getCapability(net.minecraftforge.common.capabilities.Capability<T> capability, @Nullable Direction facing) {
      if (capability == net.minecraftforge.common.capabilities.ForgeCapabilities.ITEM_HANDLER && facing != null && !this.remove) {
          return switch (facing) {
              case UP -> handlers[0].cast();
              case DOWN -> handlers[1].cast();
              default -> handlers[2].cast();
          };
      }
      return super.getCapability(capability, facing);
   }

   @Override
   public void invalidateCaps() {
      super.invalidateCaps();
      for (int x = 0; x < handlers.length; x++)
        handlers[x].invalidate();
   }

   @Override
   public void reviveCaps() {
      super.reviveCaps();
      this.handlers = net.minecraftforge.items.wrapper.SidedInvWrapper.create(this, Direction.UP, Direction.DOWN, Direction.NORTH);
   }

   @Override
   public int[] getSlotsForFace(Direction p_19238_) {
      return new int[0];
   }

   @Override
   public boolean canPlaceItemThroughFace(int p_19235_, ItemStack p_19236_, @org.jetbrains.annotations.Nullable Direction p_19237_) {
      return false;
   }

   @Override
   public boolean canTakeItemThroughFace(int p_19239_, ItemStack p_19240_, Direction p_19241_) {
      return false;
   }
}