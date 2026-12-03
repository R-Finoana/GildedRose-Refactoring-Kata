package com.gildedrose;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";

    private static final int MAXIMUM_QUALITY = 50;
    private static final int MINIMUM_QUALITY = 0;
    // Backstage pass quality increases by 2 when there are 10 days or less left (sellIn < 11)
    private static final int BACKSTAGE_PASS_SELL_IN_THRESHOLD_FOR_DOUBLE_INCREASE = 11;
    // Backstage pass quality increases by 3 when there are 5 days or less left (sellIn < 6)
    private static final int BACKSTAGE_PASS_SELL_IN_THRESHOLD_FOR_TRIPLE_INCREASE = 6;

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            boolean isAgedBrie = item.name.equals(AGED_BRIE);
            boolean isBackstagePass = item.name.equals(BACKSTAGE_PASS);
            boolean isSulfuras = item.name.equals(SULFURAS);

            if (!isAgedBrie && !isBackstagePass) {
                if (item.quality > MINIMUM_QUALITY) {
                    if (!isSulfuras) {
                        item.quality = item.quality - 1;
                    }
                }
            } else {
                if (item.quality < MAXIMUM_QUALITY) {
                    item.quality = item.quality + 1;

                    if (isBackstagePass) {
                        if (item.sellIn < BACKSTAGE_PASS_SELL_IN_THRESHOLD_FOR_DOUBLE_INCREASE) {
                            if (item.quality < MAXIMUM_QUALITY) {
                                item.quality = item.quality + 1;
                            }
                        }

                        if (item.sellIn < BACKSTAGE_PASS_SELL_IN_THRESHOLD_FOR_TRIPLE_INCREASE) {
                            if (item.quality < MAXIMUM_QUALITY) {
                                item.quality = item.quality + 1;
                            }
                        }
                    }
                }
            }

            if (!isSulfuras) {
                item.sellIn = item.sellIn - 1;
            }

            boolean isExpired = item.sellIn < 0;
            if (isExpired) {
                if (!isAgedBrie) {
                    if (!isBackstagePass) {
                        if (item.quality > MINIMUM_QUALITY) {
                            if (!isSulfuras) {
                                item.quality = item.quality - 1;
                            }
                        }
                    } else {
                        item.quality = 0;
                    }
                } else {
                    if (item.quality < MAXIMUM_QUALITY) {
                        item.quality = item.quality + 1;
                    }
                }
            }
        }
    }
}
