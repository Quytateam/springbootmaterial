package com.Management.springbootmaterial.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Management.springbootmaterial.entities.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    @Query(value = "SELECT c FROM Category c WHERE c.enable = 1", nativeQuery = true)
    List<Category> findAllByEnable();

    Optional<Category> findByName(String name);
}
