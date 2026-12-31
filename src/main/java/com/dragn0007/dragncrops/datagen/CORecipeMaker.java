package com.dragn0007.dragncrops.datagen;

import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.blocks.COBlocks;
import com.dragn0007.dragncrops.items.COItems;
import com.dragn0007.dragncrops.util.COTags;
import com.dragn0007.dragnlivestock.items.LOItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

// all recipes except brewing (teapot/pot/winebarrel/distiller)
public class CORecipeMaker extends RecipeProvider implements IConditionBuilder {
    public CORecipeMaker(PackOutput output) {
        super(output);
    }

    // -- fruits --

    private record Fruit(String name, Ingredient ingredient) {
    }

    private static List<Fruit> fruits() {
        return List.of(
                new Fruit("apple", Ingredient.of(COTags.Items.APPLES)),
                new Fruit("blackberry", Ingredient.of(COItems.BLACKBERRY.get())),
                new Fruit("blueberry", Ingredient.of(COItems.BLUEBERRY.get())),
                new Fruit("cantaloupe", Ingredient.of(COItems.CANTALOUPE_SLICE.get())),
                new Fruit("cherry", Ingredient.of(COItems.CHERRIES.get())),
                new Fruit("cranberry", Ingredient.of(COItems.CRANBERRY.get())),
                new Fruit("mango", Ingredient.of(COItems.MANGO.get())),
                new Fruit("melon", Ingredient.of(COItems.HONEYDEW_SLICE.get())),
                new Fruit("raspberry", Ingredient.of(COItems.RASPBERRY.get())),
                new Fruit("strawberry", Ingredient.of(COItems.STRAWBERRY.get())),
                new Fruit("watermelon", Ingredient.of(Items.MELON_SLICE)),
                new Fruit("plum", Ingredient.of(COItems.PLUM.get())),
                new Fruit("crimsonberry", Ingredient.of(COItems.CRIMSONBERRY.get())),
                new Fruit("goldenberry", Ingredient.of(COItems.GOLDENBERRIES.get())),
                new Fruit("grape", Ingredient.of(COItems.GRAPES.get()))
        );
    }

    // fruit pies
    private static final Set<String> PIE_FRUITS = Set.of(
            "apple", "blackberry", "blueberry", "cherry", "cranberry", "raspberry", "strawberry",
            "plum", "crimsonberry", "goldenberry");

    @Override
    public void buildRecipes(Consumer<FinishedRecipe> out) {
        BrewingRecipeData.build(out);

        machines(out);
        toolsAndContainers(out);
        basics(out);
        breads(out);
        fruitTreats(out);
        pies(out);
        sausages(out);
    }

    // -- teapots, pots, wine barrels, distiller --

