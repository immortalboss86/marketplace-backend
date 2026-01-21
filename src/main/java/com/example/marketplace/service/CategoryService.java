package com.example.marketplace.service;


import com.example.marketplace.entity.Category;
import com.example.marketplace.exception.CategoryAlreadyExistsException;
import com.example.marketplace.exception.CategoryNotFoundException;
import com.example.marketplace.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public Category create(String name){
        categoryRepository.findByName(name)
                .ifPresent(category -> {
                    throw new CategoryAlreadyExistsException(name);
                });
        return categoryRepository.save(new Category(name));
    }

    public Category getById(long id) {
        return categoryRepository.findById(id)
                .orElseThrow(()-> new CategoryNotFoundException(id));
    }
    public Category update(long id, String newName) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new CategoryNotFoundException(id));

        categoryRepository.findByName(newName)
                .filter(existing -> existing.getId() != id)
                .ifPresent(existing -> {
                    throw new CategoryAlreadyExistsException(newName);
                });

        category.updateName(newName);

        return categoryRepository.save(category);
    }

    public void delete(long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new CategoryNotFoundException(id));

        categoryRepository.delete(category);
    }


}
