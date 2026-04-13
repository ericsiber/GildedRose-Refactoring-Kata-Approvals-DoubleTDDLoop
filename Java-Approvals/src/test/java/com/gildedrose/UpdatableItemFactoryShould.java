package com.gildedrose;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

public class UpdatableItemFactoryShould {

    @Test
    void create_AgedBrie_wrapper() {
        var item = new Item("Aged Brie", 2, 0);
        var updatableItem = UpdatableItemFactory.buildFrom(item);
        assertThat(updatableItem).isEqualTo(new AgedBrie(item));
    }

    @Test
    void create_BackstagePasses_wrapper() {
        var item = new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20);
        var updatableItem = UpdatableItemFactory.buildFrom(item);
        assertThat(updatableItem).isEqualTo(new BackStagePasses(item));
    }

    @Test
    void create_Conjured_wrapper() {
        var item = new Item("Conjured Mana Cake", 3, 6);
        var updatableItem = UpdatableItemFactory.buildFrom(item);
        assertThat(updatableItem).isEqualTo(new Conjured(item));
    }

    @Test
    void create_Sulfuras_wrapper() {
        var item = new Item("Sulfuras, Hand of Ragnaros", 0, 80);
        var updatableItem = UpdatableItemFactory.buildFrom(item);
        assertThat(updatableItem).isEqualTo(new Sulfuras(item));
    }

    @ParameterizedTest
    @ValueSource(strings = { "+5 Dexterity Vest", "Elixir of the Mongoose" })
    void create_UndefinedItem_wrapper(String name) {
        var item = new Item(name, 5, 7);
        var updatableItem = UpdatableItemFactory.buildFrom(item);
        assertThat(updatableItem).isEqualTo(new UndefinedItem(item));
    }
}
