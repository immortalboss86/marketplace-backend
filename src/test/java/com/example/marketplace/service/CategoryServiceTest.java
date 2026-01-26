package com.example.marketplace.service;


import com.example.marketplace.entity.Category;
import com.example.marketplace.exception.CategoryNotFoundException;
import com.example.marketplace.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {
    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    @Test
    void getById_existingId_returnsCategory() {
        Category category = new Category("Electronics");


        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));

        Category result = categoryService.getById(1L);

        assertNotNull(result);
        assertEquals("Electronics", result.getName());
    }

    @Test
    void getById_notExistingId_throwsException() {
        when(categoryRepository.findById(1L))
        .thenReturn(Optional.empty());

        assertThrows(
                CategoryNotFoundException.class,
                () -> categoryService.getById(1L)
        );
    }

    @Test
    void create_category_returnsSavedCategory() {
        Category category = new Category("Electronics");
        when(categoryRepository.save(any(Category.class)))
                .thenReturn(category);

        Category result = categoryService.create("Electronics");

        assertNotNull(result);
        assertEquals("Electronics", result.getName());
        verify(categoryRepository).save(any(Category.class));
    }

    @Test
    void updateName_existingCategory_updatesName() {
        Category category = new Category("Old name");

        when(categoryRepository.findById(1L))
        .thenReturn(Optional.of(category));

        when(categoryRepository.save(category))
        .thenReturn(category);

        Category result = categoryService.update(1l, "New name");
        assertEquals("New name", result.getName());
        verify(categoryRepository).save(any(Category.class));
    }
}
