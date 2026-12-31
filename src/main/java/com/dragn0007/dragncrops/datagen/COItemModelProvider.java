package com.dragn0007.dragncrops.datagen;

import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.items.COItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class COItemModelProvider extends ItemModelProvider {
    public COItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CropOverhaul.MODID, existingFileHelper);
    }

    @Override
    public void registerModels() {
        simpleItem(COItems.CROP_OVERHAUL);

        simpleItem(COItems.YELLOW_APPLE);
        simpleItem(COItems.GREEN_APPLE);
        simpleItem(COItems.YELLOW_CARROT);
        simpleItem(COItems.PURPLE_CARROT);
        simpleItem(COItems.RED_POTATO);
        simpleItem(COItems.PURPLE_POTATO);
        simpleItem(COItems.CORN);
        simpleItem(COItems.RICE);
        simpleItem(COItems.RYE);
        simpleItem(COItems.THORN_BARLEY);
        simpleItem(COItems.CANTALOUPE_SLICE);
        simpleItem(COItems.HONEYDEW_SLICE);
        simpleItem(COItems.CANTALOUPE);
        simpleItem(COItems.HONEYDEW);
        simpleItem(COItems.BLACKBERRY);
        simpleItem(COItems.BLUEBERRY);
        simpleItem(COItems.RASPBERRY);
        simpleItem(COItems.CRANBERRY);
        simpleItem(COItems.STRAWBERRY);
        simpleItem(COItems.CRIMSONBERRY);
        simpleItem(COItems.GOLDENBERRIES);
        simpleItem(COItems.PEANUT);
        simpleItem(COItems.CUCUMBER);
        simpleItem(COItems.GOLDEN_RHUBARB);
        simpleItem(COItems.GARLIC);
        simpleItem(COItems.SUGAR_BEET);
        simpleItem(COItems.NETHER_BEET);
        simpleItem(COItems.SOYBEAN);
        simpleItem(COItems.CHERRIES);
        simpleItem(COItems.MANGO);
        simpleItem(COItems.COCONUT);
        simpleItem(COItems.LIME);
        simpleItem(COItems.PLUM);
        simpleItem(COItems.CILANTRO);
        simpleItem(COItems.OREGANO);
        simpleItem(COItems.ROSEMARY);
        simpleItem(COItems.ASHERB);
        simpleItem(COItems.TEA_LEAF);
        simpleItem(COItems.GRAPES);
        simpleItem(COItems.PUFFBALL_MUSHROOM);

        simpleItem(COItems.CORN_SEEDS);
        simpleItem(COItems.RICE_SEEDS);
        simpleItem(COItems.RYE_SEEDS);
        simpleItem(COItems.CANTALOUPE_SEEDS);
        simpleItem(COItems.HONEYDEW_SEEDS);
        simpleItem(COItems.RED_APPLE_SEEDS);
        simpleItem(COItems.YELLOW_APPLE_SEEDS);
        simpleItem(COItems.GREEN_APPLE_SEEDS);
        simpleItem(COItems.THORN_BARLEY_SEEDS);
        simpleItem(COItems.LIME_SEEDS);
        simpleItem(COItems.MANGO_PIT);
        simpleItem(COItems.CHERRY_PIT);
        simpleItem(COItems.PLUM_PIT);

        simpleItem(COItems.FLAIL);
        simpleItem(COItems.EMPTY_CAN);
        simpleItem(COItems.GLASS_JAR);
        simpleItem(COItems.MEAT_MALLET);

        simpleItem(COItems.GRAIN);
        simpleItem(COItems.FLOUR);
        simpleItem(COItems.MASH);
        simpleItem(COItems.TOFU);
        simpleItem(COItems.COOKED_TOFU);
        simpleItem(COItems.FRUIT_PASTE);
        simpleItem(COItems.MUSHROOM_PASTE);
        simpleItem(COItems.PEANUT_BUTTER);

        simpleItem(COItems.COD_NIGIRI);
        simpleItem(COItems.FUGU_NIGIRI);
        simpleItem(COItems.OMELETTE_NIGIRI);
        simpleItem(COItems.TROPICAL_NIGIRI);
        simpleItem(COItems.SALMON_NIGIRI);
        simpleItem(COItems.RICE_PUDDING);
        simpleItem(COItems.RICE_CAKE);
        simpleItem(COItems.EGG_FRIED_RICE);
        simpleItem(COItems.MEAT_FRIED_RICE);
        simpleItem(COItems.VEGETABLE_FRIED_RICE);

        simpleItem(COItems.BLUEBERRY_BREAD);
        simpleItem(COItems.CRANBERRY_BREAD);
        simpleItem(COItems.CORN_BREAD);
        simpleItem(COItems.NUT_BREAD);
        simpleItem(COItems.POTATO_BREAD);
        simpleItem(COItems.RICE_BREAD);
        simpleItem(COItems.RYE_BREAD);
        simpleItem(COItems.WHITE_BREAD);
        simpleItem(COItems.THORN_BARLEY_BREAD);

        simpleItem(COItems.CANNED_CARROTS);
        simpleItem(COItems.CANNED_POTATOES);
        simpleItem(COItems.CANNED_BEETS);
        simpleItem(COItems.CANNED_VEGETABLES);
        simpleItem(COItems.CANNED_FRUIT);
        simpleItem(COItems.CANNED_BEEF);
        simpleItem(COItems.CANNED_MUSHROOMS);

        simpleItem(COItems.UNFERMENTED_PICKLES);
        simpleItem(COItems.FERMENTED_PICKLES);
        simpleItem(COItems.STOCK);
        simpleItem(COItems.CREAM_SOUP);
        simpleItem(COItems.VEGETABLE_SOUP);
        simpleItem(COItems.VEGETABLE_CREAM_SOUP);
        simpleItem(COItems.MEAT_AND_VEGETABLE_STEW);
        simpleItem(COItems.MEAT_AND_VEGETABLE_CREAM_SOUP);
        simpleItem(COItems.MUSHROOM_SOUP);
        simpleItem(COItems.MUSHROOM_CREAM_SOUP);
        simpleItem(COItems.HERB_SOUP);
        simpleItem(COItems.HERB_CREAM_SOUP);

        simpleItem(COItems.BEEF_SAUSAGE);
        simpleItem(COItems.DRIED_BEEF_SAUSAGE);
        simpleItem(COItems.COOKED_BEEF_SAUSAGE);
        simpleItem(COItems.CHICKEN_SAUSAGE);
        simpleItem(COItems.DRIED_CHICKEN_SAUSAGE);
        simpleItem(COItems.COOKED_CHICKEN_SAUSAGE);
        simpleItem(COItems.PORK_SAUSAGE);
        simpleItem(COItems.DRIED_PORK_SAUSAGE);
        simpleItem(COItems.COOKED_PORK_SAUSAGE);
        simpleItem(COItems.MUTTON_SAUSAGE);
        simpleItem(COItems.DRIED_MUTTON_SAUSAGE);
        simpleItem(COItems.COOKED_MUTTON_SAUSAGE);
        simpleItem(COItems.FISH_SAUSAGE);
        simpleItem(COItems.DRIED_FISH_SAUSAGE);
        simpleItem(COItems.COOKED_FISH_SAUSAGE);
        simpleItem(COItems.GENERIC_SAUSAGE);
        simpleItem(COItems.DRIED_GENERIC_SAUSAGE);
        simpleItem(COItems.COOKED_GENERIC_SAUSAGE);
        simpleItem(COItems.GAME_SAUSAGE);
        simpleItem(COItems.DRIED_GAME_SAUSAGE);
        simpleItem(COItems.COOKED_GAME_SAUSAGE);

        simpleItem(COItems.MUSHROOM_JERKY);
        simpleItem(COItems.FRUIT_JERKY);

        simpleItem(COItems.APPLE_JAM);
        simpleItem(COItems.BLACKBERRY_JAM);
        simpleItem(COItems.BLUEBERRY_JAM);
        simpleItem(COItems.CANTALOUPE_JAM);
        simpleItem(COItems.CHERRY_JAM);
        simpleItem(COItems.CRANBERRY_JAM);
        simpleItem(COItems.CRIMSONBERRY_JAM);
        simpleItem(COItems.GOLDENBERRY_JAM);
        simpleItem(COItems.MANGO_JAM);
        simpleItem(COItems.MELON_JAM);
        simpleItem(COItems.PLUM_JAM);
        simpleItem(COItems.RASPBERRY_JAM);
        simpleItem(COItems.STRAWBERRY_JAM);
        simpleItem(COItems.WATERMELON_JAM);
        simpleItem(COItems.GRAPE_JAM);

        simpleItem(COItems.APPLE_TART);
        simpleItem(COItems.BLACKBERRY_TART);
        simpleItem(COItems.BLUEBERRY_TART);
        simpleItem(COItems.CANTALOUPE_TART);
        simpleItem(COItems.CHERRY_TART);
        simpleItem(COItems.CRANBERRY_TART);
        simpleItem(COItems.CRIMSONBERRY_TART);
        simpleItem(COItems.GOLDENBERRY_TART);
        simpleItem(COItems.MANGO_TART);
        simpleItem(COItems.MELON_TART);
        simpleItem(COItems.PLUM_TART);
        simpleItem(COItems.RASPBERRY_TART);
        simpleItem(COItems.STRAWBERRY_TART);
        simpleItem(COItems.WATERMELON_TART);
        simpleItem(COItems.GRAPE_TART);

        simpleItem(COItems.APPLE_CANDY);
        simpleItem(COItems.BLACKBERRY_CANDY);
        simpleItem(COItems.BLUEBERRY_CANDY);
        simpleItem(COItems.CANTALOUPE_CANDY);
        simpleItem(COItems.CHERRY_CANDY);
        simpleItem(COItems.CRANBERRY_CANDY);
        simpleItem(COItems.CRIMSONBERRY_CANDY);
        simpleItem(COItems.GOLDENBERRY_CANDY);
        simpleItem(COItems.MANGO_CANDY);
        simpleItem(COItems.MELON_CANDY);
        simpleItem(COItems.PLUM_CANDY);
        simpleItem(COItems.RASPBERRY_CANDY);
        simpleItem(COItems.STRAWBERRY_CANDY);
        simpleItem(COItems.WATERMELON_CANDY);
        simpleItem(COItems.GRAPE_CANDY);

        simpleItem(COItems.APPLE_GELATIN);
        simpleItem(COItems.BLACKBERRY_GELATIN);
        simpleItem(COItems.BLUEBERRY_GELATIN);
        simpleItem(COItems.CANTALOUPE_GELATIN);
        simpleItem(COItems.CHERRY_GELATIN);
        simpleItem(COItems.CRANBERRY_GELATIN);
        simpleItem(COItems.CRIMSONBERRY_GELATIN);
        simpleItem(COItems.GOLDENBERRY_GELATIN);
        simpleItem(COItems.MANGO_GELATIN);
        simpleItem(COItems.MELON_GELATIN);
        simpleItem(COItems.PLUM_GELATIN);
        simpleItem(COItems.RASPBERRY_GELATIN);
        simpleItem(COItems.STRAWBERRY_GELATIN);
        simpleItem(COItems.WATERMELON_GELATIN);
        simpleItem(COItems.GRAPE_GELATIN);

        simpleItem(COItems.APPLE_PBJ);
        simpleItem(COItems.BLACKBERRY_PBJ);
        simpleItem(COItems.BLUEBERRY_PBJ);
        simpleItem(COItems.CANTALOUPE_PBJ);
        simpleItem(COItems.CHERRY_PBJ);
        simpleItem(COItems.CRANBERRY_PBJ);
        simpleItem(COItems.CRIMSONBERRY_PBJ);
        simpleItem(COItems.GOLDENBERRY_PBJ);
        simpleItem(COItems.MANGO_PBJ);
        simpleItem(COItems.MELON_PBJ);
        simpleItem(COItems.PLUM_PBJ);
        simpleItem(COItems.RASPBERRY_PBJ);
        simpleItem(COItems.STRAWBERRY_PBJ);
        simpleItem(COItems.WATERMELON_PBJ);
        simpleItem(COItems.GRAPE_PBJ);

        simpleItem(COItems.APPLE_COCKTAIL);
        simpleItem(COItems.BLACKBERRY_COCKTAIL);
        simpleItem(COItems.BLUEBERRY_COCKTAIL);
        simpleItem(COItems.CANTALOUPE_COCKTAIL);
        simpleItem(COItems.CHERRY_COCKTAIL);
        simpleItem(COItems.CRANBERRY_COCKTAIL);
        simpleItem(COItems.CRIMSONBERRY_COCKTAIL);
        simpleItem(COItems.GOLDENBERRY_COCKTAIL);
        simpleItem(COItems.MANGO_COCKTAIL);
        simpleItem(COItems.MELON_COCKTAIL);
        simpleItem(COItems.PLUM_COCKTAIL);
        simpleItem(COItems.RASPBERRY_COCKTAIL);
        simpleItem(COItems.STRAWBERRY_COCKTAIL);
        simpleItem(COItems.WATERMELON_COCKTAIL);
        simpleItem(COItems.GRAPE_COCKTAIL);

        simpleItem(COItems.APPLE_PIE);
        simpleItem(COItems.BLACKBERRY_PIE);
        simpleItem(COItems.BLUEBERRY_PIE);
        simpleItem(COItems.CHERRY_PIE);
        simpleItem(COItems.CRANBERRY_PIE);
        simpleItem(COItems.CRIMSONBERRY_PIE);
        simpleItem(COItems.GOLDENBERRY_PIE);
        simpleItem(COItems.GOLDEN_RHUBARB_PIE);
        simpleItem(COItems.PLUM_PIE);
        simpleItem(COItems.RASPBERRY_PIE);
        simpleItem(COItems.STRAWBERRY_PIE);
        simpleItem(COItems.COCONUT_PIE);
        simpleItem(COItems.BEETROOT_PIE);
        simpleItem(COItems.KEY_LIME_PIE);

        simpleItem(COItems.TEA);
        simpleItem(COItems.APPLE_TEA);
        simpleItem(COItems.BLACKBERRY_TEA);
        simpleItem(COItems.BLUEBERRY_TEA);
        simpleItem(COItems.CANTALOUPE_TEA);
        simpleItem(COItems.CHERRY_TEA);
        simpleItem(COItems.CRANBERRY_TEA);
        simpleItem(COItems.CRIMSONBERRY_TEA);
        simpleItem(COItems.GOLDENBERRY_TEA);
        simpleItem(COItems.MANGO_TEA);
        simpleItem(COItems.MELON_TEA);
        simpleItem(COItems.PLUM_TEA);
        simpleItem(COItems.RASPBERRY_TEA);
        simpleItem(COItems.STRAWBERRY_TEA);
        simpleItem(COItems.WATERMELON_TEA);
        simpleItem(COItems.GRAPE_TEA);

        simpleItem(COItems.APPLE_WINE);
        simpleItem(COItems.BLACKBERRY_WINE);
        simpleItem(COItems.BLUEBERRY_WINE);
        simpleItem(COItems.CANTALOUPE_WINE);
        simpleItem(COItems.CHERRY_WINE);
        simpleItem(COItems.CRANBERRY_WINE);
        simpleItem(COItems.CRIMSONBERRY_WINE);
        simpleItem(COItems.GOLDENBERRY_WINE);
        simpleItem(COItems.MANGO_WINE);
        simpleItem(COItems.MELON_WINE);
        simpleItem(COItems.PLUM_WINE);
        simpleItem(COItems.RASPBERRY_WINE);
        simpleItem(COItems.STRAWBERRY_WINE);
        simpleItem(COItems.WATERMELON_WINE);
        simpleItem(COItems.GRAPE_WINE);

        simpleItem(COItems.APPLE_MOONSHINE);
        simpleItem(COItems.BLACKBERRY_MOONSHINE);
        simpleItem(COItems.BLUEBERRY_MOONSHINE);
        simpleItem(COItems.CANTALOUPE_MOONSHINE);
        simpleItem(COItems.CHERRY_MOONSHINE);
        simpleItem(COItems.CRANBERRY_MOONSHINE);
        simpleItem(COItems.CRIMSONBERRY_MOONSHINE);
        simpleItem(COItems.GOLDENBERRY_MOONSHINE);
        simpleItem(COItems.MANGO_MOONSHINE);
        simpleItem(COItems.MELON_MOONSHINE);
        simpleItem(COItems.PLUM_MOONSHINE);
        simpleItem(COItems.RASPBERRY_MOONSHINE);
        simpleItem(COItems.STRAWBERRY_MOONSHINE);
        simpleItem(COItems.WATERMELON_MOONSHINE);
        simpleItem(COItems.GRAPE_MOONSHINE);

        simpleItem(COItems.APPLE_MEAD);
        simpleItem(COItems.BLACKBERRY_MEAD);
        simpleItem(COItems.BLUEBERRY_MEAD);
        simpleItem(COItems.CANTALOUPE_MEAD);
        simpleItem(COItems.CHERRY_MEAD);
        simpleItem(COItems.CRANBERRY_MEAD);
        simpleItem(COItems.CRIMSONBERRY_MEAD);
        simpleItem(COItems.GOLDENBERRY_MEAD);
        simpleItem(COItems.MANGO_MEAD);
        simpleItem(COItems.MELON_MEAD);
        simpleItem(COItems.PLUM_MEAD);
        simpleItem(COItems.RASPBERRY_MEAD);
        simpleItem(COItems.STRAWBERRY_MEAD);
        simpleItem(COItems.WATERMELON_MEAD);
        simpleItem(COItems.HONEY_MEAD);
        simpleItem(COItems.MAGMA_CREAM_MEAD);
        simpleItem(COItems.BEETROOT_MEAD);
        simpleItem(COItems.GRAPE_MEAD);

        advancedItem(COItems.UNFERMENTED_APPLE_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_BLACKBERRY_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_BLUEBERRY_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_CANTALOUPE_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_CHERRY_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_CRANBERRY_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_CRIMSONBERRY_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_GOLDENBERRY_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_MANGO_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_MELON_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_RASPBERRY_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_PLUM_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_STRAWBERRY_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_WATERMELON_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_HONEY_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_MAGMA_CREAM_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_BEETROOT_MEAD, "unfermented_mead");
        advancedItem(COItems.UNFERMENTED_GRAPE_MEAD, "unfermented_mead");
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(CropOverhaul.MODID,"item/" + item.getId().getPath()));
    }

    private ItemModelBuilder simpleBlockSpriteItem(RegistryObject<net.minecraft.world.level.block.Block> block) {
        return withExistingParent(block.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(CropOverhaul.MODID,"item/" + block.getId().getPath()));
    }

    private ItemModelBuilder advancedItem(RegistryObject<Item> item, String getTextureName) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(CropOverhaul.MODID,"item/" + getTextureName));
    }
}