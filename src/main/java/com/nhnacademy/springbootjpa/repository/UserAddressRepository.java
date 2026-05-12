package com.nhnacademy.springbootjpa.repository;

import com.nhnacademy.springbootjpa.entity.UserAddress;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserAddressRepository extends JpaRepository<UserAddress, Integer> {
    List<UserAddress> findByUserId(String userId);
    long countByUserId(String userId);
    Page<UserAddress> findByUserId(String userId, Pageable pageable);
}
