package com.dragn0007.dragncrops.common.gui;

import com.dragn0007.dragncrops.blocks.custom.entity.PotBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;

public class PotMenu extends BrewingMenu {

    public PotMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId, inventory, new SimpleContainer(4), new SimpleContainerData(2));
    }

    public PotMenu(int containerId, Inventory inventory, Container container, ContainerData data) {
        super(COMenuTypes.POT_MENU.get(), containerId, container, data, PotBlockEntity::accepts);
        addMachineSlot(PotBlockEntity.INGREDIENT_SLOT_LEFT, 56, 24);
        addMachineSlot(PotBlockEntity.INGREDIENT_SLOT_RIGHT, 102, 24);
        addMachineSlot(PotBlockEntity.OUTPUT_SLOT, 79, 58);
        addMachineSlot(PotBlockEntity.LIQUID_SLOT, 17, 17);
        addPlayerInventory(inventory);
    }
}