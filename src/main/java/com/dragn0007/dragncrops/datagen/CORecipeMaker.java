package com.dragn0007.dragncrops.datagen;

import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.blocks.COBlocks;
import com.dragn0007.dragncrops.datagen.compat.TeapotJeiRecipeBuilder;
import com.dragn0007.dragncrops.items.COItems;
import com.dragn0007.dragncrops.util.COTags;
import com.dragn0007.dragncrops.util.Fruits;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.function.Consumer;

public class CORecipeMaker extends RecipeProvider implements IConditionBuilder {
    public CORecipeMaker(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    public void buildRecipes(Consumer<FinishedRecipe> pFinishedRecipeConsumer) {

        TeapotJeiRecipeBuilder.create(COItems.APPLE_TEA.get())
                .addIngredient(COTags.Items.TEA_LEAVES)
                .addIngredient(Fruits.APPLE.item)
                .unlockedBy("has_tea_leaf", has(COTags.Items.TEA_LEAVES))
                .save(pFinishedRecipeConsumer, new ResourceLocation(CropOverhaul.MODID, COItems.APPLE_TEA.get() + "_from_teapot"));


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.DEEPSLATE_TEAPOT.get())
                .define('A', Items.COBBLED_DEEPSLATE)
                .pattern("AAA")
                .pattern(" AA")
                .unlockedBy("has_deepslate", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.COBBLED_DEEPSLATE).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.IRON_TEAPOT.get())
                .define('A', Items.IRON_INGOT)
                .pattern("AAA")
                .pattern(" AA")
                .unlockedBy("has_iron", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_INGOT).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.GOLD_TEAPOT.get())
                .define('A', Items.GOLD_INGOT)
                .pattern("AAA")
                .pattern(" AA")
                .unlockedBy("has_gold", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.GOLD_INGOT).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.STONE_TEAPOT.get())
                .define('A', Items.STONE)
                .pattern("AAA")
                .pattern(" AA")
                .unlockedBy("has_stone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.STONE).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.TERRACOTTA_TEAPOT.get())
                .define('A', Items.TERRACOTTA)
                .pattern("AAA")
                .pattern(" AA")
                .unlockedBy("has_terracotta", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.TERRACOTTA).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.BLACK_TEAPOT.get())
                .define('A', Items.BLACK_TERRACOTTA)
                .pattern("AAA")
                .pattern(" AA")
                .unlockedBy("has_terracotta", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.BLACK_TERRACOTTA).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.WHITE_TEAPOT.get())
                .define('A', Items.WHITE_TERRACOTTA)
                .pattern("AAA")
                .pattern(" AA")
                .unlockedBy("has_terracotta", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.WHITE_TERRACOTTA).build()))
                .save(pFinishedRecipeConsumer);


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.DEEPSLATE_POT.get())
                .define('A', Items.COBBLED_DEEPSLATE)
                .pattern("A A")
                .pattern("AAA")
                .unlockedBy("has_deepslate", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.COBBLED_DEEPSLATE).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.STONE_POT.get())
                .define('A', Items.STONE)
                .pattern("A A")
                .pattern("AAA")
                .unlockedBy("has_stone", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.STONE).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.IRON_POT.get())
                .define('A', Items.IRON_INGOT)
                .pattern("A A")
                .pattern("AAA")
                .unlockedBy("has_iron", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_INGOT).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.TERRACOTTA_POT.get())
                .define('A', Items.TERRACOTTA)
                .pattern("A A")
                .pattern("AAA")
                .unlockedBy("has_terracotta", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.TERRACOTTA).build()))
                .save(pFinishedRecipeConsumer);


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.FRUIT_PASTE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.FRUITS)
                .requires(COTags.Items.FRUITS)
                .unlockedBy("has_mallet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MEAT_MALLET.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MUSHROOM_PASTE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.MUSHROOMS)
                .requires(COTags.Items.MUSHROOMS)
                .unlockedBy("has_mallet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MEAT_MALLET.get())
                        .build()))
                .save(pFinishedRecipeConsumer);


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.ACACIA_WINE_BARREL.get())
                .define('A', Items.ACACIA_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.BIRCH_WINE_BARREL.get())
                .define('A', Items.BIRCH_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.CHERRY_WINE_BARREL.get())
                .define('A', Items.CHERRY_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.CRIMSON_WINE_BARREL.get())
                .define('A', Items.CRIMSON_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.DARK_OAK_WINE_BARREL.get())
                .define('A', Items.DARK_OAK_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.JUNGLE_WINE_BARREL.get())
                .define('A', Items.JUNGLE_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.MANGROVE_WINE_BARREL.get())
                .define('A', Items.MANGROVE_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.OAK_WINE_BARREL.get())
                .define('A', Items.OAK_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.SPRUCE_WINE_BARREL.get())
                .define('A', Items.SPRUCE_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.WARPED_WINE_BARREL.get())
                .define('A', Items.WARPED_PLANKS)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET).build()))
                .save(pFinishedRecipeConsumer);


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.DISTILLER.get())
                .define('A', Items.COPPER_BLOCK)
                .define('B', Items.COPPER_INGOT)
                .pattern("BBB")
                .pattern(" AB")
                .unlockedBy("has_copper", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.COPPER_BLOCK).build()))
                .save(pFinishedRecipeConsumer);


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MASH.get(), 8)
                .requires(COItems.GRAIN.get())
                .requires(COItems.GRAIN.get())
                .requires(COItems.GRAIN.get())
                .requires(COTags.Items.WATER)
                .unlockedBy("has_grain", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.GRAIN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RICE_CAKE.get())
                .requires(COTags.Items.RICE)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_rice", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.RICE)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.OMELETTE_NIGIRI.get())
                .define('A', COTags.Items.EGG)
                .define('B', COTags.Items.RICE)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_rice", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.RICE).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.COD_NIGIRI.get())
                .define('A', COTags.Items.COD)
                .define('B', COTags.Items.RICE)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_rice", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.RICE).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.SALMON_NIGIRI.get())
                .define('A', COTags.Items.SALMON)
                .define('B', COTags.Items.RICE)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_rice", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.RICE).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.FUGU_NIGIRI.get())
                .define('A', COTags.Items.PUFFERFISH)
                .define('B', COTags.Items.RICE)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_rice", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.RICE).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.TROPICAL_NIGIRI.get())
                .define('A', COTags.Items.TROPICAL_FISH)
                .define('B', COTags.Items.RICE)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_rice", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.RICE).build()))
                .save(pFinishedRecipeConsumer);


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.FLAIL.get())
                .define('A', ItemTags.PLANKS)
                .define('B', Items.STICK)
                .pattern("  B")
                .pattern(" BA")
                .pattern("B  ")
                .unlockedBy("has_wood", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(ItemTags.PLANKS).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.MEAT_MALLET.get())
                .define('A', Items.IRON_INGOT)
                .define('B', Items.STICK)
                .pattern(" AB")
                .pattern(" BA")
                .pattern("B  ")
                .unlockedBy("has_iron", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_INGOT).build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.EMPTY_CAN.get())
                .define('A', Items.IRON_INGOT)
                .define('B', Items.IRON_NUGGET)
                .pattern("B")
                .pattern("A")
                .unlockedBy("has_iron", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.IRON_NUGGET)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.GLASS_JAR.get())
                .define('A', Items.GLASS)
                .pattern("A A")
                .pattern("AAA")
                .unlockedBy("has_glass", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.GLASS)
                        .build()))
                .save(pFinishedRecipeConsumer);


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.TOFU.get())
                .requires(COItems.SOYBEAN.get())
                .requires(COItems.SOYBEAN.get())
                .requires(COItems.SOYBEAN.get())
                .requires(COItems.SOYBEAN.get())
                .unlockedBy("has_soybean", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.SOYBEAN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_PICKLES.get())
                .requires(COItems.GLASS_JAR.get())
                .requires(COItems.CUCUMBER.get())
                .requires(COItems.CUCUMBER.get())
                .requires(COItems.GARLIC.get())
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_jar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.GLASS_JAR.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STOCK.get())
                .requires(COItems.GLASS_JAR.get())
                .requires(Items.BONE)
                .requires(Items.BONE)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_jar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.GLASS_JAR.get())
                        .build()))
                .save(pFinishedRecipeConsumer, new ResourceLocation(CropOverhaul.MODID, "stock_from_bones"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STOCK.get())
                .requires(COItems.GLASS_JAR.get())
                .requires(COTags.Items.VEGETABLES)
                .requires(COTags.Items.VEGETABLES)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_jar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.GLASS_JAR.get())
                        .build()))
                .save(pFinishedRecipeConsumer, new ResourceLocation(CropOverhaul.MODID, "stock_from_vegetables"));


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANNED_CARROTS.get())
                .requires(COItems.EMPTY_CAN.get())
                .requires(COTags.Items.CARROTS)
                .requires(COTags.Items.CARROTS)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_can", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.EMPTY_CAN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANNED_POTATOES.get())
                .requires(COItems.EMPTY_CAN.get())
                .requires(COTags.Items.POTATOES)
                .requires(COTags.Items.POTATOES)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_can", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.EMPTY_CAN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANNED_BEETS.get())
                .requires(COItems.EMPTY_CAN.get())
                .requires(COTags.Items.BEETS)
                .requires(COTags.Items.BEETS)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_can", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.EMPTY_CAN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANNED_VEGETABLES.get())
                .requires(COItems.EMPTY_CAN.get())
                .requires(COTags.Items.VEGETABLES)
                .requires(COTags.Items.VEGETABLES)
                .requires(COItems.GARLIC.get())
                .unlockedBy("has_can", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.EMPTY_CAN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANNED_FRUIT.get())
                .requires(COItems.EMPTY_CAN.get())
                .requires(COTags.Items.FRUITS)
                .requires(COTags.Items.FRUITS)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_can", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.EMPTY_CAN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANNED_BEEF.get())
                .requires(COItems.EMPTY_CAN.get())
                .requires(COTags.Items.RAW_BEEF)
                .requires(COTags.Items.RAW_BEEF)
                .requires(COItems.GARLIC.get())
                .unlockedBy("has_can", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.EMPTY_CAN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANNED_MUSHROOMS.get())
                .requires(COItems.EMPTY_CAN.get())
                .requires(COTags.Items.MUSHROOMS)
                .requires(COTags.Items.MUSHROOMS)
                .requires(COItems.GARLIC.get())
                .unlockedBy("has_can", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.EMPTY_CAN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.HONEYDEW_SLICE.get(), 4)
                .requires(COItems.HONEYDEW.get())
                .unlockedBy("has_hnyd", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.HONEYDEW.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANTALOUPE_SLICE.get(), 4)
                .requires(COItems.CANTALOUPE.get())
                .unlockedBy("has_clpe", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.CANTALOUPE.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.HONEYDEW_SEEDS.get(), 1)
                .requires(COItems.HONEYDEW_SLICE.get())
                .unlockedBy("has_hnyd_slice", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.HONEYDEW_SLICE.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANTALOUPE_SEEDS.get(), 1)
                .requires(COItems.CANTALOUPE_SLICE.get())
                .unlockedBy("has_clpe_slice", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.CANTALOUPE_SLICE.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RYE_SEEDS.get(), 1)
                .requires(COItems.RYE.get())
                .unlockedBy("has_rye", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.RYE.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CORN_SEEDS.get(), 1)
                .requires(COItems.CORN.get())
                .unlockedBy("has_corn", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.CORN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RICE_SEEDS.get(), 1)
                .requires(COItems.RICE.get())
                .unlockedBy("has_rice", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.RICE.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RED_APPLE_SEEDS.get(), 1)
                .requires(Items.APPLE)
                .unlockedBy("has_apple", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.APPLE)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.YELLOW_APPLE_SEEDS.get(), 1)
                .requires(COItems.YELLOW_APPLE.get())
                .unlockedBy("has_apple", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.YELLOW_APPLE.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GREEN_APPLE_SEEDS.get(), 1)
                .requires(COItems.GREEN_APPLE.get())
                .unlockedBy("has_apple", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.GREEN_APPLE.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MANGO_PIT.get(), 1)
                .requires(COItems.MANGO.get())
                .unlockedBy("has_mango", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MANGO.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.LIME_SEEDS.get(), 1)
                .requires(COItems.LIME.get())
                .unlockedBy("has_lime", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.LIME.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CHERRY_PIT.get(), 1)
                .requires(COItems.CHERRIES.get())
                .unlockedBy("has_cherries", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.CHERRIES.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.PLUM_PIT.get(), 1)
                .requires(COItems.PLUM.get())
                .unlockedBy("has_plum", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.PLUM.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.WHEAT_SEEDS, 1)
                .requires(Items.WHEAT)
                .unlockedBy("has_wheat", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.WHEAT)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.THORN_BARLEY_SEEDS.get(), 1)
                .requires(COItems.THORN_BARLEY.get())
                .unlockedBy("has_thorn_barley", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.THORN_BARLEY.get())
                        .build()))
                .save(pFinishedRecipeConsumer);


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.FLOUR.get(), 2)
                .requires(COItems.GRAIN.get())
                .unlockedBy("has_grain", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.GRAIN.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.SUGAR, 2)
                .requires(COItems.SUGAR_BEET.get())
                .unlockedBy("has_sugar_beet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.SUGAR_BEET.get())
                        .build()))
                .save(pFinishedRecipeConsumer, new ResourceLocation(CropOverhaul.MODID, "sugar_from_sugar_beet"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.SUGAR, 3)
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_honey", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(Items.HONEY_BOTTLE)
                        .build()))
                .save(pFinishedRecipeConsumer, new ResourceLocation(CropOverhaul.MODID, "sugar_from_honey_bottle"));


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RICE_BREAD.get())
                .requires(COItems.RICE.get())
                .requires(COItems.RICE.get())
                .requires(COItems.RICE.get())
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CORN_BREAD.get())
                .requires(COItems.CORN.get())
                .requires(COItems.CORN.get())
                .requires(COItems.CORN.get())
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.POTATO_BREAD.get())
                .requires(COTags.Items.POTATOES)
                .requires(COTags.Items.POTATOES)
                .requires(COTags.Items.POTATOES)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLUEBERRY_BREAD.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRANBERRY_BREAD.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.NUT_BREAD.get())
                .requires(COTags.Items.NUTS)
                .requires(COTags.Items.NUTS)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RYE_BREAD.get())
                .requires(COItems.RYE.get())
                .requires(COItems.RYE.get())
                .requires(COItems.RYE.get())
                .unlockedBy("has_rye", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.RYE.get())
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.WHITE_BREAD.get())
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.THORN_BARLEY_BREAD.get())
                .requires(COItems.THORN_BARLEY.get())
                .requires(COItems.THORN_BARLEY.get())
                .requires(COItems.THORN_BARLEY.get())
                .unlockedBy("has_thorn_barley", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.THORN_BARLEY.get())
                        .build()))
                .save(pFinishedRecipeConsumer);



        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.APPLE_JAM.get())
                .requires(COTags.Items.APPLES)
                .requires(COTags.Items.APPLES)
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLACKBERRY_JAM.get())
                .requires(COItems.BLACKBERRY.get())
                .requires(COItems.BLACKBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLUEBERRY_JAM.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANTALOUPE_JAM.get())
                .requires(COItems.CANTALOUPE_SLICE.get())
                .requires(COItems.CANTALOUPE_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CHERRY_JAM.get())
                .requires(COItems.CHERRIES.get())
                .requires(COItems.CHERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRANBERRY_JAM.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MANGO_JAM.get())
                .requires(COItems.MANGO.get())
                .requires(COItems.MANGO.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MELON_JAM.get())
                .requires(COItems.HONEYDEW_SLICE.get())
                .requires(COItems.HONEYDEW_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RASPBERRY_JAM.get())
                .requires(COItems.RASPBERRY.get())
                .requires(COItems.RASPBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STRAWBERRY_JAM.get())
                .requires(COItems.STRAWBERRY.get())
                .requires(COItems.STRAWBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.WATERMELON_JAM.get())
                .requires(Items.MELON_SLICE)
                .requires(Items.MELON_SLICE)
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.PLUM_JAM.get())
                .requires(COItems.PLUM.get())
                .requires(COItems.PLUM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRIMSONBERRY_JAM.get())
                .requires(COItems.CRIMSONBERRY.get())
                .requires(COItems.CRIMSONBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GOLDENBERRY_JAM.get())
                .requires(COItems.GOLDENBERRIES.get())
                .requires(COItems.GOLDENBERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GRAPE_JAM.get())
                .requires(COItems.GRAPES.get())
                .requires(COItems.GRAPES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);



        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.APPLE_CANDY.get())
                .requires(COTags.Items.APPLES)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLACKBERRY_CANDY.get())
                .requires(COItems.BLACKBERRY.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLUEBERRY_CANDY.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANTALOUPE_CANDY.get())
                .requires(COItems.CANTALOUPE_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CHERRY_CANDY.get())
                .requires(COItems.CHERRIES.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRANBERRY_CANDY.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MANGO_CANDY.get())
                .requires(COItems.MANGO.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MELON_CANDY.get())
                .requires(COItems.HONEYDEW_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RASPBERRY_CANDY.get())
                .requires(COItems.RASPBERRY.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STRAWBERRY_CANDY.get())
                .requires(COItems.STRAWBERRY.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.WATERMELON_CANDY.get())
                .requires(Items.MELON_SLICE)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.PLUM_CANDY.get())
                .requires(COItems.PLUM.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRIMSONBERRY_CANDY.get())
                .requires(COItems.CRIMSONBERRY.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GOLDENBERRY_CANDY.get())
                .requires(COItems.GOLDENBERRIES.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GRAPE_CANDY.get())
                .requires(COItems.GRAPES.get())
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);



        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.APPLE_TART.get())
                .requires(COItems.APPLE_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLACKBERRY_TART.get())
                .requires(COItems.BLACKBERRY_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLUEBERRY_TART.get())
                .requires(COItems.BLUEBERRY_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANTALOUPE_TART.get())
                .requires(COItems.CANTALOUPE_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CHERRY_TART.get())
                .requires(COItems.CHERRY_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRANBERRY_TART.get())
                .requires(COItems.CRANBERRY_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MANGO_TART.get())
                .requires(COItems.MANGO_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MELON_TART.get())
                .requires(COItems.MELON_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RASPBERRY_TART.get())
                .requires(COItems.RASPBERRY_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STRAWBERRY_TART.get())
                .requires(COItems.STRAWBERRY_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.WATERMELON_TART.get())
                .requires(COItems.WATERMELON_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.PLUM_TART.get())
                .requires(COItems.PLUM_JAM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRIMSONBERRY_TART.get())
                .requires(COItems.CRIMSONBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GOLDENBERRY_TART.get())
                .requires(COItems.GOLDENBERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GRAPE_TART.get())
                .requires(COItems.GRAPES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);



        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.APPLE_GELATIN.get())
                .requires(COItems.APPLE_JAM.get())
                .requires(COTags.Items.APPLES)
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLACKBERRY_GELATIN.get())
                .requires(COItems.BLACKBERRY_JAM.get())
                .requires(COItems.BLACKBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLUEBERRY_GELATIN.get())
                .requires(COItems.BLUEBERRY_JAM.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANTALOUPE_GELATIN.get())
                .requires(COItems.CANTALOUPE_JAM.get())
                .requires(COItems.CANTALOUPE_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CHERRY_GELATIN.get())
                .requires(COItems.CHERRY_JAM.get())
                .requires(COItems.CHERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRANBERRY_GELATIN.get())
                .requires(COItems.CRANBERRY_JAM.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MANGO_GELATIN.get())
                .requires(COItems.MANGO_JAM.get())
                .requires(COItems.MANGO.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MELON_GELATIN.get())
                .requires(COItems.MELON_JAM.get())
                .requires(COItems.HONEYDEW_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RASPBERRY_GELATIN.get())
                .requires(COItems.RASPBERRY_JAM.get())
                .requires(COItems.RASPBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STRAWBERRY_GELATIN.get())
                .requires(COItems.STRAWBERRY_JAM.get())
                .requires(COItems.STRAWBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.WATERMELON_GELATIN.get())
                .requires(COItems.WATERMELON_JAM.get())
                .requires(Items.MELON_SLICE)
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.PLUM_GELATIN.get())
                .requires(COItems.PLUM_JAM.get())
                .requires(COItems.PLUM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRIMSONBERRY_GELATIN.get())
                .requires(COItems.CRIMSONBERRY_JAM.get())
                .requires(COItems.CRIMSONBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GOLDENBERRY_GELATIN.get())
                .requires(COItems.GOLDENBERRY_JAM.get())
                .requires(COItems.GOLDENBERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GRAPE_GELATIN.get())
                .requires(COItems.GRAPE_JAM.get())
                .requires(COItems.GRAPES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);



        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_APPLE_MEAD.get())
                .requires(COTags.Items.APPLES)
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_BLACKBERRY_MEAD.get())
                .requires(COItems.BLACKBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_BLUEBERRY_MEAD.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_CANTALOUPE_MEAD.get())
                .requires(COItems.CANTALOUPE_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_CHERRY_MEAD.get())
                .requires(COItems.CHERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_CRANBERRY_MEAD.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_MANGO_MEAD.get())
                .requires(COItems.MANGO.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_MELON_MEAD.get())
                .requires(COItems.HONEYDEW_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_RASPBERRY_MEAD.get())
                .requires(COItems.RASPBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_STRAWBERRY_MEAD.get())
                .requires(COItems.STRAWBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_WATERMELON_MEAD.get())
                .requires(Items.MELON_SLICE)
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_BEETROOT_MEAD.get())
                .requires(Items.BEETROOT)
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_HONEY_MEAD.get())
                .requires(Items.HONEY_BOTTLE)
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_MAGMA_CREAM_MEAD.get())
                .requires(Items.MAGMA_CREAM)
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_PLUM_MEAD.get())
                .requires(COItems.PLUM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_CRIMSONBERRY_MEAD.get())
                .requires(COItems.CRIMSONBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_GOLDENBERRY_MEAD.get())
                .requires(COItems.GOLDENBERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_GRAPE_MEAD.get())
                .requires(COItems.GRAPES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.GRAIN.get())
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);



        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.APPLE_COCKTAIL.get())
                .requires(COTags.Items.APPLES)
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLACKBERRY_COCKTAIL.get())
                .requires(COItems.BLACKBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLUEBERRY_COCKTAIL.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANTALOUPE_COCKTAIL.get())
                .requires(COItems.CANTALOUPE_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CHERRY_COCKTAIL.get())
                .requires(COItems.CHERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRANBERRY_COCKTAIL.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MANGO_COCKTAIL.get())
                .requires(COItems.MANGO.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MELON_COCKTAIL.get())
                .requires(COItems.HONEYDEW_SLICE.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RASPBERRY_COCKTAIL.get())
                .requires(COItems.RASPBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STRAWBERRY_COCKTAIL.get())
                .requires(COItems.STRAWBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.WATERMELON_COCKTAIL.get())
                .requires(Items.MELON_SLICE)
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.PLUM_COCKTAIL.get())
                .requires(COItems.PLUM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRIMSONBERRY_COCKTAIL.get())
                .requires(COItems.CRIMSONBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GOLDENBERRY_COCKTAIL.get())
                .requires(COItems.GOLDENBERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GRAPE_COCKTAIL.get())
                .requires(COItems.GRAPES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COItems.COCONUT.get())
                .requires(COItems.LIME.get())
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);



        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.PUMPKIN_PIE)
                .requires(Items.PUMPKIN)
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.APPLE_PIE.get())
                .requires(COTags.Items.APPLES)
                .requires(COTags.Items.APPLES)
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLACKBERRY_PIE.get())
                .requires(COItems.BLACKBERRY.get())
                .requires(COItems.BLACKBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BLUEBERRY_PIE.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COItems.BLUEBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CHERRY_PIE.get())
                .requires(COItems.CHERRIES.get())
                .requires(COItems.CHERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRANBERRY_PIE.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COItems.CRANBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RASPBERRY_PIE.get())
                .requires(COItems.RASPBERRY.get())
                .requires(COItems.RASPBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STRAWBERRY_PIE.get())
                .requires(COItems.STRAWBERRY.get())
                .requires(COItems.STRAWBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.COCONUT_PIE.get())
                .requires(COItems.COCONUT.get())
                .requires(Items.COCOA_BEANS)
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BEETROOT_PIE.get())
                .requires(Items.BEETROOT)
                .requires(Items.BEETROOT)
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.KEY_LIME_PIE.get())
                .requires(COItems.LIME.get())
                .requires(COItems.LIME.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.PLUM_PIE.get())
                .requires(COItems.PLUM.get())
                .requires(COItems.PLUM.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CRIMSONBERRY_PIE.get())
                .requires(COItems.CRIMSONBERRY.get())
                .requires(COItems.CRIMSONBERRY.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GOLDENBERRY_PIE.get())
                .requires(COItems.GOLDENBERRIES.get())
                .requires(COItems.GOLDENBERRIES.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GOLDEN_RHUBARB_PIE.get())
                .requires(COItems.GOLDEN_RHUBARB.get())
                .requires(COItems.GOLDEN_RHUBARB.get())
                .requires(COTags.Items.SUGAR)
                .requires(COTags.Items.FLOUR)
                .requires(COTags.Items.EGG)
                .unlockedBy("has_sugar", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COTags.Items.SUGAR)
                        .build()))
                .save(pFinishedRecipeConsumer);



        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.BEEF_SAUSAGE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.MAKES_BEEF_SAUSAGE)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_mallet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MEAT_MALLET.get())
                        .build()))
                .save(pFinishedRecipeConsumer);
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(COItems.BEEF_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_BEEF_SAUSAGE.get(), 0.35F, 100)
                .unlockedBy("has_beef_sausage", has(COItems.BEEF_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_beef_smoking"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(COItems.BEEF_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_BEEF_SAUSAGE.get(), 0.35F, 200)
                .unlockedBy("has_beef_sausage", has(COItems.BEEF_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_beef_smelting"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(COItems.BEEF_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_BEEF_SAUSAGE.get(), 0.35F, 600)
                .unlockedBy("has_beef_sausage", has(COItems.BEEF_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_beef_campfire_cooking"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CHICKEN_SAUSAGE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.MAKES_CHICKEN_SAUSAGE)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_mallet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MEAT_MALLET.get())
                        .build()))
                .save(pFinishedRecipeConsumer);
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(COItems.CHICKEN_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_CHICKEN_SAUSAGE.get(), 0.35F, 100)
                .unlockedBy("has_chicken_sausage", has(COItems.CHICKEN_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_chicken_smoking"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(COItems.CHICKEN_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_CHICKEN_SAUSAGE.get(), 0.35F, 200)
                .unlockedBy("has_chicken_sausage", has(COItems.CHICKEN_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_chicken_smelting"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(COItems.CHICKEN_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_CHICKEN_SAUSAGE.get(), 0.35F, 600)
                .unlockedBy("has_chicken_sausage", has(COItems.CHICKEN_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_chicken_campfire_cooking"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.PORK_SAUSAGE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.MAKES_PORK_SAUSAGE)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_mallet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MEAT_MALLET.get())
                        .build()))
                .save(pFinishedRecipeConsumer);
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(COItems.PORK_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_PORK_SAUSAGE.get(), 0.35F, 100)
                .unlockedBy("has_pork_sausage", has(COItems.PORK_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_pork_smoking"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(COItems.PORK_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_PORK_SAUSAGE.get(), 0.35F, 200)
                .unlockedBy("has_pork_sausage", has(COItems.PORK_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_pork_smelting"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(COItems.PORK_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_PORK_SAUSAGE.get(), 0.35F, 600)
                .unlockedBy("has_pork_sausage", has(COItems.PORK_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_pork_campfire_cooking"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MUTTON_SAUSAGE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.MAKES_MUTTON_SAUSAGE)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_mallet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MEAT_MALLET.get())
                        .build()))
                .save(pFinishedRecipeConsumer);
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(COItems.MUTTON_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_MUTTON_SAUSAGE.get(), 0.35F, 100)
                .unlockedBy("has_mutton_sausage", has(COItems.MUTTON_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_mutton_smoking"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(COItems.MUTTON_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_MUTTON_SAUSAGE.get(), 0.35F, 200)
                .unlockedBy("has_mutton_sausage", has(COItems.MUTTON_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_mutton_smelting"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(COItems.MUTTON_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_MUTTON_SAUSAGE.get(), 0.35F, 600)
                .unlockedBy("has_mutton_sausage", has(COItems.MUTTON_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_mutton_campfire_cooking"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.FISH_SAUSAGE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.MAKES_FISH_SAUSAGE)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_mallet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MEAT_MALLET.get())
                        .build()))
                .save(pFinishedRecipeConsumer);
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(COItems.FISH_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_FISH_SAUSAGE.get(), 0.35F, 100)
                .unlockedBy("has_fish_sausage", has(COItems.FISH_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_fish_smoking"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(COItems.FISH_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_FISH_SAUSAGE.get(), 0.35F, 200)
                .unlockedBy("has_fish_sausage", has(COItems.FISH_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_fish_smelting"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(COItems.FISH_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_FISH_SAUSAGE.get(), 0.35F, 600)
                .unlockedBy("has_fish_sausage", has(COItems.FISH_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_fish_campfire_cooking"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GENERIC_SAUSAGE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.MAKES_GENERIC_SAUSAGE)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_mallet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MEAT_MALLET.get())
                        .build()))
                .save(pFinishedRecipeConsumer);
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(COItems.GENERIC_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_GENERIC_SAUSAGE.get(), 0.35F, 100)
                .unlockedBy("has_generic_sausage", has(COItems.GENERIC_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_generic_smoking"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(COItems.GENERIC_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_GENERIC_SAUSAGE.get(), 0.35F, 200)
                .unlockedBy("has_generic_sausage", has(COItems.GENERIC_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_generic_smelting"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(COItems.GENERIC_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_GENERIC_SAUSAGE.get(), 0.35F, 600)
                .unlockedBy("has_generic_sausage", has(COItems.GENERIC_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_generic_campfire_cooking"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.GAME_SAUSAGE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.MAKES_GAME_SAUSAGE)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_mallet", inventoryTrigger(ItemPredicate.Builder.item()
                        .of(COItems.MEAT_MALLET.get())
                        .build()))
                .save(pFinishedRecipeConsumer);
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(COItems.GAME_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_GAME_SAUSAGE.get(), 0.35F, 100)
                .unlockedBy("has_game_sausage", has(COItems.GAME_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_game_smoking"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(COItems.GAME_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_GAME_SAUSAGE.get(), 0.35F, 200)
                .unlockedBy("has_game_sausage", has(COItems.GAME_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_game_smelting"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(COItems.GAME_SAUSAGE.get()), RecipeCategory.MISC, COItems.COOKED_GAME_SAUSAGE.get(), 0.35F, 600)
                .unlockedBy("has_game_sausage", has(COItems.GAME_SAUSAGE.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_game_campfire_cooking"));

        SimpleCookingRecipeBuilder.smoking(Ingredient.of(COItems.TOFU.get()), RecipeCategory.MISC, COItems.COOKED_TOFU.get(), 0.35F, 100)
                .unlockedBy("has_tofu", has(COItems.TOFU.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_tofu_smoking"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(COItems.TOFU.get()), RecipeCategory.MISC, COItems.COOKED_TOFU.get(), 0.35F, 200)
                .unlockedBy("has_tofu", has(COItems.TOFU.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_tofu_smelting"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(COItems.TOFU.get()), RecipeCategory.MISC, COItems.COOKED_TOFU.get(), 0.35F, 600)
                .unlockedBy("has_tofu", has(COItems.TOFU.get())).save(pFinishedRecipeConsumer, new ResourceLocation("dragncrops", "cooked_tofu_campfire_cooking"));


    }
}