package com.dukaaniq.backend.controller;
import com.dukaaniq.backend.entity.*; import com.dukaaniq.backend.repository.*;
import org.springframework.http.HttpStatus; import org.springframework.transaction.annotation.Transactional; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@RestController @RequestMapping("/api/inventory") public class InventoryController {
 private final ProductRepository products; private final StockMovementRepository movements;
 public InventoryController(ProductRepository p,StockMovementRepository m){products=p;movements=m;}
 @GetMapping public List<Product> all(){return products.findAll();}
 @GetMapping("/low-stock") public List<Product> lowStock(){return products.findAll().stream().filter(p->p.stockQuantity!=null&&p.minStockQuantity!=null&&p.stockQuantity<=p.minStockQuantity).toList();}
 @GetMapping("/movements") public List<StockMovement> movements(){return movements.findAllByOrderByCreatedAtDesc();}
 @PatchMapping("/{productId}/adjust") @Transactional public Product adjust(@PathVariable Long productId,@RequestBody Map<String,Object> body){
  Product p=products.findById(productId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));
  Object raw=body.get("quantity"); if(!(raw instanceof Number))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"quantity must be a number");
  int change=((Number)raw).intValue(); if(change==0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Adjustment cannot be zero");
  if(p.stockQuantity+change<0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Stock cannot become negative");
  p.stockQuantity+=change; products.save(p);
  StockMovement m=new StockMovement();m.product=p;m.quantity=change;m.movementType=change>0?"STOCK_IN":"STOCK_OUT";m.note=String.valueOf(body.getOrDefault("note","Manual stock adjustment"));movements.save(m);
  return p;
 }
}
