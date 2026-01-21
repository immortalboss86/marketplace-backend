package com.example.marketplace.exception;

public class CategoryNotFoundException extends RuntimeException{
    public CategoryNotFoundException(long id) {
        super("Category with id " + id + " not found");
    }
}
