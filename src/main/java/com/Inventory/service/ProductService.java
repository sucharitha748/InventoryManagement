package com.Inventory.service;

import com.Inventory.dto.ProductRequest;
import com.Inventory.exception.ResourceNotFoundException;
import com.Inventory.entity.Product;
import com.Inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(ProductRequest request) {
        productRepository.findByNameIgnoreCase(request.getName())
            .ifPresent(p -> {
                throw new IllegalArgumentException(
                    "Product with name '" + request.getName() + "' already exists");
            });

        Product product = new Product(
            request.getName(),
            request.getCategory(),
            request.getPrice(),
            request.getQuantity()
        );
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, ProductRequest request) {
        Product product = getProductById(id);

        if (!product.getName().equalsIgnoreCase(request.getName())) {
            productRepository.findByNameIgnoreCase(request.getName())
                .ifPresent(p -> {
                    throw new IllegalArgumentException(
                        "Product with name '" + request.getName() + "' already exists");
                });
        }

        product.setName(request.getName());
        product.setCategory(request.getCategory());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        return productRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
