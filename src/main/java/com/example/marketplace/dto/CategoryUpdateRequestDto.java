package com.example.marketplace.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryUpdateRequestDto {

    @NotBlank(message = "Category name must not be blank")
    @Size(min = 2, max = 100, message = "Category name must be between 2 and 100 characters")
    private String name;

    public CategoryUpdateRequestDto() {
    }

    public String getName() {
        return name;
    }
}
