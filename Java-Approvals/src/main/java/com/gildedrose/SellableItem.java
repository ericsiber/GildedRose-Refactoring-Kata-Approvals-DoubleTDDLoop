package com.gildedrose;

public interface SellableItem {

    int MAX_QUALITY = 50;

    default void updateState() {

    }

    default boolean isItemExpired(Item item) {
        return item.sellIn < 0;
    }

    Item getWrappedItem();
}
