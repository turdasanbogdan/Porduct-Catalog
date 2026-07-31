package com.product_catalog.day2.dto;

import java.math.BigDecimal;

public record ProductResponseDto(

        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer stock,
        Long categoryId,
        String categoryName

) {
}
