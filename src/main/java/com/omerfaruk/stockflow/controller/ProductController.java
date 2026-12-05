package com.omerfaruk.stockflow.controller;

import com.omerfaruk.stockflow.dto.*;
import com.omerfaruk.stockflow.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/products")
    public class ProductController{
        private final ProductService productService;

        public ProductController(ProductService productService){
            this.productService = productService;
        }

        @PostMapping
        public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest request) {
            ProductResponse created = productService.createProduct(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        }

        @GetMapping
        public ResponseEntity<PageResponse<ProductResponse>> getAll(
                @RequestParam(required = false) String name,
                @PageableDefault(size = 10, sort = "id") Pageable pageable
        ) {
            return ResponseEntity.ok(productService.getAllProducts(name,pageable));
        }

        @GetMapping("/{id}")
        public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
            return ResponseEntity.ok(productService.getProductById(id));
        }

        @PatchMapping("/{id}/stock")
        public ResponseEntity<ProductResponse> updateStock(
                @PathVariable Long id,
                @Valid @RequestBody UpdateStockRequest request
                ){
            return ResponseEntity.ok(productService.updateStock(id,request));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable Long id) {
            productService.deleteProduct(id);
            return ResponseEntity.noContent().build();
        }
        @GetMapping("/{id}/movements")
        public ResponseEntity<List<StockMovementResponse>> getMovements(@PathVariable Long id) {
            return ResponseEntity.ok(productService.getStockMovements(id));
        }

    }
