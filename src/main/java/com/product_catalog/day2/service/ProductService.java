package com.product_catalog.day2.service;

import com.product_catalog.day2.dto.ProductRequestDto;
import com.product_catalog.day2.dto.ProductResponseDto;
import com.product_catalog.day2.dto.ProductSummaryProjection;
import com.product_catalog.day2.entity.Category;
import com.product_catalog.day2.entity.Product;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import com.product_catalog.day2.mapper.ProductMapper;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import com.product_catalog.day2.repository.CategoryRepository;
import com.product_catalog.day2.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

        private final ProductRepository productRepository;
        private final CategoryRepository categoryRepository;
        private final ProductMapper productMapper;

        public ProductResponseDto createProduct(ProductRequestDto request){

            Category category = categoryRepository.findById(request.categoryId())
                    .orElseThrow(() -> new RuntimeException("Categoria nu a fost gasita"));

            Product product = productMapper.toEntity(request);
            product.setCategory(category);

            Product saved = productRepository.save(product);
            return productMapper.toDto(saved);

        }

        @Transactional
        public ProductResponseDto getProduct(Long id){

            Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Produsul nu a fost gasit"));

            return productMapper.toDto(product);

        }

        @Transactional
        public List<ProductResponseDto> getAllProducts() {

            return productRepository.findAll().stream().map(productMapper::toDto).toList();

        }

        @Transactional
        public List<ProductResponseDto> getByCategory(Long categoryId){

            return productRepository.findByCategoryId(categoryId).stream().map(productMapper::toDto).toList();

        }

        @Transactional
        public List<ProductResponseDto> getByPriceRange(BigDecimal minPrice, BigDecimal maxPrice){

            return productRepository.findByPriceBetween(minPrice, maxPrice).stream().map(productMapper::toDto).toList();

        }

        @Transactional
        public List<ProductResponseDto> searchByName(String name){

            return productRepository.searchByName(name).stream().map(productMapper::toDto).toList();

        }

        public ProductResponseDto updateProduct(Long id, ProductRequestDto request){

            Product product = productRepository.findById(id).orElseThrow(
                    () -> new RuntimeException("Produsul nu a fost gasit")
            );

            product.setName(request.name());
            product.setDescription(request.description());
            product.setPrice(request.price());
            product.setStock(request.stock());

            return productMapper.toDto(product);

        }

        public void deleteProduct(Long id){

            if(!productRepository.existsById(id)){
                throw new RuntimeException("Produsul nu a fost gasit");
            }
            productRepository.deleteById(id);

        }

        @Transactional
        public List<ProductSummaryProjection> getAllProductsSummary() {

            return productRepository.findAllProjectedBy();

        }
}
