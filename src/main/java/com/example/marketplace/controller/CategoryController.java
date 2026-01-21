package com.example.marketplace.controller;


import com.example.marketplace.dto.CategoryCreateRequestDto;
import com.example.marketplace.dto.CategoryResponseDto;
import com.example.marketplace.dto.CategoryUpdateRequestDto;
import com.example.marketplace.entity.Category;
import com.example.marketplace.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<CategoryResponseDto> getAll(){
        return categoryService.getAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private CategoryResponseDto toDto(Category category) {
        return new CategoryResponseDto(
                category.getId(),
                category.getName()
        );
    }

    @PostMapping
    public CategoryResponseDto create(@Valid @RequestBody CategoryCreateRequestDto request){
        Category category = categoryService.create(request.getName());

        return new CategoryResponseDto(
                category.getId(),
                category.getName());
    }

    @GetMapping("/{id}")
    public CategoryResponseDto getById(@PathVariable long id){

        Category category = categoryService.getById(id);

        return new CategoryResponseDto(
                category.getId(),
                category.getName()
        );
    }

    @PutMapping("/{id}")
    public CategoryResponseDto update(
            @PathVariable long id,
            @Valid @RequestBody CategoryUpdateRequestDto request){

        Category category = categoryService.update(id,request.getName());

        return new CategoryResponseDto(
                category.getId(),
                category.getName()
        );
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id){
        categoryService.delete(id);
    }
}
