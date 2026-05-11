package com.nhnacademy.springbootjpa.entity;

import jakarta.persistence.*;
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
    private String productName;

    @Column(name = "product_price", nullable = false)
    private Integer productPrice;

    @Column(name = "product_desc")
    private String productDesc;

    @Column(name = "product_thumbnail")
    private String productThumbnail;

    @Column(name = "product_image")
    private String productImage;

    @Column(name = "product_stock", nullable = false)
    private Integer productStock;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}
