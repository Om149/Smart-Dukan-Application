package com.dukaaniq.backend.dto;
import java.math.BigDecimal;
import java.util.List;
public class SaleRequest {
 public Long customerId;
 public String customerName;
 public String paymentMethod;
 public BigDecimal discount;
 public List<Item> items;
 public static class Item { public Long productId; public Integer quantity; }
}
