package com.dukaaniq.backend.controller;
import com.dukaaniq.backend.entity.*; import com.dukaaniq.backend.repository.*;
import org.springframework.web.bind.annotation.*; import java.math.BigDecimal; import java.util.*;
@RestController @RequestMapping("/api/dashboard") public class DashboardController {
 private final ProductRepository products; private final CustomerRepository customers; private final SaleRepository sales;
 public DashboardController(ProductRepository p,CustomerRepository c,SaleRepository s){products=p;customers=c;sales=s;}
 @GetMapping("/summary") public Map<String,Object> summary(){
  List<Product> ps=products.findAll(); List<Sale> ss=sales.findAll();
  BigDecimal revenue=ss.stream().filter(s->"COMPLETED".equals(s.status)).map(s->s.total).filter(Objects::nonNull).reduce(BigDecimal.ZERO,BigDecimal::add);
  Map<String,Object> out=new LinkedHashMap<>();out.put("totalRevenue",revenue);out.put("totalSales",ss.size());out.put("totalProducts",ps.size());out.put("totalCustomers",customers.count());out.put("lowStockCount",ps.stream().filter(p->p.stockQuantity<=p.minStockQuantity).count());
  out.put("recentSales",sales.findAllByOrderByCreatedAtDesc().stream().limit(5).toList());return out;
 }
}
