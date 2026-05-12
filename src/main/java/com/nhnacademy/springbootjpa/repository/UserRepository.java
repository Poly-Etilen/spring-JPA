package com.nhnacademy.springbootjpa.repository;

import com.nhnacademy.springbootjpa.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByIdAndUserPassword(String id, String password);

    @Modifying
    @Query("UPDATE User u SET u.latestLoginAt = :latestLoginAt WHERE u.id = :id")
    int updateLatestLoginAt(@Param("id") String id, @Param("latestLoginAt") LocalDateTime latestLoginAt);

    int countById(String id);
}
