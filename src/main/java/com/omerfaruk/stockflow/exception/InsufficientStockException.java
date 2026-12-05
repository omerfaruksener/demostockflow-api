package com.omerfaruk.stockflow.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(Integer currentStock, Integer requestedChange) {
        super("Yetersiz stok. Mevcut stok: " + currentStock + " istenen değişim: " + requestedChange);
    }

}
