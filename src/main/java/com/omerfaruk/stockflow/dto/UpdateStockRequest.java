package com.omerfaruk.stockflow.dto;

import jakarta.validation.constraints.NotNull;

public record UpdateStockRequest (
        @NotNull(message = "Stok değişim miktarı zorunludur.")
        Integer change
) {
}
