package com.Management.springbootmaterial.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Management.springbootmaterial.entities.Product;
import com.Management.springbootmaterial.model.request.CreateProductRequest;
import com.Management.springbootmaterial.model.request.UpdateProductRequest;
import com.Management.springbootmaterial.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    @Autowired
    private ProductService productService;

    @GetMapping("/list")
    public ResponseEntity<List<Product>> getList() {
        List<Product> products = productService.getList();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/newest/{number}")
    public ResponseEntity<List<Product>> getListNewest(@PathVariable("number") int number) {
        List<Product> products = productService.getListNewest(number);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Product>> getListByCategory(@RequestParam("category_id") long categoryId) {
        List<Product> products = productService.getListByCategory(categoryId);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam("keyword") String keyword) {
        List<Product> products = productService.searchProduct(keyword);
        return ResponseEntity.ok(products);
    }

    @PostMapping("/create")
    public ResponseEntity<?> postMethodName(@Valid @RequestBody CreateProductRequest request) {
        try {
            Product product = productService.createProduct(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(product);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> putMethodName(@Valid @RequestBody UpdateProductRequest request) {
        try {
            Product product = productService.updateProduct(request);
            return ResponseEntity.status(HttpStatus.OK).body(product);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
