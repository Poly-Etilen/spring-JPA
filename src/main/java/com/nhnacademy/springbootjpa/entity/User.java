package com.nhnacademy.springbootjpa.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Lazy;

import java.time.LocalDateTime;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "userss")
public class User {
    @Id
    @Column(length = 50, name = "user_id")
    private String id;

    @Column(length = 50, name = "user_name", nullable = false)
    @NotNull
    private String userName;

    @Column(name = "user_password", nullable = false)
    @NotNull
    private String userPassword;

    @Column(length = 8, name = "user_birth", nullable = false)
    @NotNull
    private String userBirth;

    @Column(length = 20, name = "user_auth", nullable = false)
    @NotNull
    private String userAuth;

    @Column(name = "user_point", nullable = false)
    @NotNull
    private Integer userPoint;

    @Column(name = "created_at", nullable = false)
    @NotNull
    private LocalDateTime createdAt;

    @Column(name = "latest_login_at", nullable = false)
    @NotNull
    private LocalDateTime latestLoginAt;
}
