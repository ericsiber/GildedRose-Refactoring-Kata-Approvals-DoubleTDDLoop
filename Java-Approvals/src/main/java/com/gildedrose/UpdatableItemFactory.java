package com.gildedrose;

public class UpdatableItemFactory {
    public static SellableItem buildFrom(Item item) {
        if ("Backstage passes to a TAFKAL80ETC concert".equals(item.name)) {
            return new BackStagePasses(item);
        }
        return new AgedBrie(item);
    }
}
