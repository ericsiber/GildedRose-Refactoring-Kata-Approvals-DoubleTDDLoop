package com.gildedrose;

import java.util.Objects;

public class UndefinedItem implements SellableItem {

    private final Item item;

    public UndefinedItem(Item item) {
        this.item = item;
    }

    @Override
    public Item getWrappedItem() {
        return this.item;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UndefinedItem conjured = (UndefinedItem) o;
        return Objects.equals(item, conjured.item);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(item);
    }
}
