package com.gildedrose;

public class UpdatableItemFactory {
    public static AgedBrie buildFrom(Item item) {
        return new AgedBrie(item);
    }
}
