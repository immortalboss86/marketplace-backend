package com.example.marketplace.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductResponseDto {
    private long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Long categoryId;
    private LocalDateTime createdAt;

    public ProductResponseDto(
            long id, String name,
            String description,
            BigDecimal price,
            Long categoryId,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.categoryId = categoryId;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
