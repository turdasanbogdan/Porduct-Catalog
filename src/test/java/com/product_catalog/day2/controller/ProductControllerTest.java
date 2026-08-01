package com.product_catalog.day2.controller;

import com.product_catalog.day2.dto.ProductRequestDto;
import com.product_catalog.day2.dto.ProductResponseDto;
import com.product_catalog.day2.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProductService productService;

    @Test
    void createProduct_returns201() throws Exception{

        ProductRequestDto request = new ProductRequestDto("Laptop", "desc", new BigDecimal("999.99"), 10, 1L);
        ProductResponseDto response = new ProductResponseDto(1L, "Laptop", "desc", new BigDecimal("999.99"), 10, 1L, "Electronics");

        when(productService.createProduct(any())).thenReturn(response);

        mockMvc.perform(post("/api/products")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Laptop"));


    }

    @Test
    void createProduct_returns400WhenNameBlank() throws Exception{

        ProductRequestDto invalid = new ProductRequestDto("", "desc", new BigDecimal("999.99"), 10, 1L);

        mockMvc.perform(post("/api/products")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createProduct_returns400WhenPriceNegative() throws Exception {
        ProductRequestDto invalid = new ProductRequestDto("Laptop", "desc", new BigDecimal("-5.00"), 10, 1L);

        mockMvc.perform(post("/api/products")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());
    }


}
