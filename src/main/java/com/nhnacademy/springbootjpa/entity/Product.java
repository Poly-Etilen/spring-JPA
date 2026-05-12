package com.nhnacademy.springbootjpa.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@Table(name = "products")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Integer id;

    @Column(name = "product_name", nullable = false, length = 100)
    @NotNull
    private String productName;

    @Column(name = "product_price", nullable = false)
    @NotNull
    private Integer productPrice;

    @Column(name = "product_desc")
    private String productDesc;

    @Column(name = "product_thumbnail")
    private String productThumbnail;

    @Column(name = "product_image")
    private String productImage;

    @Column(name = "product_stock", nullable = false)
    @NotNull
    private Integer productStock;

    @Column(name = "created_at", nullable = false)
    @NotNull
    private LocalDateTime createdAt;
}
