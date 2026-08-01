package com.product_catalog.day2.service;

import com.product_catalog.day2.dto.ProductRequestDto;
import com.product_catalog.day2.dto.ProductResponseDto;
import com.product_catalog.day2.entity.Category;
import com.product_catalog.day2.entity.Product;
import com.product_catalog.day2.mapper.ProductMapper;
import com.product_catalog.day2.repository.CategoryRepository;
import com.product_catalog.day2.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock private ProductRepository productRepository;
    @Mock private CategoryRepository categoryRepository;
    @Mock private ProductMapper productMapper;

    @InjectMocks
    private ProductService productService;

    private Category category;
    private Product product;

    @BeforeEach
    void setUp(){
        category = new Category();
        category.setId(1L);
        category.setName("Electronics");

        product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(new BigDecimal("999.09"));
        product.setStock(10);
        product.setCategory(category);
    }

    @Test
    void createProduct_throwsWhenCategoryNotFound(){

        ProductRequestDto request = new ProductRequestDto("Laptop", "desc", new BigDecimal("999.99"), 10, 90L);
        when(categoryRepository.findById(90L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> productService.createProduct(request));
        verify(productRepository, never()).save(any());

    }

    @Test
    void createProduct_saveSuccessfully() {

        ProductRequestDto request = new ProductRequestDto("Laptop", "desc", new BigDecimal("999.99"), 10, 1L);
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(productMapper.toEntity(request)).thenReturn(product);
        when(productRepository.save(any(Product.class))).thenReturn(product);
        when(productMapper.toDto(product)).thenReturn(
                new ProductResponseDto(1L, "Laptop", "desc", new BigDecimal("999.99"), 10, 1L, "Electronics")
        );

        ProductResponseDto result = productService.createProduct(request);

        assertEquals("Laptop", result.name());
        verify(productRepository).save(any(Product.class));

    }

    @Test
    void getProduct_throwsWhenNotFound(){
        when(productRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> productService.getProduct(1L));
    }
}
