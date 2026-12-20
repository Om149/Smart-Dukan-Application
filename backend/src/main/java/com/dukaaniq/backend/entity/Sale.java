package com.dukaaniq.backend.entity;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity @Table(name="sales")
public class Sale {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(unique=true, nullable=false) public String invoiceNumber;
 public Long customerId; public String customerName;
 @Column(nullable=false, precision=12, scale=2) public BigDecimal subtotal=BigDecimal.ZERO;
 @Column(precision=12, scale=2) public BigDecimal discount=BigDecimal.ZERO;
 @Column(nullable=false, precision=12, scale=2) public BigDecimal total=BigDecimal.ZERO;
 public String paymentMethod="Cash"; public String status="COMPLETED";
 public LocalDateTime createdAt=LocalDateTime.now();
 @OneToMany(mappedBy="sale", cascade=CascadeType.ALL, orphanRemoval=true)
 @JsonManagedReference public List<SaleItem> items=new ArrayList<>();
 public Sale() {}
}
