package com.product_catalog.day2.controller;

import com.product_catalog.day2.dto.ProductRequestDto;
import com.product_catalog.day2.dto.ProductResponseDto;
import com.product_catalog.day2.dto.ProductSummaryProjection;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.product_catalog.day2.service.ProductService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto request){

        ProductResponseDto responseDto = productService.createProduct(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProduct(@PathVariable Long id){

        return ResponseEntity.ok(productService.getProduct(id));

    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice
            ){

        if(name != null){
            return ResponseEntity.ok(productService.searchByName(name));
        }

        if(categoryId != null){
            return ResponseEntity.ok(productService.getByCategory(categoryId));
        }

        if(minPrice != null && maxPrice != null){
            return ResponseEntity.ok(productService.getByPriceRange(minPrice, maxPrice));
        }

        return ResponseEntity.ok(productService.getAllProducts());

    }

    @GetMapping("/summary")
    public ResponseEntity<List<ProductSummaryProjection>> getProductSummary(){

        return ResponseEntity.ok(productService.getAllProductsSummary());

    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDto request
    ){

        return ResponseEntity.ok(productService.updateProduct(id, request));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){

        productService.deleteProduct(id);

        return ResponseEntity.noContent().build();

    }

}
