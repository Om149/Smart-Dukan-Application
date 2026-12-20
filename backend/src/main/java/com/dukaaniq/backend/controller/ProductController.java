package com.dukaaniq.backend.controller;
import com.dukaaniq.backend.entity.Product;
import com.dukaaniq.backend.repository.ProductRepository;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/products")
public class ProductController {
 private final ProductRepository repo; public ProductController(ProductRepository r){repo=r;}
 @GetMapping public List<Product> all(@RequestParam(required=false) String search){return search==null||search.isBlank()?repo.findAll():repo.findByNameContainingIgnoreCaseOrSkuContainingIgnoreCase(search,search);}
 @GetMapping("/{id}") public Product one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));}
 @PostMapping public Product create(@RequestBody Product p){p.id=null; normalize(p); validate(p); return repo.save(p);}
 @PutMapping("/{id}") public Product update(@PathVariable Long id,@RequestBody Product p){Product old=one(id); p.id=id; if(p.createdAt==null)p.createdAt=old.createdAt; normalize(p); validate(p); return repo.save(p);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.delete(one(id));}
 private void normalize(Product p){ if(p.sku!=null && p.sku.isBlank()) p.sku=null; if(p.name!=null) p.name=p.name.trim(); }
 private void validate(Product p){if(p.name==null||p.name.isBlank())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Product name is required"); if(p.price==null||p.price.signum()<0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Price cannot be negative"); if(p.stockQuantity==null||p.stockQuantity<0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Stock cannot be negative"); if(p.minStockQuantity==null)p.minStockQuantity=5; if(p.costPrice==null)p.costPrice=java.math.BigDecimal.ZERO;}
}
