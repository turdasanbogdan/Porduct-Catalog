package com.product_catalog.day2.repository;

import com.product_catalog.day2.entity.Category;
import com.product_catalog.day2.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ProductRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.flyway.enabled", () -> "true");
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "validate");
    }

    @Autowired private ProductRepository productRepository;
    @Autowired private CategoryRepository categoryRepository;

    @Test
    void searchByName_findsCaseInsensitiveMatch() {
        Category category = new Category();
        category.setName("Electronics");
        categoryRepository.save(category);

        Product product = new Product();
        product.setName("Gaming Laptop");
        product.setPrice(new BigDecimal("1500.00"));
        product.setStock(5);
        product.setCategory(category);
        productRepository.save(product);

        List<Product> results = productRepository.searchByName("laptop");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("Gaming Laptop");
    }

    @Test
    void findByCategoryId_returnsOnlyMatchingCategory() {
        Category electronics = new Category();
        electronics.setName("Electronics");
        categoryRepository.save(electronics);

        Category books = new Category();
        books.setName("Books");
        categoryRepository.save(books);

        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("999.99"));
        laptop.setStock(10);
        laptop.setCategory(electronics);
        productRepository.save(laptop);

        Product novel = new Product();
        novel.setName("Novel");
        novel.setPrice(new BigDecimal("15.99"));
        novel.setStock(50);
        novel.setCategory(books);
        productRepository.save(novel);

        List<Product> results = productRepository.findByCategoryId(electronics.getId());

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("Laptop");
    }
}