package com.Management.springbootmaterial.service;

import java.util.List;

import com.Management.springbootmaterial.entities.Category;
import com.Management.springbootmaterial.model.request.CreateCategoryRequest;
import com.Management.springbootmaterial.model.request.EnableCategoryRequest;
import com.Management.springbootmaterial.model.request.UpdateCategoryRequest;

public interface CategoryService {
    List<Category> findAll();
    
    Category findById (long id);

    Category createCategory(CreateCategoryRequest request);

    Category updateCategory(UpdateCategoryRequest request);

    void enableCategory(EnableCategoryRequest request);

    void deleteCategory(long id);
}
