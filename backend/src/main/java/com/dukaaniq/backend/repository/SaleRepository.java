
package com.dukaaniq.backend.repository;

import com.dukaaniq.backend.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.math.BigDecimal;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    // Load sales together with their purchased products
    @Override
    @EntityGraph(attributePaths = {"items", "items.product"})
    List<Sale> findAll();

    // Load complete sales history
    @EntityGraph(attributePaths = {"items", "items.product"})
    List<Sale> findAllByOrderByCreatedAtDesc();

    // Load one sale with all its items
    @Override
    @EntityGraph(attributePaths = {"items", "items.product"})
    Optional<Sale> findById(Long id);

    // Load sales within a date range
    @EntityGraph(attributePaths = {"items", "items.product"})
    List<Sale> findByCreatedAtBetweenOrderByCreatedAtAsc(
        LocalDateTime start,
        LocalDateTime end
    );

    // Calculate total revenue
    @Query("SELECT COALESCE(SUM(s.total), 0) FROM Sale s WHERE s.status = 'COMPLETED'")
    BigDecimal totalRevenue();
}
