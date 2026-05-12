package com.nhnacademy.springbootjpa.repository;

import com.nhnacademy.springbootjpa.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
