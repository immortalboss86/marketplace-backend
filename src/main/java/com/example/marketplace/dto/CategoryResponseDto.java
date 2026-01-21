package com.example.marketplace.dto;

public class CategoryResponseDto {
   private long id;
   private String name;

    public CategoryResponseDto(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
