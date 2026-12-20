package com.dukaaniq.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
    @Column(nullable = false) public String name;
    @Column(unique = true) public String sku;
    public String category;
    @Column(length = 1000) public String description;
    @Column(nullable = false, precision = 12, scale = 2) public BigDecimal price = BigDecimal.ZERO;
    @Column(precision = 12, scale = 2) public BigDecimal costPrice = BigDecimal.ZERO;
    @Column(nullable = false) public Integer stockQuantity = 0;
    @Column(nullable = false) public Integer minStockQuantity = 5;
    public String unit = "pcs";
    public Boolean active = true;
    public LocalDateTime createdAt = LocalDateTime.now();
    public Product() {}
}
