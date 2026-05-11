package com.nhnacademy.springbootjpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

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

    @Column(length = 50, name = "user_name")
    @NotNull
    private String userName;

    @Column(length = 255, name = "user_password")
    @NotNull
    private String userPassword;

    @Column(length = 8, name = "user_birth")
    @NotNull
    private String userBirth;

    @Column(length = 20, name = "user_auth")
    @NotNull
    private String userAuth;

    @Column(name = "user_point")
    @NotNull
    private Integer userPoint;

    @Column(name = "created_at")
    @NotNull
    private LocalDateTime createdAt;

    @Column(name = "latest_login_at")
    @NotNull
    private LocalDateTime latestLoginAt;
}
