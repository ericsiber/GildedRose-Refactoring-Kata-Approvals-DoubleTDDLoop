package com.gildedrose;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UpdatableItemFactoryShould {

    @Test
    void create_AgedBrie_wrapper() {
        var item = new Item("Aged Brie", 2, 0);
        var updatableItem = UpdatableItemFactory.buildFrom(item);
        assertThat(updatableItem).isEqualTo(new AgedBrie(item));
    }
}
