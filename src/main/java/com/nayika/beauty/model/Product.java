package com.nayika.beauty.model;

import java.util.List;

public record Product(
        Long id,
        String name,
        String brand,
        String category,
        double price,
        double originalPrice,
        double rating,
        int reviewCount,
        String shadeOrVolume,
        String badge,
        String freeGift,
        List<String> shadeHexCodes,
        String imageUrl,
        String description
) {
    public int discountPercent() {
        if (originalPrice <= price) return 0;
        return (int) Math.round(((originalPrice - price) / originalPrice) * 100);
    }
}
