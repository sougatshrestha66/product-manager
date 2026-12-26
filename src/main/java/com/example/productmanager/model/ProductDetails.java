package com.example.productmanager.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

/** Request body for updates. The ID comes from the URL. */
public record ProductDetails(
        @NotBlank String name,
        @NotNull @PositiveOrZero Double price,
        @NotNull @PositiveOrZero Integer quantity) {
}