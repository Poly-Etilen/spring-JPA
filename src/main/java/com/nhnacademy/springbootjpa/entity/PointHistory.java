package com.nhnacademy.springbootjpa.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Table(name = "point_histories")
public class PointHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "point_history_id")
    private int id;

    @Column(name = "user_id", length = 50)
    @NotNull
    private String userId;

    @NotNull
    @Column(name = "point_amount")
    private int pointAmount;

    @NotNull
    @Column(name = "history_type", length = 20)
    private String historyType;

    @NotNull
    @Length(max = 100)
    private String description;

    @NotNull
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
