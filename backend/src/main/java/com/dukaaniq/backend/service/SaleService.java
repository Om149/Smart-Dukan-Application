package com.dukaaniq.backend.service;

import com.dukaaniq.backend.dto.SaleRequest;
import com.dukaaniq.backend.entity.*;
import com.dukaaniq.backend.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.UUID;

@Service
public class SaleService {
 private final SaleRepository saleRepo; private final ProductRepository productRepo;
 private final CustomerRepository customerRepo; private final StockMovementRepository movementRepo;
 public SaleService(SaleRepository s, ProductRepository p, CustomerRepository c, StockMovementRepository m) { saleRepo=s; productRepo=p; customerRepo=c; movementRepo=m; }

 @Transactional
 public Sale create(SaleRequest request) {
  if (request.items==null || request.items.isEmpty()) throw new IllegalArgumentException("A sale must contain at least one product.");
  Sale sale=new Sale(); sale.invoiceNumber="DIQ-"+UUID.randomUUID().toString().substring(0,8).toUpperCase();
  sale.customerId=request.customerId; sale.customerName=request.customerName;
  if (request.customerId!=null) {
   Customer c=customerRepo.findById(request.customerId).orElseThrow(()->new IllegalArgumentException("Customer not found."));
   sale.customerName=c.name;
  }
  sale.paymentMethod=(request.paymentMethod==null || request.paymentMethod.isBlank())?"Cash":request.paymentMethod;
  BigDecimal subtotal=BigDecimal.ZERO;
  for (SaleRequest.Item requested : request.items) {
   if (requested.productId==null || requested.quantity==null || requested.quantity<=0) throw new IllegalArgumentException("Each item needs a valid product and quantity.");
   Product product=productRepo.findById(requested.productId).orElseThrow(()->new IllegalArgumentException("Product not found: "+requested.productId));
   if (product.stockQuantity<requested.quantity) throw new IllegalArgumentException("Insufficient stock for "+product.name+". Available: "+product.stockQuantity);
   BigDecimal line=product.price.multiply(BigDecimal.valueOf(requested.quantity));
   SaleItem item=new SaleItem(); item.sale=sale; item.product=product; item.productName=product.name;
   item.quantity=requested.quantity; item.unitPrice=product.price; item.lineTotal=line; sale.items.add(item);
   subtotal=subtotal.add(line);
   product.stockQuantity-=requested.quantity; productRepo.save(product);
   StockMovement movement=new StockMovement(); movement.product=product; movement.movementType="SALE"; movement.quantity=-requested.quantity; movement.note="Sale "+sale.invoiceNumber; movementRepo.save(movement);
  }
  BigDecimal discount=request.discount==null?BigDecimal.ZERO:request.discount;
  if (discount.signum()<0 || discount.compareTo(subtotal)>0) throw new IllegalArgumentException("Discount must be between 0 and subtotal.");
  sale.subtotal=subtotal; sale.discount=discount; sale.total=subtotal.subtract(discount);
  return saleRepo.save(sale);
 }
}