    private void machines(Consumer<FinishedRecipe> out) {
        teapot(out, COBlocks.DEEPSLATE_TEAPOT.get(), Items.COBBLED_DEEPSLATE, "has_deepslate");
        teapot(out, COBlocks.IRON_TEAPOT.get(), Items.IRON_INGOT, "has_iron");
        teapot(out, COBlocks.GOLD_TEAPOT.get(), Items.GOLD_INGOT, "has_gold");
        teapot(out, COBlocks.STONE_TEAPOT.get(), Items.STONE, "has_stone");
        teapot(out, COBlocks.TERRACOTTA_TEAPOT.get(), Items.TERRACOTTA, "has_terracotta");
        teapot(out, COBlocks.BLACK_TEAPOT.get(), Items.BLACK_TERRACOTTA, "has_terracotta");
        teapot(out, COBlocks.WHITE_TEAPOT.get(), Items.WHITE_TERRACOTTA, "has_terracotta");

        pot(out, COBlocks.DEEPSLATE_POT.get(), Items.COBBLED_DEEPSLATE, "has_deepslate");
        pot(out, COBlocks.STONE_POT.get(), Items.STONE, "has_stone");
        pot(out, COBlocks.IRON_POT.get(), Items.IRON_INGOT, "has_iron");
        pot(out, COBlocks.TERRACOTTA_POT.get(), Items.TERRACOTTA, "has_terracotta");

        wineBarrel(out, COBlocks.ACACIA_WINE_BARREL.get(), Items.ACACIA_PLANKS);
        wineBarrel(out, COBlocks.BIRCH_WINE_BARREL.get(), Items.BIRCH_PLANKS);
        wineBarrel(out, COBlocks.CHERRY_WINE_BARREL.get(), Items.CHERRY_PLANKS);
        wineBarrel(out, COBlocks.CRIMSON_WINE_BARREL.get(), Items.CRIMSON_PLANKS);
        wineBarrel(out, COBlocks.DARK_OAK_WINE_BARREL.get(), Items.DARK_OAK_PLANKS);
        wineBarrel(out, COBlocks.JUNGLE_WINE_BARREL.get(), Items.JUNGLE_PLANKS);
        wineBarrel(out, COBlocks.MANGROVE_WINE_BARREL.get(), Items.MANGROVE_PLANKS);
        wineBarrel(out, COBlocks.OAK_WINE_BARREL.get(), Items.OAK_PLANKS);
        wineBarrel(out, COBlocks.SPRUCE_WINE_BARREL.get(), Items.SPRUCE_PLANKS);
        wineBarrel(out, COBlocks.WARPED_WINE_BARREL.get(), Items.WARPED_PLANKS);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COBlocks.DISTILLER.get())
                .define('A', Items.COPPER_BLOCK)
                .define('B', Items.COPPER_INGOT)
                .pattern("BBB")
                .pattern(" AB")
                .unlockedBy("has_copper", has(Items.COPPER_BLOCK))
                .save(out);
    }

    private void teapot(Consumer<FinishedRecipe> out, ItemLike teapot, ItemLike material, String unlockName) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, teapot)
                .define('A', material)
                .pattern("AAA")
                .pattern(" AA")
                .unlockedBy(unlockName, has(material))
                .save(out);
    }

    private void pot(Consumer<FinishedRecipe> out, ItemLike pot, ItemLike material, String unlockName) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, pot)
                .define('A', material)
                .pattern("A A")
                .pattern("AAA")
                .unlockedBy(unlockName, has(material))
                .save(out);
    }

    private void wineBarrel(Consumer<FinishedRecipe> out, ItemLike barrel, ItemLike planks) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, barrel)
                .define('A', planks)
                .define('B', Items.IRON_NUGGET)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                .save(out);
    }

    // -- tools, cans, jars --

    private void toolsAndContainers(Consumer<FinishedRecipe> out) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.FLAIL.get())
                .define('A', ItemTags.PLANKS)
                .define('B', Items.STICK)
                .pattern("  B")
                .pattern(" BA")
                .pattern("B  ")
                .unlockedBy("has_wood", has(ItemTags.PLANKS))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.MEAT_MALLET.get())
                .define('A', Items.IRON_INGOT)
                .define('B', Items.STICK)
                .pattern(" AB")
                .pattern(" BA")
                .pattern("B  ")
                .unlockedBy("has_iron", has(Items.IRON_INGOT))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.EMPTY_CAN.get())
                .define('A', Items.IRON_INGOT)
                .define('B', Items.IRON_NUGGET)
                .pattern("B")
                .pattern("A")
                .unlockedBy("has_iron", has(Items.IRON_NUGGET))
                .save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, COItems.GLASS_JAR.get())
                .define('A', Items.GLASS)
                .pattern("A A")
                .pattern("AAA")
                .unlockedBy("has_glass", has(Items.GLASS))
                .save(out);

        // canned foods
        canned(out, COItems.CANNED_CARROTS.get(), Ingredient.of(COTags.Items.CARROTS), Ingredient.of(COTags.Items.HERBS));
        canned(out, COItems.CANNED_POTATOES.get(), Ingredient.of(COTags.Items.POTATOES), Ingredient.of(COTags.Items.HERBS));
        canned(out, COItems.CANNED_BEETS.get(), Ingredient.of(COTags.Items.BEETS), Ingredient.of(COTags.Items.HERBS));
        canned(out, COItems.CANNED_VEGETABLES.get(), Ingredient.of(COTags.Items.VEGETABLES), Ingredient.of(COItems.GARLIC.get()));
        canned(out, COItems.CANNED_FRUIT.get(), Ingredient.of(COTags.Items.FRUITS), Ingredient.of(COTags.Items.SUGAR));
        canned(out, COItems.CANNED_BEEF.get(), Ingredient.of(COTags.Items.RAW_BEEF), Ingredient.of(COItems.GARLIC.get()));
        canned(out, COItems.CANNED_MUSHROOMS.get(), Ingredient.of(COTags.Items.MUSHROOMS), Ingredient.of(COItems.GARLIC.get()));
    }

    private void canned(Consumer<FinishedRecipe> out, ItemLike result, Ingredient food, Ingredient seasoning) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, result)
                .requires(COItems.EMPTY_CAN.get())
                .requires(food).requires(food)
                .requires(seasoning)
                .unlockedBy("has_can", has(COItems.EMPTY_CAN.get()))
                .save(out);
    }

    // -- seeds, slices, flout, sugar, misc basics --

    private void basics(Consumer<FinishedRecipe> out) {

        // seeds/pit from item
        seeds(out, COItems.HONEYDEW_SEEDS.get(), COItems.HONEYDEW_SLICE.get(), "has_hnyd_slice");
        seeds(out, COItems.CANTALOUPE_SEEDS.get(), COItems.CANTALOUPE_SLICE.get(), "has_clpe_slice");
        seeds(out, COItems.RYE_SEEDS.get(), COItems.RYE.get(), "has_rye");
        seeds(out, COItems.CORN_SEEDS.get(), COItems.CORN.get(), "has_corn");
        seeds(out, COItems.RICE_SEEDS.get(), COItems.RICE.get(), "has_rice");
        seeds(out, COItems.RED_APPLE_SEEDS.get(), Items.APPLE, "has_apple");
        seeds(out, COItems.YELLOW_APPLE_SEEDS.get(), COItems.YELLOW_APPLE.get(), "has_apple");
        seeds(out, COItems.GREEN_APPLE_SEEDS.get(), COItems.GREEN_APPLE.get(), "has_apple");
        seeds(out, COItems.MANGO_PIT.get(), COItems.MANGO.get(), "has_mango");
        seeds(out, COItems.LIME_SEEDS.get(), COItems.LIME.get(), "has_lime");
        seeds(out, COItems.CHERRY_PIT.get(), COItems.CHERRIES.get(), "has_cherries");
        seeds(out, COItems.PLUM_PIT.get(), COItems.PLUM.get(), "has_plum");
        seeds(out, Items.WHEAT_SEEDS, Items.WHEAT, "has_wheat");
        seeds(out, COItems.THORN_BARLEY_SEEDS.get(), COItems.THORN_BARLEY.get(), "has_thorn_barley");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.HONEYDEW_SLICE.get(), 4)
                .requires(COItems.HONEYDEW.get())
                .unlockedBy("has_hnyd", has(COItems.HONEYDEW.get()))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CANTALOUPE_SLICE.get(), 4)
                .requires(COItems.CANTALOUPE.get())
                .unlockedBy("has_clpe", has(COItems.CANTALOUPE.get()))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.FLOUR.get(), 2)
                .requires(COItems.GRAIN.get())
                .unlockedBy("has_grain", has(COItems.GRAIN.get()))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.SUGAR, 2)
                .requires(COItems.SUGAR_BEET.get())
                .unlockedBy("has_sugar_beet", has(COItems.SUGAR_BEET.get()))
                .save(out, new ResourceLocation(CropOverhaul.MODID, "sugar_from_sugar_beet"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.SUGAR, 3)
                .requires(Items.HONEY_BOTTLE)
                .unlockedBy("has_honey", has(Items.HONEY_BOTTLE))
                .save(out, new ResourceLocation(CropOverhaul.MODID, "sugar_from_honey_bottle"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MASH.get(), 8)
                .requires(COItems.GRAIN.get(), 3)
                .requires(COTags.Items.WATER)
                .unlockedBy("has_grain", has(COItems.GRAIN.get()))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.TOFU.get())
                .requires(COItems.SOYBEAN.get(), 4)
                .unlockedBy("has_soybean", has(COItems.SOYBEAN.get()))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RICE_CAKE.get())
                .requires(COTags.Items.RICE)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_rice", has(COTags.Items.RICE))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.PEANUT_BUTTER.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COItems.PEANUT.get())
                .requires(COItems.PEANUT.get())
                .unlockedBy("has_peanut", has(COItems.PEANUT.get()))
                .save(out);

        // nigiri
        nigiri(out, COItems.OMELETTE_NIGIRI.get(), Ingredient.of(COTags.Items.EGG));
        nigiri(out, COItems.COD_NIGIRI.get(), Ingredient.of(COTags.Items.COD));
        nigiri(out, COItems.SALMON_NIGIRI.get(), Ingredient.of(COTags.Items.SALMON));
        nigiri(out, COItems.FUGU_NIGIRI.get(), Ingredient.of(COTags.Items.PUFFERFISH));
        nigiri(out, COItems.TROPICAL_NIGIRI.get(), Ingredient.of(COTags.Items.TROPICAL_FISH));

        // pastes
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.FRUIT_PASTE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.FRUITS).requires(COTags.Items.FRUITS)
                .unlockedBy("has_mallet", has(COItems.MEAT_MALLET.get()))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.MUSHROOM_PASTE.get())
                .requires(COItems.MEAT_MALLET.get())
                .requires(COTags.Items.MUSHROOMS).requires(COTags.Items.MUSHROOMS)
                .unlockedBy("has_mallet", has(COItems.MEAT_MALLET.get()))
                .save(out);

        // jars
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.UNFERMENTED_PICKLES.get())
                .requires(COItems.GLASS_JAR.get())
                .requires(COItems.CUCUMBER.get(), 2)
                .requires(COItems.GARLIC.get())
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_jar", has(COItems.GLASS_JAR.get()))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STOCK.get())
                .requires(COItems.GLASS_JAR.get())
                .requires(Items.BONE, 2)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_jar", has(COItems.GLASS_JAR.get()))
                .save(out, new ResourceLocation(CropOverhaul.MODID, "stock_from_bones"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.STOCK.get())
                .requires(COItems.GLASS_JAR.get())
                .requires(COTags.Items.VEGETABLES).requires(COTags.Items.VEGETABLES)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_jar", has(COItems.GLASS_JAR.get()))
                .save(out, new ResourceLocation(CropOverhaul.MODID, "stock_from_vegetables"));
    }

    private void seeds(Consumer<FinishedRecipe> out, ItemLike seeds, ItemLike from, String unlockName) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, seeds)
                .requires(from)
                .unlockedBy(unlockName, has(from))
                .save(out);
    }

    private void nigiri(Consumer<FinishedRecipe> out, ItemLike nigiri, Ingredient topping) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, nigiri)
                .define('A', topping)
                .define('B', COTags.Items.RICE)
                .pattern("A")
                .pattern("B")
                .unlockedBy("has_rice", has(COTags.Items.RICE))
                .save(out);
    }

    // -- breads --

    private void breads(Consumer<FinishedRecipe> out) {

        // 3 grain/veg, 1 flour
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RICE_BREAD.get())
                .requires(COItems.RICE.get(), 3)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", has(COTags.Items.SUGAR))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.CORN_BREAD.get())
                .requires(COItems.CORN.get(), 3)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", has(COTags.Items.SUGAR))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.POTATO_BREAD.get())
                .requires(COTags.Items.POTATOES).requires(COTags.Items.POTATOES).requires(COTags.Items.POTATOES)
                .requires(COTags.Items.FLOUR)
                .unlockedBy("has_sugar", has(COTags.Items.SUGAR))
                .save(out);

        // 2 filling, 2 flour, 1 sugar
        sweetBread(out, COItems.BLUEBERRY_BREAD.get(), Ingredient.of(COItems.BLUEBERRY.get()));
        sweetBread(out, COItems.CRANBERRY_BREAD.get(), Ingredient.of(COItems.CRANBERRY.get()));
        sweetBread(out, COItems.NUT_BREAD.get(), Ingredient.of(COTags.Items.NUTS));

        // 3 grain
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.RYE_BREAD.get())
                .requires(COItems.RYE.get(), 3)
                .unlockedBy("has_rye", has(COItems.RYE.get()))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.THORN_BARLEY_BREAD.get())
                .requires(COItems.THORN_BARLEY.get(), 3)
                .unlockedBy("has_thorn_barley", has(COItems.THORN_BARLEY.get()))
                .save(out);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, COItems.WHITE_BREAD.get())
                .requires(COTags.Items.FLOUR).requires(COTags.Items.FLOUR).requires(COTags.Items.FLOUR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", has(COTags.Items.SUGAR))
                .save(out);
    }

    private void sweetBread(Consumer<FinishedRecipe> out, ItemLike bread, Ingredient filling) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, bread)
                .requires(filling).requires(filling)
                .requires(COTags.Items.FLOUR).requires(COTags.Items.FLOUR)
                .requires(COTags.Items.SUGAR)
                .unlockedBy("has_sugar", has(COTags.Items.SUGAR))
                .save(out);
    }

    // -- sweets, cocktails, meads --

    private void fruitTreats(Consumer<FinishedRecipe> out) {
        for (Fruit fruit : fruits()) {
            String name = fruit.name();
            Ingredient jam = Ingredient.of(item(name + "_jam"));

            // jam
            sugary(out, item(name + "_jam"), fruit.ingredient(), fruit.ingredient(), sugar(), sugar());

            // candy
            sugary(out, item(name + "_candy"), fruit.ingredient(), sugar());

            // tart
            sugary(out, item(name + "_tart"), jam, sugar(), Ingredient.of(COTags.Items.FLOUR));

            // gelatin
            sugary(out, item(name + "_gelatin"), jam, fruit.ingredient(), sugar(), sugar());

            // cocktail
            sugary(out, item(name + "_cocktail"), fruit.ingredient(), sugar(),
                    Ingredient.of(COItems.COCONUT.get()), Ingredient.of(COItems.LIME.get()));

            // unfermented fruit mead
            mead(out, item("unfermented_" + name + "_mead"), fruit.ingredient());

            // pbj
            sugary(out, item(name + "_pbj"), jam, Ingredient.of(COItems.PEANUT_BUTTER.get()), Ingredient.of(COItems.WHITE_BREAD.get()));
        }

        // unfermented misc mead
        mead(out, COItems.UNFERMENTED_BEETROOT_MEAD.get(), Ingredient.of(Items.BEETROOT));
        mead(out, COItems.UNFERMENTED_HONEY_MEAD.get(), Ingredient.of(Items.HONEY_BOTTLE));
        mead(out, COItems.UNFERMENTED_MAGMA_CREAM_MEAD.get(), Ingredient.of(Items.MAGMA_CREAM));
    }

    private void mead(Consumer<FinishedRecipe> out, ItemLike mead, Ingredient flavour) {
        sugary(out, mead, flavour, sugar(), Ingredient.of(COItems.GRAIN.get()), Ingredient.of(Items.HONEY_BOTTLE));
    }

    // -- other pies --

    private void pies(Consumer<FinishedRecipe> out) {
        for (Fruit fruit : fruits()) {
            if (PIE_FRUITS.contains(fruit.name())) {
                pie(out, item(fruit.name() + "_pie"), fruit.ingredient(), fruit.ingredient());
            }
        }
        pie(out, COItems.BEETROOT_PIE.get(), Ingredient.of(Items.BEETROOT), Ingredient.of(Items.BEETROOT));
        pie(out, COItems.KEY_LIME_PIE.get(), Ingredient.of(COItems.LIME.get()), Ingredient.of(COItems.LIME.get()));
        pie(out, COItems.GOLDEN_RHUBARB_PIE.get(), Ingredient.of(COItems.GOLDEN_RHUBARB.get()), Ingredient.of(COItems.GOLDEN_RHUBARB.get()));
        pie(out, COItems.COCONUT_PIE.get(), Ingredient.of(COItems.COCONUT.get()), Ingredient.of(Items.COCOA_BEANS));

        // pumpkin pie (vanilla)
        sugary(out, Items.PUMPKIN_PIE, Ingredient.of(Items.PUMPKIN), sugar(),
                Ingredient.of(COTags.Items.FLOUR), Ingredient.of(COTags.Items.EGG));
    }

    // generic pie (2 fillings, sugar, flour, egg)
    private void pie(Consumer<FinishedRecipe> out, ItemLike pie, Ingredient filling1, Ingredient filling2) {
        sugary(out, pie, filling1, filling2, sugar(),
                Ingredient.of(COTags.Items.FLOUR), Ingredient.of(COTags.Items.EGG));
    }

    // -- sausages + cooking --

    private void sausages(Consumer<FinishedRecipe> out) {
        sausage(out, "beef", COItems.BEEF_SAUSAGE.get(), COItems.COOKED_BEEF_SAUSAGE.get(), COTags.Items.MAKES_BEEF_SAUSAGE);
        sausage(out, "chicken", COItems.CHICKEN_SAUSAGE.get(), COItems.COOKED_CHICKEN_SAUSAGE.get(), COTags.Items.MAKES_CHICKEN_SAUSAGE);
        sausage(out, "pork", COItems.PORK_SAUSAGE.get(), COItems.COOKED_PORK_SAUSAGE.get(), COTags.Items.MAKES_PORK_SAUSAGE);
        sausage(out, "mutton", COItems.MUTTON_SAUSAGE.get(), COItems.COOKED_MUTTON_SAUSAGE.get(), COTags.Items.MAKES_MUTTON_SAUSAGE);
        sausage(out, "fish", COItems.FISH_SAUSAGE.get(), COItems.COOKED_FISH_SAUSAGE.get(), COTags.Items.MAKES_FISH_SAUSAGE);
        sausage(out, "generic", COItems.GENERIC_SAUSAGE.get(), COItems.COOKED_GENERIC_SAUSAGE.get(), COTags.Items.MAKES_GENERIC_SAUSAGE);
        sausage(out, "game", COItems.GAME_SAUSAGE.get(), COItems.COOKED_GAME_SAUSAGE.get(), COTags.Items.MAKES_GAME_SAUSAGE);

        cookEveryWay(out, "tofu", COItems.TOFU.get(), COItems.COOKED_TOFU.get(), "has_tofu");
    }

    // raw sausage
    private void sausage(Consumer<FinishedRecipe> out, String meat, ItemLike raw, ItemLike cooked,
                         TagKey<Item> makesIt) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, raw)
                .requires(COItems.MEAT_MALLET.get())
                .requires(makesIt)
                .requires(COTags.Items.HERBS)
                .unlockedBy("has_mallet", has(COItems.MEAT_MALLET.get()))
                .save(out);

        cookEveryWay(out, meat, raw, cooked, "has_" + meat + "_sausage");
    }

    // smoker, furnace, campfire
    private void cookEveryWay(Consumer<FinishedRecipe> out, String name, ItemLike raw, ItemLike cooked, String unlockName) {
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(raw), RecipeCategory.MISC, cooked, 0.35F, 100)
                .unlockedBy(unlockName, has(raw))
                .save(out, new ResourceLocation(CropOverhaul.MODID, "cooked_" + name + "_smoking"));
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(raw), RecipeCategory.MISC, cooked, 0.35F, 200)
                .unlockedBy(unlockName, has(raw))
                .save(out, new ResourceLocation(CropOverhaul.MODID, "cooked_" + name + "_smelting"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(raw), RecipeCategory.MISC, cooked, 0.35F, 600)
                .unlockedBy(unlockName, has(raw))
                .save(out, new ResourceLocation(CropOverhaul.MODID, "cooked_" + name + "_campfire_cooking"));
    }

    // -- util --

    // shapeless sugar unlock recipe
    private void sugary(Consumer<FinishedRecipe> out, ItemLike result, Ingredient... ingredients) {
        ShapelessRecipeBuilder builder = ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, result);
        for (Ingredient ingredient : ingredients) {
            builder.requires(ingredient);
        }
        builder.unlockedBy("has_sugar", has(COTags.Items.SUGAR)).save(out);
    }

    // sugar ..
    private static Ingredient sugar() {
        return Ingredient.of(COTags.Items.SUGAR);
    }

    // typo finder 9000
    private static Item item(String name) {
        Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(CropOverhaul.MODID, name));
        if (item == null || item == Items.AIR) {
            throw new IllegalStateException("No item called " + CropOverhaul.MODID + ":" + name);
        }
        return item;
    }
}