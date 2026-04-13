package com.gildedrose;

import java.util.Objects;

public class Sulfuras implements SellableItem {

    private final Item item;

    public Sulfuras(Item item) {
        this.item = item;
    }

    @Override
    public void updateState() {

    }

    @Override
    public Item getWrappedItem() {
        return this.item;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Sulfuras that = (Sulfuras) o;
        return Objects.equals(item, that.item);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(item);
    }

}
