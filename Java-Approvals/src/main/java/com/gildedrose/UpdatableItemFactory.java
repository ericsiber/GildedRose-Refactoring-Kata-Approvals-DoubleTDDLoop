package com.gildedrose;

public class UpdatableItemFactory {
    public static SellableItem buildFrom(Item item) {
        return switch (item.name) {
            case "Backstage passes to a TAFKAL80ETC concert" -> new BackStagePasses(item);
            case "Conjured Mana Cake" -> new Conjured(item);
            case "Sulfuras, Hand of Ragnaros" -> new Sulfuras(item);
            case "Aged Brie" -> new AgedBrie(item);
            default -> new UndefinedItem(item);
        };
    }
}
