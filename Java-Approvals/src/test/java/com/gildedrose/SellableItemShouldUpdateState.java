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

    @Test
    void non_expired_agedBrie_should_drop_sellIn_and_increase_quality() {
        var agedBrie = new AgedBrie(new Item("Aged Brie", 1, 2));
        agedBrie.updateState();
        assertThat(agedBrie.getWrappedItem()).usingRecursiveComparison().isEqualTo(new Item("Aged Brie", 0, 3));
    }

    @Test
    void expired_agedBrie_should_drop_sellIn_and_increase_quality_twice() {
        var agedBrie = new AgedBrie(new Item("Aged Brie", -1, 2));
        agedBrie.updateState();
        assertThat(agedBrie.getWrappedItem()).usingRecursiveComparison().isEqualTo(new Item("Aged Brie", -2, 4));
    }

    @Test
    void expired_agedBrie_should_not_increase_quality_above_50() {
        var agedBrie = new AgedBrie(new Item("Aged Brie", -1, 49));
        agedBrie.updateState();
        assertThat(agedBrie.getWrappedItem()).usingRecursiveComparison().isEqualTo(new Item("Aged Brie", -2, 50));
    }

    @Test
    void agedBrie_should_not_increase_quality_above_50() {
        var agedBrie = new AgedBrie(new Item("Aged Brie", 1, 50));
        agedBrie.updateState();
        assertThat(agedBrie.getWrappedItem()).usingRecursiveComparison().isEqualTo(new Item("Aged Brie", 0, 50));
    }
}
