package com.dukaaniq.backend.entity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="sale_items")
public class SaleItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="sale_id", nullable=false) @JsonBackReference public Sale sale;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="product_id", nullable=false) @JsonIgnoreProperties({"hibernateLazyInitializer","handler"}) public Product product;
 public String productName;
 @Column(nullable=false) public Integer quantity;
 @Column(nullable=false, precision=12, scale=2) public BigDecimal unitPrice;
 @Column(nullable=false, precision=12, scale=2) public BigDecimal lineTotal;
 public SaleItem() {}
}
