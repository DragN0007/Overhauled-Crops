package com.dragn0007.dragncrops.util;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public enum Fruits {
    APPLE(COTags.Items.APPLES),
    BLACKBERRY(COTags.Items.BLACKBERRIES),
    BLUEBERRY(COTags.Items.BLUEBERRIES),
    CANTALOUPE(COTags.Items.CANTALOUPES),
    CHERRY(COTags.Items.CHERRIES),
    CRANBERRY(COTags.Items.CRANBERRIES),
    MANGO(COTags.Items.MANGOES),
    MELON(COTags.Items.HONEYDEWS),
    RASPBERRY(COTags.Items.RASPBERRIES),
    STRAWBERRY(COTags.Items.STRAWBERRIES),
    WATERMELON(COTags.Items.WATERMELONS),
    PLUM(COTags.Items.PLUMS),
    CRIMSONBERRY(COTags.Items.CRIMSONBERRIES),
    GOLDENBERRY(COTags.Items.GOLDENBERRIES),
    GRAPE(COTags.Items.GRAPES);

    public final TagKey<Item> item;

    Fruits(TagKey<Item> item) {
        this.item = item;
    }
}
