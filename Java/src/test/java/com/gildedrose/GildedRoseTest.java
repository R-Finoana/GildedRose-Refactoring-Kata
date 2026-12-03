package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void a_normal_item_loses_one_quality_point_per_day() {
        Item[] items = { new Item("+5 Dexterity Vest", 10, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(19, app.items[0].quality);
    }

    @Test
    void a_normal_item_quality_never_goes_below_zero() {
        Item[] items = { new Item("foo", 5, 0) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(4, app.items[0].sellIn);
        assertEquals(0, app.items[0].quality);
    }

    @Test
    void a_normal_item_degrades_twice_as_fast_after_sell_date() {
        Item[] items = { new Item("foo", 0, 10) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(8, app.items[0].quality);
    }

    @Test
    void a_normal_item_with_negative_quality_keeps_its_negative_quality() {
        Item[] items = { new Item("foo", 0, -5) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(-5, app.items[0].quality);
    }

    @Test
    void a_normal_item_with_quality_above_fifty_is_not_clamped() {
        Item[] items = { new Item("foo", 10, 60) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(59, app.items[0].quality);
    }

    @Test
    void aged_brie_increases_in_quality_as_it_ages() {
        Item[] items = { new Item("Aged Brie", 2, 0) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(1, app.items[0].sellIn);
        assertEquals(1, app.items[0].quality);
    }

    @Test
    void aged_brie_increases_twice_as_fast_after_sell_date() {
        Item[] items = { new Item("Aged Brie", 0, 10) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(12, app.items[0].quality);
    }

    @Test
    void aged_brie_quality_never_exceeds_fifty() {
        Item[] items = { new Item("Aged Brie", 0, 49) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(50, app.items[0].quality);
    }

    @Test
    void aged_brie_quality_never_exceeds_fifty_even_when_already_expired() {
        Item[] items = { new Item("Aged Brie", -1, 48) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-2, app.items[0].sellIn);
        assertEquals(50, app.items[0].quality);
    }

    @Test
    void sulfuras_never_changes() {
        Item[] items = {
            new Item("Sulfuras, Hand of Ragnaros", 0, 80),
            new Item("Sulfuras, Hand of Ragnaros", -1, 80)
        };
        GildedRose app = new GildedRose(items);

        for (int i = 0; i < 10; i++) {
            app.updateQuality();
        }

        assertEquals(0, app.items[0].sellIn);
        assertEquals(80, app.items[0].quality);
        assertEquals(-1, app.items[1].sellIn);
        assertEquals(80, app.items[1].quality);
    }

    @Test
    void backstage_passes_increase_by_one_when_more_than_ten_days_left() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 11, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(10, app.items[0].sellIn);
        assertEquals(21, app.items[0].quality);
    }

    @Test
    void backstage_passes_increase_by_two_when_ten_days_or_less_left() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 10, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(22, app.items[0].quality);
    }

    @Test
    void backstage_passes_increase_by_two_at_six_days_left() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 6, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(5, app.items[0].sellIn);
        assertEquals(22, app.items[0].quality);
    }

    @Test
    void backstage_passes_increase_by_three_when_five_days_or_less_left() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(4, app.items[0].sellIn);
        assertEquals(23, app.items[0].quality);
    }

    @Test
    void backstage_passes_drop_to_zero_after_the_concert() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(0, app.items[0].quality);
    }

    @Test
    void backstage_passes_increase_to_fifty_then_drop_to_zero_after_the_concert() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 1, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();
        assertEquals(0, app.items[0].sellIn);
        assertEquals(23, app.items[0].quality);

        app.updateQuality();
        assertEquals(-1, app.items[0].sellIn);
        assertEquals(0, app.items[0].quality);
    }

    @Test
    void backstage_passes_quality_never_exceeds_fifty_near_concert() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(4, app.items[0].sellIn);
        assertEquals(50, app.items[0].quality);
    }

    @Test
    void backstage_passes_quality_never_exceeds_fifty_at_ten_days() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 10, 49) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(50, app.items[0].quality);
    }

    @Test
    void conjured_items_are_currently_treated_as_normal_items() {
        Item[] items = { new Item("Conjured Mana Cake", 3, 6) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(2, app.items[0].sellIn);
        assertEquals(5, app.items[0].quality);
    }

    @Test
    void conjured_items_degrade_like_normal_items_over_time() {
        Item[] items = { new Item("Conjured Mana Cake", 3, 6) };
        GildedRose app = new GildedRose(items);

        for (int i = 0; i < 4; i++) {
            app.updateQuality();
        }

        assertEquals(-1, app.items[0].sellIn);
        assertEquals(1, app.items[0].quality);
    }

    @Test
    void name_matching_is_case_sensitive() {
        Item[] items = {
            new Item("sulfuras", 10, 80),
            new Item("Aged brie", 10, 0)
        };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(9, app.items[0].sellIn);
        assertEquals(79, app.items[0].quality);
        assertEquals(9, app.items[1].sellIn);
        assertEquals(0, app.items[1].quality);
    }

    @Test
    void update_quality_mutates_items_in_place() {
        Item[] items = { new Item("foo", 1, 1) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(1, items.length);
        assertEquals("foo", items[0].name);
        assertEquals(0, items[0].sellIn);
        assertEquals(0, items[0].quality);
    }

    @Test
    void texttest_fixture_matches_known_output_for_two_days() {
        Item[] items = new Item[] {
            new Item("+5 Dexterity Vest", 10, 20),
            new Item("Aged Brie", 2, 0),
            new Item("Elixir of the Mongoose", 5, 7),
            new Item("Sulfuras, Hand of Ragnaros", 0, 80),
            new Item("Sulfuras, Hand of Ragnaros", -1, 80),
            new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20),
            new Item("Backstage passes to a TAFKAL80ETC concert", 10, 49),
            new Item("Backstage passes to a TAFKAL80ETC concert", 5, 49),
            new Item("Conjured Mana Cake", 3, 6)
        };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertItem(items[0], "+5 Dexterity Vest", 9, 19);
        assertItem(items[1], "Aged Brie", 1, 1);
        assertItem(items[2], "Elixir of the Mongoose", 4, 6);
        assertItem(items[3], "Sulfuras, Hand of Ragnaros", 0, 80);
        assertItem(items[4], "Sulfuras, Hand of Ragnaros", -1, 80);
        assertItem(items[5], "Backstage passes to a TAFKAL80ETC concert", 14, 21);
        assertItem(items[6], "Backstage passes to a TAFKAL80ETC concert", 9, 50);
        assertItem(items[7], "Backstage passes to a TAFKAL80ETC concert", 4, 50);
        assertItem(items[8], "Conjured Mana Cake", 2, 5);

        app.updateQuality();

        assertItem(items[0], "+5 Dexterity Vest", 8, 18);
        assertItem(items[1], "Aged Brie", 0, 2);
        assertItem(items[2], "Elixir of the Mongoose", 3, 5);
        assertItem(items[3], "Sulfuras, Hand of Ragnaros", 0, 80);
        assertItem(items[4], "Sulfuras, Hand of Ragnaros", -1, 80);
        assertItem(items[5], "Backstage passes to a TAFKAL80ETC concert", 13, 22);
        assertItem(items[6], "Backstage passes to a TAFKAL80ETC concert", 8, 50);
        assertItem(items[7], "Backstage passes to a TAFKAL80ETC concert", 3, 50);
        assertItem(items[8], "Conjured Mana Cake", 1, 4);
    }

    private void assertItem(Item item, String expectedName, int expectedSellIn, int expectedQuality) {
        assertEquals(expectedName, item.name);
        assertEquals(expectedSellIn, item.sellIn);
        assertEquals(expectedQuality, item.quality);
    }
}
