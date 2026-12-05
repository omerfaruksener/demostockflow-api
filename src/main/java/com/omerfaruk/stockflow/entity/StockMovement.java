package com.omerfaruk.stockflow.entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.repository.core.support.IncompleteRepositoryCompositionException;
import org.springframework.jmx.export.naming.IdentityNamingStrategy;

import java.nio.channels.InterruptedByTimeoutException;
import java.time.LocalDateTime;

@Entity
@Table(name = "stock_movements")
public class StockMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private MovementType type;

    @Column(name = "quantity_change", nullable = false)
    private Integer quantityChange;

    @Column(name = "stock_after", nullable = false)
    private Integer stockAfter;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected StockMovement() {
    }

    public StockMovement(Product product, MovementType type, Integer quantityChange, Integer stockAfter) {
        this.product = product;
        this.type = type;
        this.quantityChange = quantityChange;
        this.stockAfter = stockAfter;
    }

    @PrePersist
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
    }
    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public MovementType getType() {
        return type;
    }

    public Integer getQuantityChange() {
        return quantityChange;
    }

    public Integer getStockAfter() {
        return stockAfter;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


}
