package com.example.marketplace.dto;

import jakarta.validation.constraints.NotBlank;

public class CategoryCreateRequestDto {

    @NotBlank(message = "Category name must not be blank")
    private String name;

    public CategoryCreateRequestDto() {

    }

    public String getName() {
        return name;
    }
}
