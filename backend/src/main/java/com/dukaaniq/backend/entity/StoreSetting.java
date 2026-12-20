package com.dukaaniq.backend.entity;
import jakarta.persistence.*;
@Entity @Table(name="store_settings")
public class StoreSetting {
 @Id public Long id=1L;
 public String storeName="DukaanIQ Store"; public String ownerName=""; public String email=""; public String phone="";
 @Column(length=1000) public String address="";
 public String currency="INR"; public Integer lowStockLimit=5;
 public StoreSetting() {}
}
