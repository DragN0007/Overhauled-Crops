package com.dragn0007.dragncrops.recipe;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BrewingRecipe implements Recipe<Container> {
    private final ResourceLocation id;
    private final BrewingMachine machine;
    private final Map<String, Ingredient> inputs; // slot name -> ingredient; slot listed must not be empty
    private final ItemStack result;
    private final int brewTime;

    public BrewingRecipe(ResourceLocation id, BrewingMachine machine, Map<String, Ingredient> inputs, ItemStack result, int brewTime) {
        this.id = id;
        this.machine = machine;
        this.inputs = inputs;
        this.result = result;
        this.brewTime = brewTime;
    }

    public BrewingMachine getMachine() { return machine; }
    public int getBrewTime() { return brewTime; }
    public ItemStack getResult() { return result.copy(); }

    // the ingredient for a slot, or Ingredient.EMPTY if the recipe needs that slot empty
    public Ingredient getInput(String slotName) {
        return inputs.getOrDefault(slotName, Ingredient.EMPTY);
    }

    // container = the machine's block entity
    @Override
    public boolean matches(Container container, Level level) {
        if (slotsMatch(container, false)) return true;
        return machine.firstTwoSwappable() && slotsMatch(container, true);
    }

    private boolean slotsMatch(Container container, boolean swapFirstTwo) {
        List<BrewingMachine.Slot> slots = machine.slots();
        for (int i = 0; i < slots.size(); i++) {
            int index = slots.get(i).index();
            if (swapFirstTwo && i < 2) {
                index = slots.get(1 - i).index();
            }
            Ingredient wanted = getInput(slots.get(i).name());
            ItemStack stack = container.getItem(index);
            boolean ok = wanted.isEmpty() ? stack.isEmpty() : wanted.test(stack);
            if (!ok) return false;
        }
        return true;
    }

    @Override
    public ItemStack assemble(Container container, RegistryAccess access) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess access) {
        return result.copy();
    }

    // machine's slot order, used by JEI's "uses" lookups
    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        for (BrewingMachine.Slot slot : machine.slots()) {
            list.add(getInput(slot.name()));
        }
        return list;
    }

    // keep recipes out of vanilla recipe book bc its a little bitch
    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public ResourceLocation getId() { return id; }

    @Override
    public RecipeSerializer<?> getSerializer() { return machine.serializer(); }

    @Override
    public RecipeType<?> getType() { return machine.type(); }

    public static class Serializer implements RecipeSerializer<BrewingRecipe> {
        private final BrewingMachine machine;

        public Serializer(BrewingMachine machine) {
            this.machine = machine;
        }

        @Override
        public BrewingRecipe fromJson(ResourceLocation id, JsonObject json) {
            JsonObject inputsJson = GsonHelper.getAsJsonObject(json, "inputs");
            for (String key : inputsJson.keySet()) {
                if (!machine.hasSlot(key)) {
                    throw new JsonSyntaxException("Unknown slot '" + key + "' for " + machine.id() + " recipe " + id);
                }
            }
            Map<String, Ingredient> inputs = new LinkedHashMap<>();
            for (BrewingMachine.Slot slot : machine.slots()) {
                if (inputsJson.has(slot.name())) {
                    inputs.put(slot.name(), Ingredient.fromJson(inputsJson.get(slot.name())));
                }
            }
            ItemStack result = ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(json, "result"));
            int brewTime = GsonHelper.getAsInt(json, "brew_time", machine.defaultBrewTime());
            if (brewTime < 1 || brewTime > Short.MAX_VALUE) {
                throw new JsonSyntaxException("brew_time must be between 1 and " + Short.MAX_VALUE + " in recipe " + id);
            }
            return new BrewingRecipe(id, machine, inputs, result, brewTime);
        }

        @Override
        public BrewingRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            Map<String, Ingredient> inputs = new LinkedHashMap<>();
            for (BrewingMachine.Slot slot : machine.slots()) {
                if (buf.readBoolean()) {
                    inputs.put(slot.name(), Ingredient.fromNetwork(buf));
                }
            }
            ItemStack result = buf.readItem();
            int brewTime = buf.readVarInt();
            return new BrewingRecipe(id, machine, inputs, result, brewTime);
        }

        @Override
        public void toNetwork(FriendlyByteBuf buf, BrewingRecipe recipe) {
            for (BrewingMachine.Slot slot : machine.slots()) {
                Ingredient ingredient = recipe.getInput(slot.name());
                buf.writeBoolean(!ingredient.isEmpty());
                if (!ingredient.isEmpty()) {
                    ingredient.toNetwork(buf);
                }
                buf.writeItem(recipe.result);
                buf.writeVarInt(recipe.brewTime);
            }
        }
    }
}
