package com.dragn0007.dragncrops.datagen.compat;

import com.dragn0007.dragncrops.CropOverhaul;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.RequirementsStrategy;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class TeapotJeiRecipeBuilder implements RecipeBuilder {
    private final Item result;
    private final List<Ingredient> ingredients = new ArrayList<>();
    private final Map<String, CriterionTriggerInstance> criteria = new LinkedHashMap<>();

    public TeapotJeiRecipeBuilder(ItemLike result) {
        this.result = result.asItem();
    }

    public static TeapotJeiRecipeBuilder create(ItemLike result) {
        return new TeapotJeiRecipeBuilder(result);
    }

    public TeapotJeiRecipeBuilder addIngredient(TagKey<Item> item) {
        this.ingredients.add(Ingredient.of(item));
        return this;
    }

    @Override
    public TeapotJeiRecipeBuilder unlockedBy(String name, CriterionTriggerInstance criterion) {
        this.criteria.put(name, criterion);
        return this;
    }

    @Override
    public TeapotJeiRecipeBuilder group(@Nullable String groupName) {
        return this;
    }

    @Override
    public Item getResult() {
        return this.result;
    }

    @Override
    public void save(Consumer<FinishedRecipe> consumer, ResourceLocation id) {
        this.ensureValid(id);

        Advancement.Builder advancementBuilder = Advancement.Builder.recipeAdvancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(RequirementsStrategy.OR);

        this.criteria.forEach(advancementBuilder::addCriterion);

        consumer.accept(new Result(id, this.result, this.ingredients, advancementBuilder,
                new ResourceLocation(CropOverhaul.MODID, "recipes/" + id.getPath())));
    }

    private void ensureValid(ResourceLocation id) {
        if (this.criteria.isEmpty()) {
            throw new IllegalStateException("No way to unlock recipe " + id);
        }
    }

    private static class Result implements FinishedRecipe {
        private final ResourceLocation id;
        private final Item result;
        private final List<Ingredient> ingredients;
        private final Advancement.Builder advancementBuilder;
        private final ResourceLocation advancementId;

        public Result(ResourceLocation id, Item result, List<Ingredient> ingredients,
                      Advancement.Builder advancementBuilder, ResourceLocation advancementId) {
            this.id = id;
            this.result = result;
            this.ingredients = ingredients;
            this.advancementBuilder = advancementBuilder;
            this.advancementId = advancementId;
        }

        @Override
        public void serializeRecipeData(JsonObject json) {
            json.addProperty("type", "dragncrops:teapot_jei");

            JsonArray ingredientsArray = new JsonArray();
            for (Ingredient ing : this.ingredients) {
                JsonObject ingObj = new JsonObject();
                ResourceLocation itemKey = ForgeRegistries.ITEMS.getKey(ing.getItems()[0].getItem());
                ingObj.addProperty("item", itemKey.toString());
                ingredientsArray.add(ingObj);
            }
            json.add("ingredients", ingredientsArray);

            JsonObject outputObj = new JsonObject();
            outputObj.addProperty("item", ForgeRegistries.ITEMS.getKey(this.result).toString());
            json.add("output", outputObj);
        }

        @Override
        public ResourceLocation getId() {
            return this.id;
        }

        @Override
        public RecipeSerializer<?> getType() {
            return null;
        }

        @Nullable
        @Override
        public JsonObject serializeAdvancement() {
            return this.advancementBuilder.serializeToJson();
        }

        @Nullable
        @Override
        public ResourceLocation getAdvancementId() {
            return this.advancementId;
        }
    }
}