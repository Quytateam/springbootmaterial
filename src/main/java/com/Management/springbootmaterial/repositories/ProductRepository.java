package com.Management.springbootmaterial.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import com.Management.springbootmaterial.entities.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query(value = "SELECT * FROM Product WHERE enable = 1 ORDER BY Id DESC OFFSET 0 ROWS FETCH NEXT :number ROWS ONLY", nativeQuery = true)
    List<Product> getListNewest(@Param("number") int number);

    // @RequestParam("category_id")
    // @Query("SELECT p FROM Product p JOIN p.category c WHERE c.id = :id AND p.enable = true")
    // @Query(value = "SELECT p.* FROM product p " +
    //            "JOIN product_category pc ON p.id = pc.product_id " +
    //            "WHERE pc.category_id = :id AND p.enable = 1", nativeQuery = true)
    // List<Product> getListByCategory(@Param("id") long id);
    @Query(value = "SELECT p.* FROM product p " +
               "JOIN product_category pc ON p.id = pc.product_id " +
               "WHERE pc.category_id = :id AND p.enable = 1", nativeQuery = true)
    List<Product> getListByCategory(@RequestParam("category_id") long id);

    @Query(value = "SELECT p FROM Product p WHERE p.name LIKE %:keyword% and p.enable = 1 ORDER BY p.id DESC")
    List<Product> searchProduct(@Param("keyword") String keyword);

     Optional<Product> findByName(String name);
}
