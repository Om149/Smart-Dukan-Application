package com.dukaaniq.backend.repository;
import com.dukaaniq.backend.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface StockMovementRepository extends JpaRepository<StockMovement,Long> {
 List<StockMovement> findAllByOrderByCreatedAtDesc();
}
