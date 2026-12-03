package com.gildedrose;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";

    private static final int MAXIMUM_QUALITY = 50;
    private static final int MINIMUM_QUALITY = 0;
    private static final int BACKSTAGE_PASS_SELL_IN_THRESHOLD_FOR_DOUBLE_INCREASE = 11;
    private static final int BACKSTAGE_PASS_SELL_IN_THRESHOLD_FOR_TRIPLE_INCREASE = 6;

    final Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            if (!isSulfuras(item)) {
                updateSellInAndQuality(item);
            }
        }
    }

    private void updateSellInAndQuality(Item item) {
        if (isAgedBrie(item)) {
            updateAgedBrie(item);
        } else if (isBackstagePass(item)) {
            updateBackstagePass(item);
        } else {
            updateNormalItem(item);
        }
    }

    private void updateAgedBrie(Item item) {
        increaseQuality(item);
        decreaseSellIn(item);
        if (isExpired(item)) {
            increaseQuality(item);
        }
    }

    private void updateBackstagePass(Item item) {
        increaseQuality(item);
        if (item.sellIn < BACKSTAGE_PASS_SELL_IN_THRESHOLD_FOR_DOUBLE_INCREASE) {
            increaseQuality(item);
        }
        if (item.sellIn < BACKSTAGE_PASS_SELL_IN_THRESHOLD_FOR_TRIPLE_INCREASE) {
            increaseQuality(item);
        }
        decreaseSellIn(item);
        if (isExpired(item)) {
            dropQualityToZero(item);
        }
    }

    private void updateNormalItem(Item item) {
        decreaseQuality(item);
        decreaseSellIn(item);
        if (isExpired(item)) {
            decreaseQuality(item);
        }
    }

    private void decreaseSellIn(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    private void increaseQuality(Item item) {
        if (item.quality < MAXIMUM_QUALITY) {
            item.quality = item.quality + 1;
        }
    }

    private void decreaseQuality(Item item) {
        if (item.quality > MINIMUM_QUALITY) {
            item.quality = item.quality - 1;
        }
    }

    private void dropQualityToZero(Item item) {
        item.quality = MINIMUM_QUALITY;
    }

    private boolean isExpired(Item item) {
        return item.sellIn < 0;
    }

    private boolean isAgedBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }

    private boolean isBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASS);
    }

    private boolean isSulfuras(Item item) {
        return item.name.equals(SULFURAS);
    }
}
