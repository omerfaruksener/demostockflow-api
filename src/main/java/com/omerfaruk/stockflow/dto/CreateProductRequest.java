package com.omerfaruk.stockflow.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record CreateProductRequest (
    @NotBlank(message = "SKU boş olamaz")
    @Size(max = 50, message = "SKU en fazla 50 karakter olabilir")
    String sku,

    @NotBlank(message = "Ürün adı boş olamaz")
    @Size(max = 150, message = "Ürün adı en fazla 150 karakter olabilir")
    String name,

    @NotNull(message = "Fiyat zorunludur")
    @DecimalMin(value = "0.01", message = "Fiyat 0'dan büyük olmalıdır")
    BigDecimal price,

    @NotNull(message = "Stok adedi zorunludur")
    @Min(value = 0, message = "Stok adedi negatif olamaz")
    Integer stockQuantity
){
}
