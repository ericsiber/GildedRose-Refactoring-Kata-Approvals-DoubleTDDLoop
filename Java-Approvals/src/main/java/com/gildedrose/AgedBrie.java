package com.gildedrose;

import java.util.Objects;

public class AgedBrie implements SellableItem {

    private final Item item;

    public AgedBrie(Item item) {
        this.item = item;
    }

    @Override
    public Item getWrappedItem() {
        return this.item;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AgedBrie agedBrie = (AgedBrie) o;
        return Objects.equals(item, agedBrie.item);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(item);
    }

}
