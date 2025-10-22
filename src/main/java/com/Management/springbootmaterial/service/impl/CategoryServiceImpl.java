package com.Management.springbootmaterial.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.Management.springbootmaterial.entities.Category;
import com.Management.springbootmaterial.exception.NotFoundException;
import com.Management.springbootmaterial.model.request.CreateCategoryRequest;
import com.Management.springbootmaterial.model.request.EnableCategoryRequest;
import com.Management.springbootmaterial.model.request.UpdateCategoryRequest;
import com.Management.springbootmaterial.repositories.CategoryRepository;
import com.Management.springbootmaterial.service.CategoryService;
import com.Management.springbootmaterial.exception.BadRequestException;

@Service
public class CategoryServiceImpl implements CategoryService{
    
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> findAll() {
        List<Category> categories = categoryRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));
        return categories;
    }

    @Override
    public Category findById(long id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new NotFoundException("Category not found"));
        return category;
    }

    @Override
    public Category createCategory(CreateCategoryRequest request) {
        Optional<Category> existingCategory = categoryRepository.findByName(request.getName());
        if (existingCategory.isPresent()) {
            throw new BadRequestException("Category name already exists");
        }
        Category category = new Category();
        category.setName(request.getName());
        category.setEnable(Category.DISABLED);
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(UpdateCategoryRequest request) {
        Category category = categoryRepository.findById(request.getId()).orElseThrow(() -> new NotFoundException("Category not found"));
        category.setName(request.getName());
        return categoryRepository.save(category);
    }

    @Override
    public void enableCategory(EnableCategoryRequest request) {
        Category category = categoryRepository.findById(request.getId()).orElseThrow(() -> new NotFoundException("Category not found"));
        category.setEnable(request.getEnable());
        categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(long id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new NotFoundException("Category not found"));
        categoryRepository.delete(category);
    }
}
