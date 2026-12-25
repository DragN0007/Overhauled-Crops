package com.dragn0007.dragncrops.common.gui;

import com.dragn0007.dragncrops.blocks.custom.entity.TeapotBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class TeapotMenu extends BrewingMenu {

    public TeapotMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId, inventory, new SimpleContainer(3), new SimpleContainerData(2));
    }

    public TeapotMenu(int containerId, Inventory inventory, Container container, ContainerData data) {
        super(COMenuTypes.TEAPOT_MENU.get(), containerId, container, data, TeapotBlockEntity::accepts);
        addMachineSlot(TeapotBlockEntity.LEAF_SLOT, 79, 17);
        addMachineSlot(TeapotBlockEntity.OUTPUT_SLOT, 79, 58);
        addMachineSlot(TeapotBlockEntity.ADD_IN_SLOT, 17, 17);
        addPlayerInventory(inventory);
    }
}