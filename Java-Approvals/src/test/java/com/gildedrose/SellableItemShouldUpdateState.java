package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SellableItemShouldUpdateState {

    @Test
    void sulfuras_should_not_change() {
        var sulfuras = new Sulfuras(new Item("Sulfuras", 2, 0));
        sulfuras.updateState();
        assertThat(sulfuras.getWrappedItem()).usingRecursiveComparison().isEqualTo(new Item("Sulfuras", 2, 0));
    }
}
