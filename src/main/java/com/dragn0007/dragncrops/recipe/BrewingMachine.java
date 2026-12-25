package com.dragn0007.dragncrops.recipe;

import com.dragn0007.dragncrops.blocks.custom.entity.DistillerBlockEntity;
import com.dragn0007.dragncrops.blocks.custom.entity.PotBlockEntity;
import com.dragn0007.dragncrops.blocks.custom.entity.TeapotBlockEntity;
import com.dragn0007.dragncrops.blocks.custom.entity.WineBarrelBlockEntity;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

import java.util.List;

public enum BrewingMachine {
    TEAPOT("teapot", 400, true,false, List.of(
            new Slot("leaf", TeapotBlockEntity.LEAF_SLOT),
            new Slot("add_in", TeapotBlockEntity.ADD_IN_SLOT))),
    POT("pot", 400, true,true, List.of(
            new Slot("left", PotBlockEntity.INGREDIENT_SLOT_LEFT),
            new Slot("right", PotBlockEntity.INGREDIENT_SLOT_RIGHT),
            new Slot("liquid", PotBlockEntity.LIQUID_SLOT))),
    DISTILLER("distiller", 12000, false,false, List.of(
            new Slot("add_in", DistillerBlockEntity.ADD_IN_SLOT),
            new Slot("mash", DistillerBlockEntity.MASH_SLOT),
            new Slot("liquid", DistillerBlockEntity.LIQUID_SLOT))),
    WINE_BARREL("wine_barrel", 12000, false,false, List.of(
            new Slot("add_in", WineBarrelBlockEntity.ADD_IN_SLOT),
            new Slot("grapes", WineBarrelBlockEntity.GRAPE_SLOT),
            new Slot("grain", WineBarrelBlockEntity.GRAIN_SLOT),
            new Slot("liquid", WineBarrelBlockEntity.LIQUID_SLOT)));


    public record Slot(String name, int index) {}

    private final String id;
    private final int defaultBrewTime;
    private final boolean needsHeat;
    private final boolean firstTwoSwappable;
    private final List<Slot> slots;

    BrewingMachine(String id, int defaultBrewTime, boolean needsHeat, boolean firstTwoSwappable, List<Slot> slots) {
        this.id = id;
        this.defaultBrewTime = defaultBrewTime;
        this.needsHeat = needsHeat;
        this.firstTwoSwappable = firstTwoSwappable;
        this.slots = slots;
    }

    public String id() { return id; }
    public int defaultBrewTime() { return defaultBrewTime; }
    public boolean needsHeat() { return needsHeat; }
    public boolean firstTwoSwappable() { return firstTwoSwappable; }
    public List<Slot> slots() { return slots; }

    public boolean hasSlot(String name) {
        return slots.stream().anyMatch(slot -> slot.name().equals(name));
    }

    public RecipeType<BrewingRecipe> type() {
        return CORecipes.BREWING_TYPES.get(this).get();
    }

    public RecipeSerializer<BrewingRecipe> serializer() {
        return CORecipes.BREWING_SERIALIZERS.get(this).get();
    }
}
