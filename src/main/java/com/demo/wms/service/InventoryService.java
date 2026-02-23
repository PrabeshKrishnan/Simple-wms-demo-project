package com.demo.wms.service;

import com.demo.wms.model.Inventory;
import com.demo.wms.model.Product;
import com.demo.wms.model.Warehouse;
import com.demo.wms.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service class for Inventory operations
 */
@Service
@RequiredArgsConstructor
@Transactional
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductService productService;
    private final WarehouseService warehouseService;

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Inventory getInventoryById(Long id) {
        return inventoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory not found with id: " + id));
    }

    public Inventory getInventoryByProductAndWarehouse(Long productId, Long warehouseId) {
        return inventoryRepository.findByProductIdAndWarehouseId(productId, warehouseId)
                .orElseThrow(() -> new RuntimeException(
                        "Inventory not found for product " + productId + " in warehouse " + warehouseId));
    }

    public List<Inventory> getInventoryByProduct(Long productId) {
        return inventoryRepository.findByProductId(productId);
    }

    public List<Inventory> getInventoryByWarehouse(Long warehouseId) {
        return inventoryRepository.findByWarehouseId(warehouseId);
    }

    public List<Inventory> getLowStockItems(Integer threshold) {
        return inventoryRepository.findLowStockItems(threshold);
    }

    public Integer getTotalQuantityByProduct(Long productId) {
        Integer total = inventoryRepository.getTotalQuantityByProduct(productId);
        return total != null ? total : 0;
    }

    public Inventory createInventory(Long productId, Long warehouseId, Integer quantity) {
        Product product = productService.getProductById(productId);
        Warehouse warehouse = warehouseService.getWarehouseById(warehouseId);
        
        // Check if inventory already exists
        inventoryRepository.findByProductIdAndWarehouseId(productId, warehouseId)
                .ifPresent(i -> {
                    throw new RuntimeException("Inventory already exists for this product and warehouse");
                });
        
        Inventory inventory = new Inventory();
        inventory.setProduct(product);
        inventory.setWarehouse(warehouse);
        inventory.setQuantity(quantity);
        inventory.setReservedQuantity(0);
        inventory.setLastRestocked(LocalDateTime.now());
        
        return inventoryRepository.save(inventory);
    }

    public Inventory updateInventoryQuantity(Long id, Integer quantity) {
        Inventory inventory = getInventoryById(id);
        inventory.setQuantity(quantity);
        inventory.setLastRestocked(LocalDateTime.now());
        return inventoryRepository.save(inventory);
    }

    public Inventory addStock(Long productId, Long warehouseId, Integer quantity) {
        Inventory inventory = getInventoryByProductAndWarehouse(productId, warehouseId);
        inventory.setQuantity(inventory.getQuantity() + quantity);
        inventory.setLastRestocked(LocalDateTime.now());
        return inventoryRepository.save(inventory);
    }

    public Inventory removeStock(Long productId, Long warehouseId, Integer quantity) {
        Inventory inventory = getInventoryByProductAndWarehouse(productId, warehouseId);
        
        if (inventory.getAvailableQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock. Available: " + inventory.getAvailableQuantity() + 
                    ", Requested: " + quantity);
        }
        
        inventory.setQuantity(inventory.getQuantity() - quantity);
        return inventoryRepository.save(inventory);
    }

    public Inventory reserveStock(Long productId, Long warehouseId, Integer quantity) {
        Inventory inventory = getInventoryByProductAndWarehouse(productId, warehouseId);
        
        if (inventory.getAvailableQuantity() < quantity) {
            throw new RuntimeException("Insufficient available stock. Available: " + 
                    inventory.getAvailableQuantity() + ", Requested: " + quantity);
        }
        
        inventory.setReservedQuantity(inventory.getReservedQuantity() + quantity);
        return inventoryRepository.save(inventory);
    }

    public Inventory releaseReservedStock(Long productId, Long warehouseId, Integer quantity) {
        Inventory inventory = getInventoryByProductAndWarehouse(productId, warehouseId);
        
        if (inventory.getReservedQuantity() < quantity) {
            throw new RuntimeException("Cannot release more than reserved quantity");
        }
        
        inventory.setReservedQuantity(inventory.getReservedQuantity() - quantity);
        return inventoryRepository.save(inventory);
    }

    public void deleteInventory(Long id) {
        Inventory inventory = getInventoryById(id);
        inventoryRepository.delete(inventory);
    }
}
