package com.omerfaruk.stockflow.repository;

import com.omerfaruk.stockflow.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {
    List<StockMovement> findByProductIdOrderByCreatedAtDesc(Long productId);

    void deleteByProductId(Long productId);

    List<StockMovement> id(Long id);
}
