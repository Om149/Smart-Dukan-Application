package com.dukaaniq.backend.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="suppliers")
public class Supplier {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String name;
 public String contactPerson; public String phone; public String email;
 @Column(length=1000) public String address;
 public LocalDateTime createdAt=LocalDateTime.now();
 public Supplier() {}
}
