package com.example.marketplace.service;

import com.example.marketplace.entity.Category;
import com.example.marketplace.entity.Product;
import com.example.marketplace.exception.ProductNotFoundException;
import com.example.marketplace.repository.CategoryRepository;
import com.example.marketplace.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void getById_existingId_returnsProduct() {

        Category category = new Category("Electronics");

        Product product = new Product(
                "Phone",
                "Smartphone",
                BigDecimal.valueOf(1000),
                category
        );

        when(productRepository.findById(1l))
                .thenReturn(Optional.of(product));

        Product result = productService.getById(1l);

        assertNotNull(result);
        assertEquals("Phone", result.getName());
    }

    @Test
    void getById_notExistingId_throwsException() {

        when(productRepository.findById(1l))
                .thenReturn(Optional.empty());

        assertThrows(
                ProductNotFoundException.class,
                () -> productService.getById(1l)
        );
    }

    @Test
    void create_validProduct_returnsSavedProduct(){
        Category category = new Category("Electronics");

        Product product = new Product(
                "Phone",
                "Smartphone",
                BigDecimal.valueOf(1000),
                category
        );

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));

        when(productRepository.save(any(Product.class)))
                .thenReturn(product);

        Product result = productService.create(
                "Phone",
                "Smartphone",
                BigDecimal.valueOf(1000),
                1L
        );

        assertNotNull(result);
        assertEquals("Phone", result.getName());
        verify(productRepository).save(any(Product.class));
    }
}
