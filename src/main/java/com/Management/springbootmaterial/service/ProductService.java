package com.Management.springbootmaterial.service;

import java.util.List;

import com.Management.springbootmaterial.entities.Product;
import com.Management.springbootmaterial.model.request.CreateProductRequest;
import com.Management.springbootmaterial.model.request.UpdateProductRequest;

public interface ProductService {
    List<Product> getList();

    List<Product> getListNewest(int number);

    List<Product> getListByCategory(long id);

    List<Product> searchProduct(String keyword);

    Product createProduct(CreateProductRequest product);

    Product updateProduct(UpdateProductRequest product);
}
