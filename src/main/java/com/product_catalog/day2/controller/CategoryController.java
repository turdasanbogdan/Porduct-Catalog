package com.product_catalog.day2.controller;

import com.product_catalog.day2.entity.Category;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.product_catalog.day2.repository.CategoryRepository;


import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryRepository categoryRepository;

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody CategoryRequest request){

        Category category = new Category();
        category.setName(request.name());
        Category saved = categoryRepository.save(category);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);

    }

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories(){

        return ResponseEntity.ok(categoryRepository.findAll());

    }

    record CategoryRequest(@NotBlank String name){}
}


