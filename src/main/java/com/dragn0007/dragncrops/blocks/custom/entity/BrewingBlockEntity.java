package com.dragn0007.dragncrops.blocks.custom.entity;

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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public abstract class BrewingBlockEntity extends BaseContainerBlockEntity implements WorldlyContainer {
    private final BrewingMachine machine;
    private final int outputSlot;
    private final int liquidSlot; // -1 for machines that don't have a liquid spot (ex. teapot)
    private final int[] ingredientSlots;
    private final int[] sideSlots;
    private final int[] bottomSlots;
    private NonNullList<ItemStack> items;

    private int brewTime;
    private int brewTimeTotal;

    @Nullable
    private ItemStack brewingCurrently;

    protected final ContainerData dataAccess = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> brewTime;
                case 1 -> brewTimeTotal;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> brewTime = value;
                case 1 -> brewTimeTotal = value;
            }
        }

        @Override
        public int getCount() {
            return 2;
        }
    };

    protected BrewingBlockEntity(BlockEntityType<?> type, BlockPos blockPos, BlockState blockState,
                                 BrewingMachine machine, int slotCount, int outputSlot) {
        super(type, blockPos, blockState);
        this.machine = machine;
        this.outputSlot = outputSlot;
        this.items = NonNullList.withSize(slotCount, ItemStack.EMPTY);

        this.liquidSlot = machine.slots().stream()
                .filter(slot -> slot.name().equals("liquid"))
                .mapToInt(BrewingMachine.Slot::index)
                .findFirst().orElse(-1);
        this.ingredientSlots = machine.slots().stream()
                .filter(slot -> !slot.name().equals("liquid"))
                .mapToInt(BrewingMachine.Slot::index)
                .toArray();
        this.sideSlots = liquidSlot >= 0 ? new int[]{liquidSlot} : ingredientSlots;
        this.bottomSlots = liquidSlot >= 0 ? new int[]{outputSlot, liquidSlot} : new int[]{outputSlot};
    }

    // -- brewing --

    public static void serverTick(Level level, BlockPos pos, BlockState state, BrewingBlockEntity entity) {
        entity.tick(level);
    }

    private void tick(Level level) {
        if (machine.needsHeat() && !hasHeatSource(level, worldPosition)) {
            if (brewTime > 0 && brewTime < brewTimeTotal) {
                brewTime++;
            }
            return;
        }

        if (brewingCurrently != null && brewTime > 0) {
            brewTime--;
            if (brewTime == 0) {
                finishBrewing();
            }
        } else if (brewTime <= 0) {
            tryStartBrewing(level);
        }
    }

    private void tryStartBrewing(Level level) {
        Optional<BrewingRecipe> recipe = level.getRecipeManager().getRecipeFor(machine.type(), this, level);
        if (recipe.isEmpty()) {
            return;
        }

        ItemStack result = recipe.get().assemble(this, level.registryAccess());
        if (!hasRoomFor(result)) {
            return;
        }

        useUpIngredients();
        brewingCurrently = result;
        brewTime = recipe.get().getBrewTime();
        brewTimeTotal = brewTime;
        setChanged();
    }

    private void finishBrewing() {
        ItemStack output = getItem(outputSlot);
        if (output.isEmpty()) {
            setItem(outputSlot, brewingCurrently);
        } else {
            output.grow(brewingCurrently.getCount());
        }
        brewingCurrently = null;
        setChanged();
    }

    // output is empty or holds same drink (with room for more)
    private boolean hasRoomFor(ItemStack result) {
        ItemStack output = getItem(outputSlot);
        if (output.isEmpty()) {
            return true;
        }
        return ItemStack.isSameItemSameTags(output, result)
                && output.getCount() + result.getCount() <= output.getMaxStackSize();
    }

    // use up ingredients, leave liquid container behind
    private void useUpIngredients() {
        for (BrewingMachine.Slot slot : machine.slots()) {
            ItemStack stack = getItem(slot.index());
            if (stack.isEmpty()) {
                continue;
            }

            if (slot.name().equals("liquid")) {
                ItemStack container = emptyContainerOf(stack);
                stack.shrink(1);
                if (stack.isEmpty()) {
                    setItem(slot.index(), container);
                }
            } else {
                stack.shrink(1);
            }
        }
    }

    // heating block 1-2 blocks below, or lit furnace directly below
    public static boolean hasHeatSource(Level level, BlockPos pos) {
        BlockState directlyBelow = level.getBlockState(pos.below());
        BlockState twoBelow = level.getBlockState(pos.below(2));
        return directlyBelow.is(COTags.Blocks.HEATING_BLOCKS)
                || twoBelow.is(COTags.Blocks.HEATING_BLOCKS)
                || (directlyBelow.getBlock() instanceof AbstractFurnaceBlock
                    && directlyBelow.getValue(BlockStateProperties.LIT));
    }

    // only allow actual water
    public static boolean isWater(ItemStack stack) {
        if (!stack.is(COTags.Items.WATER)) {
            return false;
        }
        return !stack.is(Items.POTION) || PotionUtils.getPotion(stack) == Potions.WATER;
    }

    // return correct empty container for liquid
    private static ItemStack emptyContainerOf(ItemStack liquid) {
        if (liquid.hasCraftingRemainingItem()) {
            return liquid.getCraftingRemainingItem();
        }
        if (liquid.is(Items.POTION)) {
            return new ItemStack(Items.GLASS_BOTTLE);
        }
        return ItemStack.EMPTY;
    }

    // -- container --

    @Override
    protected Component getDefaultName() {
        return Component.translatable("blockentities.dragncrops." + machine.id());
    }

    @Override
    public abstract boolean canPlaceItem(int slot, ItemStack stack);

    @Override
    public int getContainerSize() { return items.size(); }

    @Override
    public boolean isEmpty() {
        return items.stream().allMatch(ItemStack::isEmpty);
    }

    @Override
    public ItemStack getItem(int slot) {
        return slot >= 0 && slot < items.size() ? items.get(slot) : ItemStack.EMPTY;
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        return ContainerHelper.removeItem(items, slot, amount);
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(items, slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (slot >= 0 && slot < items.size()) {
            items.set(slot, stack);
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public void clearContent() { items.clear(); }

    // -- saving --

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        items = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, items);
        brewTime = tag.getShort("BrewTime");
        brewTimeTotal = tag.contains("BrewTimeTotal") ? tag.getShort("BrewTimeTotal") : machine.defaultBrewTime();
        brewingCurrently = tag.contains("BrewingCurrently") ? ItemStack.of(tag.getCompound("BrewingCurrently")) : null;
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putShort("BrewTime", (short) brewTime);
        tag.putShort("BrewTimeTotal", (short) brewTimeTotal);
        if (brewingCurrently != null) {
            tag.put("BrewingCurrently", brewingCurrently.save(new CompoundTag()));
        }
        ContainerHelper.saveAllItems(tag, items);
    }

    // -- automation ( hoppers / pipes ) --

    @Override public int[] getSlotsForFace(Direction side) {
        return switch (side) {
            case UP -> ingredientSlots;
            case DOWN -> bottomSlots;
            default -> sideSlots;
        };
    }

    @Override
    public boolean canPlaceItemThroughFace(int slot, ItemStack stack, @Nullable Direction side) {
        return side != Direction.DOWN && canPlaceItem(slot, stack);
    }

    @Override
    public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) {
        if (side != Direction.DOWN) {
            return false;
        }
        if (slot == outputSlot) {
            return true;
        }
        return slot == liquidSlot && !canPlaceItem(slot, stack);
    }

    private LazyOptional<? extends IItemHandler>[] sidedHandlers =
            SidedInvWrapper.create(this, Direction.UP, Direction.DOWN, Direction.NORTH);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable Direction side) {
        if (capability == ForgeCapabilities.ITEM_HANDLER && side != null && !remove) {
            return switch (side) {
                case UP -> sidedHandlers[0].cast();
                case DOWN -> sidedHandlers[1].cast();
                default -> sidedHandlers[2].cast();
            };
        }
        return super.getCapability(capability, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        for (LazyOptional<? extends IItemHandler> handler : sidedHandlers) {
            handler.invalidate();
        }
    }

    @Override
    public void reviveCaps() {
        super.reviveCaps();
        sidedHandlers = SidedInvWrapper.create(this, Direction.UP, Direction.DOWN, Direction.NORTH);
    }
}
