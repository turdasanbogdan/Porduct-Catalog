package com.product_catalog.day2.mapper;

import com.product_catalog.day2.dto.ProductRequestDto;
import com.product_catalog.day2.dto.ProductResponseDto;
import com.product_catalog.day2.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

        public ProductResponseDto toDto(Product product){
            return new ProductResponseDto(
                    product.getId(),
                    product.getName(),
                    product.getDescription(),
                    product.getPrice(),
                    product.getStock(),
                    product.getCategory().getId(),
                    product.getCategory().getName()
            );
        }

        public Product toEntity(ProductRequestDto request){

            Product product = new Product();
            product.setName(request.name());
            product.setDescription(request.description());
            product.setPrice(request.price());
            product.setStock(request.stock());

            return product;
        }

}
