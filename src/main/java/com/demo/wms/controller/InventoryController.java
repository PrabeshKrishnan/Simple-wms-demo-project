package com.demo.wms.controller;

import com.demo.wms.model.Inventory;
import com.demo.wms.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Inventory operations
 */
@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping
    public ResponseEntity<List<Inventory>> getAllInventory() {
        return ResponseEntity.ok(inventoryService.getAllInventory());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inventory> getInventoryById(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.getInventoryById(id));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Inventory>> getInventoryByProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(inventoryService.getInventoryByProduct(productId));
    }

    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<List<Inventory>> getInventoryByWarehouse(@PathVariable Long warehouseId) {
        return ResponseEntity.ok(inventoryService.getInventoryByWarehouse(warehouseId));
    }

    @GetMapping("/product/{productId}/warehouse/{warehouseId}")
    public ResponseEntity<Inventory> getInventoryByProductAndWarehouse(
            @PathVariable Long productId, @PathVariable Long warehouseId) {
        return ResponseEntity.ok(inventoryService.getInventoryByProductAndWarehouse(productId, warehouseId));
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<Inventory>> getLowStockItems(@RequestParam(defaultValue = "10") Integer threshold) {
        return ResponseEntity.ok(inventoryService.getLowStockItems(threshold));
    }

    @GetMapping("/product/{productId}/total")
    public ResponseEntity<Map<String, Integer>> getTotalQuantityByProduct(@PathVariable Long productId) {
        Integer total = inventoryService.getTotalQuantityByProduct(productId);
        return ResponseEntity.ok(Map.of("totalQuantity", total));
    }

    @PostMapping
    public ResponseEntity<Inventory> createInventory(@RequestBody Map<String, Object> request) {
        Long productId = ((Number) request.get("productId")).longValue();
        Long warehouseId = ((Number) request.get("warehouseId")).longValue();
        Integer quantity = (Integer) request.get("quantity");
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(inventoryService.createInventory(productId, warehouseId, quantity));
    }

    @PutMapping("/{id}/quantity")
    public ResponseEntity<Inventory> updateInventoryQuantity(@PathVariable Long id, 
                                                             @RequestBody Map<String, Integer> request) {
        Integer quantity = request.get("quantity");
        return ResponseEntity.ok(inventoryService.updateInventoryQuantity(id, quantity));
    }

    @PostMapping("/add-stock")
    public ResponseEntity<Inventory> addStock(@RequestBody Map<String, Object> request) {
        Long productId = ((Number) request.get("productId")).longValue();
        Long warehouseId = ((Number) request.get("warehouseId")).longValue();
        Integer quantity = (Integer) request.get("quantity");
        
        return ResponseEntity.ok(inventoryService.addStock(productId, warehouseId, quantity));
    }

    @PostMapping("/remove-stock")
    public ResponseEntity<Inventory> removeStock(@RequestBody Map<String, Object> request) {
        Long productId = ((Number) request.get("productId")).longValue();
        Long warehouseId = ((Number) request.get("warehouseId")).longValue();
        Integer quantity = (Integer) request.get("quantity");
        
        return ResponseEntity.ok(inventoryService.removeStock(productId, warehouseId, quantity));
    }

    @PostMapping("/reserve")
    public ResponseEntity<Inventory> reserveStock(@RequestBody Map<String, Object> request) {
        Long productId = ((Number) request.get("productId")).longValue();
        Long warehouseId = ((Number) request.get("warehouseId")).longValue();
        Integer quantity = (Integer) request.get("quantity");
        
        return ResponseEntity.ok(inventoryService.reserveStock(productId, warehouseId, quantity));
    }

    @PostMapping("/release")
    public ResponseEntity<Inventory> releaseReservedStock(@RequestBody Map<String, Object> request) {
        Long productId = ((Number) request.get("productId")).longValue();
        Long warehouseId = ((Number) request.get("warehouseId")).longValue();
        Integer quantity = (Integer) request.get("quantity");
        
        return ResponseEntity.ok(inventoryService.releaseReservedStock(productId, warehouseId, quantity));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable Long id) {
        inventoryService.deleteInventory(id);
        return ResponseEntity.noContent().build();
    }
}
