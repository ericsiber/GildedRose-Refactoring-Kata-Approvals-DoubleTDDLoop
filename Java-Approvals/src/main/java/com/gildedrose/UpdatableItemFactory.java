package com.gildedrose;

public class UpdatableItemFactory {
    public static SellableItem buildFrom(Item item) {
        if ("Backstage passes to a TAFKAL80ETC concert".equals(item.name)) {
            return new BackStagePasses(item);
        }
        if ("Conjured Mana Cake".equals(item.name)) {
            return new Conjured(item);
        }
        return new AgedBrie(item);
    }
}
