package com.nhnacademy.springbootjpa.repository;

import com.nhnacademy.springbootjpa.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    Page<Product> findByProductNameContaining(String keyword, Pageable pageable);

    @Query("select pc.product from ProductCategory pc " +
            "where pc.category.id = :categoryId " +
            "ORDER BY pc.product.id desc")
    List<Product> findProductsByCategoryId(@Param("categoryId") Long categoryId);

}
