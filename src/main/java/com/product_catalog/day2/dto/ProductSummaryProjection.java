package com.product_catalog.day2.dto;

import java.math.BigDecimal;

public interface ProductSummaryProjection {
    Long getId();
    String getName();
    BigDecimal getPrice();
}
