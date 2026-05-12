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
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;

    @Column(name = "user_id", nullable = false)
    @NotNull
    private String userId;

    @Column(name = "order_date", nullable = false)
    @NotNull
    private LocalDateTime orderDate;

    @Column(name = "total_amount", nullable = false)
    @NotNull
    private Integer totalAmount;

    @NotNull
    private String status;

    @NotNull
    @Length(max = 255)
    private String address;
}
