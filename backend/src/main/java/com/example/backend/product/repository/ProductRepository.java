package com.example.backend.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.backend.product.model.Product;

public interface ProductRepository extends JpaRepository<Product , Long>
{
    List<Product> findByCategory(String category);
    @Query("SELECT p FROM Product p JOIN p.sizes s WHERE s = :size")
    List<Product> findBySize(@Param("size") String size);

    @Query("SELECT p FROM Product p JOIN p.colors c WHERE c = :color")
    List<Product> findByColor(@Param("color") String color);

}
