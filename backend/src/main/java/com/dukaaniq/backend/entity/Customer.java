package com.dukaaniq.backend.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="customers")
public class Customer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String name;
 public String phone; public String email;
 @Column(length=1000) public String address;
 public LocalDateTime createdAt=LocalDateTime.now();
 public Customer() {}
}
