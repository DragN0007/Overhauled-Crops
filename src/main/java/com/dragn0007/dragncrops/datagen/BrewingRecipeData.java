package com.dragn0007.dragncrops.datagen;

import com.dragn0007.dragncrops.items.COItems;
import com.dragn0007.dragncrops.util.COTags;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.Items;

import java.util.function.Consumer;

import static com.dragn0007.dragncrops.datagen.compat.BrewingRecipeBuilder.brewing;
import static com.dragn0007.dragncrops.recipe.BrewingMachine.*;


public class BrewingRecipeData {

    public static void build(Consumer<FinishedRecipe> out) {
        teapot(out);
        pot(out);
        distiller(out);
        wineBarrel(out);
    }

    // tea leaf + optional add-in
    private static void teapot(Consumer<FinishedRecipe> out) {
        brewing(TEAPOT, COItems.TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).save(out);
        brewing(TEAPOT, COItems.APPLE_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.APPLES).save(out);
        brewing(TEAPOT, COItems.BLACKBERRY_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.BLACKBERRIES).save(out);
        brewing(TEAPOT, COItems.BLUEBERRY_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.BLUEBERRIES).save(out);
        brewing(TEAPOT, COItems.CANTALOUPE_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.CANTALOUPES).save(out);
        brewing(TEAPOT, COItems.CHERRY_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.CHERRIES).save(out);
        brewing(TEAPOT, COItems.CRANBERRY_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.CRANBERRIES).save(out);
        brewing(TEAPOT, COItems.CRIMSONBERRY_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.CRIMSONBERRIES).save(out);
        brewing(TEAPOT, COItems.GOLDENBERRY_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.GOLDENBERRIES).save(out);
        brewing(TEAPOT, COItems.GRAPE_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.GRAPES).save(out);
        brewing(TEAPOT, COItems.MELON_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.HONEYDEWS).save(out);
        brewing(TEAPOT, COItems.MANGO_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.MANGOES).save(out);
        brewing(TEAPOT, COItems.PLUM_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.PLUMS).save(out);
        brewing(TEAPOT, COItems.RASPBERRY_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.RASPBERRIES).save(out);
        brewing(TEAPOT, COItems.STRAWBERRY_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.STRAWBERRIES).save(out);
        brewing(TEAPOT, COItems.WATERMELON_TEA.get()).input("leaf", COTags.Items.TEA_LEAVES).input("add_in", COTags.Items.WATERMELONS).save(out);
    }

    // two ingredients + liquid ( milk / stock / bowl )
    private static void pot(Consumer<FinishedRecipe> out) {
        brewing(POT, COItems.VEGETABLE_CREAM_SOUP.get()).input("left", COTags.Items.VEGETABLES).input("right",  COTags.Items.VEGETABLES).input("liquid", COTags.Items.MILK).save(out);
        brewing(POT, COItems.VEGETABLE_SOUP.get()).input("left", COTags.Items.VEGETABLES).input("right",  COTags.Items.VEGETABLES).input("liquid", COItems.STOCK.get()).save(out);
        brewing(POT, COItems.MEAT_AND_VEGETABLE_CREAM_SOUP.get()).input("left", COTags.Items.VEGETABLES).input("right",  COTags.Items.RAW_MEATS).input("liquid", COTags.Items.MILK).save(out);
        brewing(POT, COItems.MEAT_AND_VEGETABLE_STEW.get()).input("left", COTags.Items.VEGETABLES).input("right",  COTags.Items.RAW_MEATS).input("liquid", COItems.STOCK.get()).save(out);
        brewing(POT, COItems.MUSHROOM_CREAM_SOUP.get()).input("left", COTags.Items.MUSHROOMS).input("right",  COTags.Items.MUSHROOMS).input("liquid", COTags.Items.MILK).save(out);
        brewing(POT, COItems.MUSHROOM_SOUP.get()).input("left", COTags.Items.MUSHROOMS).input("right",  COTags.Items.MUSHROOMS).input("liquid", COItems.STOCK.get()).save(out);
        brewing(POT, COItems.HERB_CREAM_SOUP.get()).input("left", COTags.Items.HERBS).input("right",  COTags.Items.HERBS).input("liquid", COTags.Items.MILK).save(out);
        brewing(POT, COItems.HERB_SOUP.get()).input("left", COTags.Items.HERBS).input("right",  COTags.Items.HERBS).input("liquid", COItems.STOCK.get()).save(out);
        brewing(POT, COItems.CREAM_SOUP.get()).input("left", COTags.Items.MILK).input("right",  COTags.Items.MILK).input("liquid", COItems.STOCK.get()).save(out);
        brewing(POT, COItems.MEAT_FRIED_RICE.get()).input("left", COTags.Items.RICE).input("right",  COTags.Items.RAW_MEATS).input("liquid", Items.BOWL).save(out);
        brewing(POT, COItems.VEGETABLE_FRIED_RICE.get()).input("left", COTags.Items.RICE).input("right",  COTags.Items.VEGETABLES).input("liquid", Items.BOWL).save(out);
        brewing(POT, COItems.EGG_FRIED_RICE.get()).input("left", COTags.Items.RICE).input("right",  COTags.Items.VEGETABLES).input("liquid", Items.BOWL).save(out);
        brewing(POT, COItems.RICE_PUDDING.get()).input("left", COTags.Items.RICE).input("right",  COTags.Items.RICE).input("liquid", COTags.Items.MILK).save(out);
    }

