package com.example.marketplace.controller;

import com.example.marketplace.dto.ProductCreateRequestDto;
import com.example.marketplace.dto.ProductResponseDto;
import com.example.marketplace.dto.ProductUpdateRequestDto;
import com.example.marketplace.entity.Product;
import com.example.marketplace.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ProductResponseDto create(
            @Valid @RequestBody ProductCreateRequestDto request
    ){
        Product product = productService.create(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getCategoryId()
        );

        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId(),
                product.getCreatedAt()
        );
    }

    @GetMapping("/{id}")
    public ProductResponseDto getById(@PathVariable long id) {

        Product product = productService.getById(id);

        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId(),
                product.getCreatedAt()
        );
    }

    @PutMapping("/{id}")
    public ProductResponseDto update(
            @PathVariable long id,
            @Valid @RequestBody ProductUpdateRequestDto request
    ){
        Product product = productService.update(
                id,
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getCategoryId()
        );
        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId(),
                product.getCreatedAt()
        );
    }

    @GetMapping
    public List<ProductResponseDto> getAll() {
        return productService.getAll()
                .stream()
                .map(product -> new ProductResponseDto(
                        product.getId(),
                        product.getName(),
                        product.getDescription(),
                        product.getPrice(),
                        product.getCategory().getId(),
                        product.getCreatedAt()
                ))
                .toList();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        productService.delete(id);
    }


}
