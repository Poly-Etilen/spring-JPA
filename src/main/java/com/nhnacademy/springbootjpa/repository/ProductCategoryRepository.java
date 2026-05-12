package com.nhnacademy.springbootjpa.repository;

import com.nhnacademy.springbootjpa.entity.ProductCategory;
import com.nhnacademy.springbootjpa.entity.ProductCategoryPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductCategoryRepository extends JpaRepository<ProductCategory, ProductCategoryPk> {
    List<ProductCategory> findByProductId(Integer productId);
    void deleteByProductId(Integer productId);
}
