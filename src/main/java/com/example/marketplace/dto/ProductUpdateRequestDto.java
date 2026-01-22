package com.example.marketplace.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class ProductUpdateRequestDto {

    @NotBlank(message = "Product name must not be blank")
    private String name;

    @NotBlank(message = "Product description must not be blank")
    private String description;

    @NotNull(message = "Price must not be null")
    @Positive(message = "Price must be positive")
    private BigDecimal price;

    @NotNull(message = "Category id must not be null")
    private Long categoryId;

    public ProductUpdateRequestDto() {
    }

    public @NotBlank(message = "Product name must not be blank") String getName() {
        return name;
    }

    public @NotBlank(message = "Product description must not be blank") String getDescription() {
        return description;
    }

    public @NotNull(message = "Price must not be null") @Positive(message = "Price must be positive") BigDecimal getPrice() {
        return price;
    }

    public @NotNull(message = "Category id must not be null") Long getCategoryId() {
        return categoryId;
    }
}
