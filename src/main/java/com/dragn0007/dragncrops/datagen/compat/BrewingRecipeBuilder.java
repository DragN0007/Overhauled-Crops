package com.dragn0007.dragncrops.datagen.compat;

import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.recipe.BrewingMachine;
import com.google.gson.JsonObject;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

// writes one brewing recipe .json file
public class BrewingRecipeBuilder {
    private final BrewingMachine machine;
    private final Item result;
    private final Map<String, Ingredient> inputs = new LinkedHashMap<>();
    private int brewTime;

    private BrewingRecipeBuilder(BrewingMachine machine, ItemLike result) {
        this.machine = machine;
        this.result = result.asItem();
        this.brewTime = machine.defaultBrewTime();
    }

    public static BrewingRecipeBuilder brewing(BrewingMachine machine, ItemLike result) {
        return new BrewingRecipeBuilder(machine, result);
    }

    public BrewingRecipeBuilder input(String slot, Ingredient ingredient) {
        if (!machine.hasSlot(slot)) {
            throw new IllegalArgumentException("The " + machine.id() + " has no slot called '" + slot + "'");
        }
        inputs.put(slot, ingredient);
        return this;
    }

    public BrewingRecipeBuilder input(String slot, ItemLike item) {
        return input(slot, Ingredient.of(item));
    }

    public BrewingRecipeBuilder input(String slot, TagKey<Item> tag) {
        return input(slot, Ingredient.of(tag));
    }

    public BrewingRecipeBuilder brewTime(int ticks) {
        this.brewTime = ticks;
        return this;
    }

    public void save(Consumer<FinishedRecipe> output) {
        String resultName = ForgeRegistries.ITEMS.getKey(result).getPath();
        ResourceLocation id = new ResourceLocation(CropOverhaul.MODID, machine.id() + "/" + resultName);
        output.accept(new Result(id, machine, inputs, result, brewTime));
    }

    private record Result(ResourceLocation id, BrewingMachine machine, Map<String, Ingredient> inputs,
                          Item result, int brewTime) implements FinishedRecipe {
        @Override
        public void serializeRecipeData(JsonObject json) {
            JsonObject inputsJson = new JsonObject();
            inputs.forEach((slot, ingredient) -> inputsJson.add(slot, ingredient.toJson()));
            json.add("inputs", inputsJson);

            JsonObject resultJson = new JsonObject();
            resultJson.addProperty("item", ForgeRegistries.ITEMS.getKey(result).toString());
            json.add("result", resultJson);

            json.addProperty("brew_time", brewTime);
        }

        @Override
        public ResourceLocation getId() {
            return id;
        }

        @Override
        public RecipeSerializer<?> getType() {
            return machine.serializer();
        }

        // no unlock advancement for you
        @Nullable
        @Override
        public JsonObject serializeAdvancement() {
            return null;
        }

        @Nullable
        @Override
        public ResourceLocation getAdvancementId() {
            return null;
        }
    }


}
