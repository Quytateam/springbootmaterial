package com.Management.springbootmaterial.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.Management.springbootmaterial.entities.Category;
import com.Management.springbootmaterial.entities.Product;
import com.Management.springbootmaterial.exception.BadRequestException;
import com.Management.springbootmaterial.exception.NotFoundException;
import com.Management.springbootmaterial.model.request.CreateProductRequest;
import com.Management.springbootmaterial.model.request.UpdateProductRequest;
import com.Management.springbootmaterial.repositories.CategoryRepository;
import com.Management.springbootmaterial.repositories.ProductRepository;
import com.Management.springbootmaterial.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Product> getList(){
        List<Product> products = productRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));
        return products;
    }

    @Override
    public List<Product> getListNewest(int number) {
        List<Product> products = productRepository.getListNewest(number);
        return products;
    }

    @Override
    public List<Product> getListByCategory(long id) {
        List<Product> products = productRepository.getListByCategory(id);
        return products;
    }

    @Override
    public List<Product> searchProduct(String keyword) {
        List<Product> products = productRepository.searchProduct(keyword);
        return products;
    }

    @Override
    public Product createProduct(CreateProductRequest request) {
        Optional<Product> existed =  productRepository.findByName(request.getName());
        if(existed.isPresent()) {
            throw new BadRequestException("Product name already exists");
        }

        Product newProduct = new Product();
        newProduct.setName(request.getName());
        newProduct.setDescription(request.getDescription());
        newProduct.setPrice(request.getPrice());
        newProduct.setQuantity(request.getQuantity());
        newProduct.setUnit(request.getUnit());
        newProduct.setEnable(Product.ENABLED);
        Set<Category> categories = new HashSet<>();
        for(Long categoryId : request.getCategoryIds()) {
            Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new NotFoundException("Category not found"));
            categories.add(category);
        }

        newProduct.setCategory(categories);
        return productRepository.save(newProduct);
    }

    @Override
    public Product updateProduct(UpdateProductRequest request) {
        Product product = productRepository.findById(request.getId())
                .orElseThrow(() -> new NotFoundException("Product not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setUnit(request.getUnit());
        Set<Category> categories = new HashSet<>();
        for(Long categoryId : request.getCategoryIds()) {
            Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new NotFoundException("Category not found"));
            categories.add(category);
        }
        product.setCategory(categories);
        return productRepository.save(product);
    }

}
