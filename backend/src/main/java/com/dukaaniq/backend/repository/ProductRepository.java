package com.dukaaniq.backend.repository;
import com.dukaaniq.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProductRepository extends JpaRepository<Product,Long> {
 List<Product> findByNameContainingIgnoreCaseOrSkuContainingIgnoreCase(String name,String sku);
 List<Product> findByStockQuantityLessThanEqual(Integer quantity);
}
