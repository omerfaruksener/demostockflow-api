package com.omerfaruk.stockflow.service;

import com.omerfaruk.stockflow.dto.*;
import com.omerfaruk.stockflow.entity.MovementType;
import com.omerfaruk.stockflow.entity.Product;
import com.omerfaruk.stockflow.entity.StockMovement;
import com.omerfaruk.stockflow.exception.DuplicateSkuException;
import com.omerfaruk.stockflow.exception.InsufficientStockException;
import com.omerfaruk.stockflow.exception.ProductNotFoundException;
import com.omerfaruk.stockflow.repository.ProductRepository;
import com.omerfaruk.stockflow.repository.StockMovementRepository;
import com.omerfaruk.stockflow.dto.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final StockMovementRepository stockMovementRepository;

    public ProductService(ProductRepository productRepository,
                          StockMovementRepository stockMovementRepository){
        this.stockMovementRepository = stockMovementRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponse createProduct(CreateProductRequest request) {
        if (productRepository.existsBySku(request.sku())){
            throw new DuplicateSkuException(request.sku());
        }

        Product product = new Product(
                request.sku(),
                request.name(),
                request.price(),
                request.stockQuantity()
        );

        Product saved = productRepository.save(product);
        return ProductResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getAllProducts(String name, Pageable pageable) {
        Page<Product> productPage;

        if (name != null && !name.isBlank()) {
            productPage = productRepository.findByNameContainingIgnoreCase(name.trim(), pageable);
        } else {
            productPage = productRepository.findAll(pageable);
        }
        Page<ProductResponse> responsePage = productPage.map(ProductResponse::from);
        return  PageResponse.from(responsePage);
    }

    @Transactional(readOnly = true)
    public  ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductResponse.from(product);
    }

    @Transactional
    public ProductResponse updateStock(Long id, UpdateStockRequest request){
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new ProductNotFoundException(id));

        int newStock = product.getStockQuantity() + request.change();
        if (newStock < 0) {
            throw new InsufficientStockException(product.getStockQuantity(), request.change());
        }
        product.setStockQuantity(newStock);
        Product updated = productRepository.save(product);

        MovementType type = request.change() >= 0 ? MovementType.IN : MovementType.OUT;
        StockMovement movement = new StockMovement(updated,type, request.change(), newStock);
        stockMovementRepository.save(movement);

        return ProductResponse.from(updated);

    }

    @Transactional(readOnly = true)
    public List<StockMovementResponse> getStockMovements(Long id) {
        if(!productRepository.existsById(id)){
            throw new ProductNotFoundException(id);
        }
        return stockMovementRepository.findByProductIdOrderByCreatedAtDesc(id)
                .stream()
                .map(StockMovementResponse::from)
                .toList();
    }

    @Transactional
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        stockMovementRepository.deleteByProductId(id);
        productRepository.deleteById(id);
    }

}
