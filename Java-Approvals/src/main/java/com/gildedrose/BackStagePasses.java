package com.gildedrose;

import java.util.Objects;

public class BackStagePasses implements SellableItem {

    private final Item item;

    public BackStagePasses(Item item) {
        this.item = item;
    }

    @Override
    public Item getWrappedItem() {
        return this.item;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BackStagePasses that = (BackStagePasses) o;
        return Objects.equals(item, that.item);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(item);
    }

}
