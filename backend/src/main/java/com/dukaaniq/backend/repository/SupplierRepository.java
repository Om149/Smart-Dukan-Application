package com.dukaaniq.backend.repository;
import com.dukaaniq.backend.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SupplierRepository extends JpaRepository<Supplier,Long> {
 List<Supplier> findByNameContainingIgnoreCaseOrPhoneContaining(String name,String phone);
}
