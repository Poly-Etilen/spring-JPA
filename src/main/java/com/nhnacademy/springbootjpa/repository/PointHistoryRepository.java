package com.nhnacademy.springbootjpa.repository;

import com.nhnacademy.springbootjpa.entity.PointHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PointHistoryRepository extends JpaRepository<PointHistory, Integer> {
    List<PointHistory> findByUserId(String userId);
    Page<PointHistory> findByUserId(String userId, Pageable pageable);
    Long countByUserId(String userId);
}
