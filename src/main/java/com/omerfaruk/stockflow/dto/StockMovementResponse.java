package com.omerfaruk.stockflow.dto;

import com.omerfaruk.stockflow.entity.MovementType;
import com.omerfaruk.stockflow.entity.StockMovement;
import java.time.LocalDateTime;

public record StockMovementResponse (
    Long id,
    Long productId,
    MovementType type,
    Integer quantityChange,
    Integer stockAfter,
    LocalDateTime createdAt
    ) {
    public static StockMovementResponse from(StockMovement movement) {
        return new StockMovementResponse(
                movement.getId(),
                movement.getProduct().getId(),
                movement.getType(),
                movement.getQuantityChange(),
                movement.getStockAfter(),
                movement.getCreatedAt()
        );
    }
}
