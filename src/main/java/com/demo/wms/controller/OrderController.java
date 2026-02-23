package com.demo.wms.controller;

import com.demo.wms.model.Order;
import com.demo.wms.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Order operations
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping("/number/{orderNumber}")
    public ResponseEntity<Order> getOrderByOrderNumber(@PathVariable String orderNumber) {
        return ResponseEntity.ok(orderService.getOrderByOrderNumber(orderNumber));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Order>> getOrdersByStatus(@PathVariable String status) {
        return ResponseEntity.ok(orderService.getOrdersByStatus(status));
    }

    @GetMapping("/type/{orderType}")
    public ResponseEntity<List<Order>> getOrdersByType(@PathVariable String orderType) {
        return ResponseEntity.ok(orderService.getOrdersByType(orderType));
    }

    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<List<Order>> getOrdersByWarehouse(@PathVariable Long warehouseId) {
        return ResponseEntity.ok(orderService.getOrdersByWarehouse(warehouseId));
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Map<String, Object> request) {
        Long warehouseId = ((Number) request.get("warehouseId")).longValue();
        String orderType = (String) request.get("orderType");
        String customerName = (String) request.get("customerName");
        String customerEmail = (String) request.getOrDefault("customerEmail", "");
        String shippingAddress = (String) request.getOrDefault("shippingAddress", "");
        String notes = (String) request.getOrDefault("notes", "");
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.createOrder(warehouseId, orderType, customerName, 
                        customerEmail, shippingAddress, notes));
    }

    @PostMapping("/{orderId}/items")
    public ResponseEntity<Order> addItemToOrder(@PathVariable Long orderId, 
                                               @RequestBody Map<String, Object> request) {
        Long productId = ((Number) request.get("productId")).longValue();
        Integer quantity = (Integer) request.get("quantity");
        
        return ResponseEntity.ok(orderService.addItemToOrder(orderId, productId, quantity));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id, 
                                                   @RequestBody Map<String, String> request) {
        String status = request.get("status");
        return ResponseEntity.ok(orderService.updateOrderStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}
