package com.gildedrose;

public interface SellableItem {
    default void updateState() {

    }

    Item getWrappedItem();
}
