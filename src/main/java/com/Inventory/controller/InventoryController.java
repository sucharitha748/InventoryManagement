package com.Inventory.controller;

import com.Inventory.dto.StockUpdateRequest;
import com.Inventory.entity.Product;
import com.Inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // PUT /api/inventory/{id}/increase
    @PutMapping("/{id}/increase")
    public ResponseEntity<Product> increaseStock(
            @PathVariable Long id,
            @Valid @RequestBody StockUpdateRequest request) {
        return ResponseEntity.ok(inventoryService.increaseStock(id, request.getQuantity()));
    }

    // PUT /api/inventory/{id}/decrease
    @PutMapping("/{id}/decrease")
    public ResponseEntity<Product> decreaseStock(
            @PathVariable Long id,
            @Valid @RequestBody StockUpdateRequest request) {
        return ResponseEntity.ok(inventoryService.decreaseStock(id, request.getQuantity()));
    }

    // GET /api/inventory/low-stock
    @GetMapping("/low-stock")
    public ResponseEntity<List<Product>> getLowStockProducts() {
        return ResponseEntity.ok(inventoryService.getLowStockProducts());
    }
}
