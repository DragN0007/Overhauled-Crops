package com.dragn0007.dragncrops.blocks.custom.entity;

import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.common.gui.TeapotMenu;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Optional;

public class TeapotBlockEntity extends BaseContainerBlockEntity implements WorldlyContainer {
   public NonNullList<ItemStack> items = NonNullList.withSize(3, ItemStack.EMPTY);
   int brewTime;
   int brewTimeTotal;
   public static final int LEAF_SLOT = 0;
   public static final int OUTPUT_SLOT = 1;
   public static final int ADD_IN_SLOT = 2;
   public ItemStack brewingCurrently = null;

   protected final ContainerData dataAccess = new ContainerData() {
      public int get(int index) {
         return switch (index) {
            case 0 -> TeapotBlockEntity.this.brewTime;
            case 1 -> TeapotBlockEntity.this.brewTimeTotal;
            default -> 0;
         };
      }

      public void set(int index, int value) {
         switch (index) {
            case 0 -> TeapotBlockEntity.this.brewTime = value;
            case 1 -> TeapotBlockEntity.this.brewTimeTotal = value;
         }
      }

      public int getCount() {
         return 2;
      }
   };

   public TeapotBlockEntity(BlockPos pos, BlockState state) {
      super(COBlockEntities.TEAPOT.get(), pos, state);
   }

   protected Component getDefaultName() {
      return Component.translatable("blockentities.dragncrops.teapot");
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

   public static void serverTick(Level level, BlockPos pos, BlockState state, TeapotBlockEntity entity) {
      if (!entity.hasBoilinSource(level, pos)) {
         if (entity.brewTime < entity.brewTimeTotal && entity.brewTime > 0) {
            ++entity.brewTime;
         }
         return;
      }

      ItemStack leafSlotItem = entity.getItem(LEAF_SLOT);
      ItemStack addInSlotItem = entity.getItem(ADD_IN_SLOT);
      ItemStack outputSlotItem = entity.getItem(OUTPUT_SLOT);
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
         // find teapot recipe that matches
          Optional<BrewingRecipe> recipe = level.getRecipeManager()
                  .getRecipeFor(BrewingMachine.TEAPOT.type(), entity, level);
          if (recipe.isEmpty()) {
             return;
          }
          potentialOutput = recipe.get().assemble(entity, level.registryAccess());

          if ((!outputSlotItem.isEmpty() && !ItemStack.isSameItemSameTags(potentialOutput, outputSlotItem)) || (outputSlotItem.getCount() >= outputSlotItem.getMaxStackSize())) {
             return;
          }

          entity.brewingCurrently = potentialOutput;

          leafSlotItem.shrink(1);
          if (!addInSlotItem.isEmpty()) {
             addInSlotItem.shrink(1);
          }
          entity.brewTime = recipe.get().getBrewTime();
          entity.brewTimeTotal = entity.brewTime;
          setChanged(level, pos, state);
      }
   }

   public boolean hasBoilinSource(Level level, BlockPos pos) {
      BlockState directBelow = level.getBlockState(pos.below());
      BlockState below = level.getBlockState(pos.below().below());
      return (directBelow.is(COTags.Blocks.HEATING_BLOCKS)) || (below.is(COTags.Blocks.HEATING_BLOCKS)) ||
               (directBelow.getBlock() instanceof AbstractFurnaceBlock && directBelow.getValue(BlockStateProperties.LIT));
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
            case LEAF_SLOT -> stack.is(COTags.Items.TEA_LEAVES);
            case OUTPUT_SLOT -> false;
            case ADD_IN_SLOT -> stack.is(COTags.Items.FRUITS);
            default -> super.isItemValid(slot, stack);
         };
      }
   };

   @Nullable
   @Override
   public AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
      return new TeapotMenu(pContainerId, pPlayerInventory, this, dataAccess);
   }

   public void load(CompoundTag tag) {
      super.load(tag);
      this.items = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
      ContainerHelper.loadAllItems(tag, this.items);
      this.brewTime = tag.getShort("BrewTime");
      this.brewTimeTotal = tag.contains("BrewTimeTotal") ? tag.getShort("BrewTimeTotal") : BrewingMachine.TEAPOT.defaultBrewTime();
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
      return new TeapotMenu(p_58990_, p_58991_, this, this.dataAccess);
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