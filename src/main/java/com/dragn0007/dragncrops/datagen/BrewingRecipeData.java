package com.dragn0007.dragncrops.datagen;


import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.items.COItems;
import com.dragn0007.dragncrops.util.COTags;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.CompoundIngredient;
import net.minecraftforge.common.crafting.PartialNBTIngredient;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.function.Consumer;

import static com.dragn0007.dragncrops.datagen.compat.BrewingRecipeBuilder.brewing;
import static com.dragn0007.dragncrops.recipe.BrewingMachine.*;

public class BrewingRecipeData {

    // fruit add-ins
    private record Fruit (String name, TagKey<Item> tag) {}

    private static final List<Fruit> FRUITS = List.of(
            new Fruit("apple", COTags.Items.APPLES),
            new Fruit("blackberry", COTags.Items.BLACKBERRIES),
            new Fruit("blueberry", COTags.Items.BLUEBERRIES),
            new Fruit("cantaloupe", COTags.Items.CANTALOUPES),
            new Fruit("cherry", COTags.Items.CHERRIES),
            new Fruit("cranberry", COTags.Items.CRANBERRIES),
            new Fruit("crimsonberry", COTags.Items.CRIMSONBERRIES),
            new Fruit("goldenberry", COTags.Items.GOLDENBERRIES),
            new Fruit("grape", COTags.Items.GRAPES),
            new Fruit("mango", COTags.Items.MANGOES),
            new Fruit("melon", COTags.Items.HONEYDEWS),
            new Fruit("plum", COTags.Items.PLUMS),
            new Fruit("raspberry", COTags.Items.RASPBERRIES),
            new Fruit("strawberry", COTags.Items.STRAWBERRIES),
            new Fruit("watermelon", COTags.Items.WATERMELONS)
    );

    public static void build(Consumer<FinishedRecipe> out) {
        teapot(out);
        pot(out);
        distiller(out);
        wineBarrel(out);
    }

    // tea leaf + (optional) fruit
    private static void teapot(Consumer<FinishedRecipe> out) {
        brewing(TEAPOT, COItems.TEA.get())
                .input("leaf", COTags.Items.TEA_LEAVES)
                .save(out);

        for (Fruit fruit : FRUITS) {
        brewing(TEAPOT, drink(fruit.name() + "_tea"))
                .input("leaf", COTags.Items.TEA_LEAVES)
                .input("add_in", fruit.tag())
                .save(out);

        }
    }

    // fruit + mash + water
    private static void distiller(Consumer<FinishedRecipe> out) {
        for(Fruit fruit : FRUITS) {
            brewing(DISTILLER, drink(fruit.name() + "_moonshine"))
                    .input("add_in", fruit.tag())
                    .input("mash", COItems.MASH.get())
                    .input("liquid", water())
                    .save(out);
        }
    }

    // grapes + grain + water + (optional) fruit
    private static void wineBarrel(Consumer<FinishedRecipe> out) {
        brewing(WINE_BARREL, COItems.GRAPE_WINE.get())
                .input("grapes", COTags.Items.GRAPES)
                .input("grain", COItems.GRAIN.get())
                .input("liquid", water())
                .save(out);

        for (Fruit fruit : FRUITS) {
            if (fruit.name().equals("grape")) continue; // the grapes are already in every wine

            brewing(WINE_BARREL, drink(fruit.name() + "_wine"))
                    .input ("add_in", fruit.tag())
                    .input("grapes", COTags.Items.GRAPES)
                    .input("grain", COItems.GRAIN.get())
                    .input("liquid", water())
                    .save(out);
        }
    }

    // two ingredients + a liquid
    private static void pot(Consumer<FinishedRecipe> out) {
        Ingredient veg = Ingredient.of(COTags.Items.VEGETABLES);
        Ingredient meat = Ingredient.of(COTags.Items.RAW_MEATS);
        Ingredient mushroom = Ingredient.of(COTags.Items.MUSHROOMS);
        Ingredient herb = Ingredient.of(COTags.Items.HERBS);
        Ingredient rice = Ingredient.of(COTags.Items.RICE);
        Ingredient egg = Ingredient.of(COTags.Items.EGG);
        Ingredient milk = Ingredient.of(COTags.Items.MILK);
        Ingredient stock = Ingredient.of(COItems.STOCK.get());
        Ingredient bowl = Ingredient.of(Items.BOWL);

        // milk-based
        pot(out, COItems.VEGETABLE_CREAM_SOUP.get(), veg, veg, milk);
        pot(out, COItems.MEAT_AND_VEGETABLE_CREAM_SOUP.get(), veg, meat, milk);
        pot(out, COItems.MUSHROOM_CREAM_SOUP.get(), mushroom, mushroom, milk);
        pot(out, COItems.HERB_CREAM_SOUP.get(), herb, herb, milk);
        pot(out, COItems.RICE_PUDDING.get(), rice, rice, milk);

        // stock-based
        pot(out, COItems.VEGETABLE_SOUP.get(), veg, veg, stock);
        pot(out, COItems.MEAT_AND_VEGETABLE_STEW.get(), veg, meat, stock);
        pot(out, COItems.MUSHROOM_SOUP.get(), mushroom, mushroom, stock);
        pot(out, COItems.HERB_SOUP.get(), herb, herb, stock);
        pot(out, COItems.CREAM_SOUP.get(), milk, milk, stock);

        // bowl-based?
        pot(out, COItems.MEAT_FRIED_RICE.get(), rice, meat, bowl);
        pot(out, COItems.VEGETABLE_FRIED_RICE.get(), rice, veg, bowl);
        pot(out, COItems.EGG_FRIED_RICE.get(), rice, egg, bowl);
    }

    private static void pot(Consumer<FinishedRecipe> out, Item result, Ingredient left, Ingredient right, Ingredient liquid) {
        brewing(POT, result)
                .input("left", left)
                .input("right", right)
                .input("liquid", liquid)
                .save(out);
    }

    // find drink by name; detect typos
    private static Item drink(String name) {
        Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(CropOverhaul.MODID, name));
        if (item == null || item == Items.AIR) {
            throw new IllegalArgumentException("No item called dragncrops:" + name);
        }
        return item;
    }

    // water bucket or bottle
    private static Ingredient water() {
        ItemStack waterBottle = PotionUtils.setPotion(new ItemStack(Items.POTION), Potions.WATER);
        return CompoundIngredient.of(
                Ingredient.of(Items.WATER_BUCKET),
                PartialNBTIngredient.of(Items.POTION, waterBottle.getTag()));
    }

}