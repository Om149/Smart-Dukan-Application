package com.dukaaniq.backend.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="stock_movements")
public class StockMovement {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="product_id", nullable=false) public Product product;
 public String movementType; public Integer quantity; public String note;
 public LocalDateTime createdAt=LocalDateTime.now();
 public StockMovement() {}
}
