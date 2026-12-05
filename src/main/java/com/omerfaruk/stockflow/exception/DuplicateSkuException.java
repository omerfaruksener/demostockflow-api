package com.omerfaruk.stockflow.exception;

public class DuplicateSkuException extends RuntimeException {
    public DuplicateSkuException(String sku) {
        super("Bu SKU zaten kayıtlı: " + sku);
    }
}