    // fruit add-in + mash + water ( water isn't used up )
    private static void distiller(Consumer<FinishedRecipe> out) {
        brewing(DISTILLER, COItems.APPLE_MOONSHINE.get()).input("add_in", COTags.Items.APPLES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.BLACKBERRY_MOONSHINE.get()).input("add_in", COTags.Items.BLACKBERRIES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.BLUEBERRY_MOONSHINE.get()).input("add_in", COTags.Items.BLUEBERRIES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.CANTALOUPE_MOONSHINE.get()).input("add_in", COTags.Items.CANTALOUPES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.CHERRY_MOONSHINE.get()).input("add_in", COTags.Items.CHERRIES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.CRIMSONBERRY_MOONSHINE.get()).input("add_in", COTags.Items.CRIMSONBERRIES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.GOLDENBERRY_MOONSHINE.get()).input("add_in", COTags.Items.GOLDENBERRIES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.MELON_MOONSHINE.get()).input("add_in", COTags.Items.HONEYDEWS).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.MANGO_MOONSHINE.get()).input("add_in", COTags.Items.MANGOES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.PLUM_MOONSHINE.get()).input("add_in", COTags.Items.PLUMS).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.RASPBERRY_MOONSHINE.get()).input("add_in", COTags.Items.RASPBERRIES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.STRAWBERRY_MOONSHINE.get()).input("add_in", COTags.Items.STRAWBERRIES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.WATERMELON_MOONSHINE.get()).input("add_in", COTags.Items.WATERMELONS).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
        brewing(DISTILLER, COItems.GRAPE_MOONSHINE.get()).input("add_in", COTags.Items.GRAPES).input("mash", COItems.MASH.get()).input("liquid", COTags.Items.WATER).save(out);
    }

    // grapes + grain + water + optional fruit add-in ( water isn't used up )
    private static void wineBarrel(Consumer<FinishedRecipe> out) {
        brewing(WINE_BARREL, COItems.GRAPE_WINE.get()).input("grapes", COTags.Items.GRAPES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.APPLE_WINE.get()).input("grapes", COTags.Items.APPLES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.BLACKBERRY_WINE.get()).input("grapes", COTags.Items.BLACKBERRIES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.BLUEBERRY_WINE.get()).input("grapes", COTags.Items.BLUEBERRIES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.CANTALOUPE_WINE.get()).input("grapes", COTags.Items.CANTALOUPES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.CHERRY_WINE.get()).input("grapes", COTags.Items.CHERRIES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.CRANBERRY_WINE.get()).input("grapes", COTags.Items.CRANBERRIES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.CRIMSONBERRY_WINE.get()).input("grapes", COTags.Items.CRIMSONBERRIES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.GOLDENBERRY_WINE.get()).input("grapes", COTags.Items.GOLDENBERRIES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.MELON_WINE.get()).input("grapes", COTags.Items.HONEYDEWS).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.MANGO_WINE.get()).input("grapes", COTags.Items.MANGOES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.PLUM_WINE.get()).input("grapes", COTags.Items.PLUMS).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.RASPBERRY_WINE.get()).input("grapes", COTags.Items.RASPBERRIES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.STRAWBERRY_WINE.get()).input("grapes", COTags.Items.STRAWBERRIES).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
        brewing(WINE_BARREL, COItems.WATERMELON_WINE.get()).input("grapes", COTags.Items.WATERMELONS).input("grain", COItems.GRAIN.get()).input("liquid",  COTags.Items.WATER).save(out);
    }
}
