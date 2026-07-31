package com.product_catalog.day2.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProductRequestDto(

        @NotBlank(message = "Numele este obligatoriu")
        String name,

        String description,

        @NotNull
        @DecimalMin(value = "0.0", inclusive = false, message = "Pretul trebuie sa fie pozitiv")
        BigDecimal price,

        @NotNull(message = "Stocul este obligatoriu")
        @PositiveOrZero(message = "Stocul nu poate sa fie negativ")
        Integer stock,

        @NotNull(message = "categoryId este obligatoriu")
        Long categoryId

) {
}
