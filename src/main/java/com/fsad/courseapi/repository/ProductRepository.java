package com.fsad.courseapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.fsad.courseapi.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Derived Query Method
    List<Product> findByCategory(String category);

    // Derived Query for price range
    List<Product> findByPriceBetween(double min, double max);

    // JPQL Query - sort by price
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> getSortedProducts();

    // JPQL Query - expensive products
    @Query("SELECT p FROM Product p WHERE p.price > ?1")
    List<Product> getExpensiveProducts(double price);

}