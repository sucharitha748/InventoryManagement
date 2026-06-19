package com.Inventory.service;

import com.Inventory.exception.ResourceNotFoundException;
import com.Inventory.entity.Product;
import com.Inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product increaseStock(Long productId, int quantity) {
        Product product = getProduct(productId);
        product.setQuantity(product.getQuantity() + quantity);
        return productRepository.save(product);
    }

    public Product decreaseStock(Long productId, int quantity) {
        Product product = getProduct(productId);
        int updatedQuantity = product.getQuantity() - quantity;
        if (updatedQuantity < 0) {
            throw new IllegalArgumentException(
                "Insufficient stock. Available: " + product.getQuantity());
        }
        product.setQuantity(updatedQuantity);
        return productRepository.save(product);
    }

    public List<Product> getLowStockProducts() {
        return productRepository.findByQuantityLessThan(5);
    }

    private Product getProduct(Long productId) {
        return productRepository.findById(productId)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
    }
}
