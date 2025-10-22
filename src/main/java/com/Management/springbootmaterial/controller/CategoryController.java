package com.Management.springbootmaterial.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Management.springbootmaterial.entities.Category;
import com.Management.springbootmaterial.exception.NotFoundException;
import com.Management.springbootmaterial.model.request.CreateCategoryRequest;
import com.Management.springbootmaterial.model.request.EnableCategoryRequest;
import com.Management.springbootmaterial.model.request.UpdateCategoryRequest;
import com.Management.springbootmaterial.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
// @CrossOrigin(origins = "*",maxAge = 3600)
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/all")
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryService.findAll();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/findbyid/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        // Category category = categoryService.findById(id);
        // return ResponseEntity.ok(category);
        try {
            Category category = categoryService.findById(id);
            return ResponseEntity.ok(category);
        } catch (NotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @PostMapping("/create")
    public ResponseEntity<?> createCategory(@Valid @RequestBody CreateCategoryRequest request) {
        try {
            Category category = categoryService.createCategory(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(category);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateCategory(@Valid @RequestBody UpdateCategoryRequest request) {
        try {
            Category category = categoryService.updateCategory(request);
            return ResponseEntity.ok(category);
        } catch (NotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @PutMapping("/enable")
    public ResponseEntity<?> enableCategory(@Valid @RequestBody EnableCategoryRequest request) {
        try {
            categoryService.enableCategory(request);
            return ResponseEntity.ok("Category enabled successfully");
        } catch (NotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        try {
            categoryService.deleteCategory(id);
            return ResponseEntity.ok("Category deleted successfully");
        } catch (NotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }
}
