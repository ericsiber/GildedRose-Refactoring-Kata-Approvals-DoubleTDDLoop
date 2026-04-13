package com.gildedrose;

public interface SellableItem {
    default void updateState() {

    }

    default boolean isItemExpired(Item item) {
        return item.sellIn < 0;
    }

    Item getWrappedItem();
}
