package com.gildedrose;

import java.util.Arrays;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateItems() {
        Arrays.stream(items).forEach(this::updateItem);
    }

    private void updateItem(Item item) {

        if (item.name.equals("Sulfuras, Hand of Ragnaros")) {
            return;
        }

        updateSellIn(item);

        if (item.name.equals("Aged Brie")) {
            increaseQuality(item);
        }
        else if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
            increaseQuality(item);
            if (item.sellIn < 10) {
                increaseQuality(item);
                if (item.sellIn < 5) {
                    increaseQuality(item);
                }
            }
        } else {
            decreaseItemQuality(item);
        }


        if (item.name.equals("Aged Brie")) {
            if (isItemExpired(item)) {
                increaseQuality(item);
            }
        } else if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
            if (isItemExpired(item)) {
                item.quality = 0;
            }
        } else {
            if (isItemExpired(item)) {
                decreaseItemQuality(item);
            }
        }

    }

    private boolean isItemExpired(Item item) {
        return item.sellIn < 0;
    }

    private void updateSellIn(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    private void increaseQuality(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }

    private void decreaseItemQuality(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 1;
        }
    }
}
