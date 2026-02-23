package com.demo.wms.service;

import com.demo.wms.model.Order;
import com.demo.wms.model.OrderItem;
import com.demo.wms.model.Product;
import com.demo.wms.model.Warehouse;
import com.demo.wms.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Service class for Order operations
 */
@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService;
    private final WarehouseService warehouseService;
    private final InventoryService inventoryService;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    public Order getOrderByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new RuntimeException("Order not found with number: " + orderNumber));
    }

    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    public List<Order> getOrdersByType(String orderType) {
        return orderRepository.findByOrderType(orderType);
    }

    public List<Order> getOrdersByWarehouse(Long warehouseId) {
        return orderRepository.findByWarehouseId(warehouseId);
    }

    public Order createOrder(Long warehouseId, String orderType, String customerName, 
                           String customerEmail, String shippingAddress, String notes) {
        Warehouse warehouse = warehouseService.getWarehouseById(warehouseId);
        
        Order order = new Order();
        order.setOrderNumber(generateOrderNumber());
        order.setWarehouse(warehouse);
        order.setOrderType(orderType);
        order.setStatus("PENDING");
        order.setCustomerName(customerName);
        order.setCustomerEmail(customerEmail);
        order.setShippingAddress(shippingAddress);
        order.setNotes(notes);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(BigDecimal.ZERO);
        
        return orderRepository.save(order);
    }

    public Order addItemToOrder(Long orderId, Long productId, Integer quantity) {
        Order order = getOrderById(orderId);
        Product product = productService.getProductById(productId);
        
        if (!"PENDING".equals(order.getStatus())) {
            throw new RuntimeException("Cannot add items to order with status: " + order.getStatus());
        }
        
        OrderItem orderItem = new OrderItem();
        orderItem.setProduct(product);
        orderItem.setQuantity(quantity);
        orderItem.setUnitPrice(product.getPrice());
        
        order.addOrderItem(orderItem);
        
        // Recalculate total amount
        BigDecimal total = order.getOrderItems().stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(total);
        
        return orderRepository.save(order);
    }

    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        String oldStatus = order.getStatus();
        order.setStatus(status);
        
        // Handle inventory operations based on status change
        if ("PROCESSING".equals(status) && "PENDING".equals(oldStatus)) {
            // Reserve inventory for outbound orders
            if ("OUTBOUND".equals(order.getOrderType())) {
                for (OrderItem item : order.getOrderItems()) {
                    inventoryService.reserveStock(
                            item.getProduct().getId(),
                            order.getWarehouse().getId(),
                            item.getQuantity()
                    );
                }
            }
        } else if ("COMPLETED".equals(status)) {
            order.setCompletedDate(LocalDateTime.now());
            
            // Update inventory for completed orders
            if ("OUTBOUND".equals(order.getOrderType())) {
                for (OrderItem item : order.getOrderItems()) {
                    inventoryService.removeStock(
                            item.getProduct().getId(),
                            order.getWarehouse().getId(),
                            item.getQuantity()
                    );
                }
            } else if ("INBOUND".equals(order.getOrderType())) {
                for (OrderItem item : order.getOrderItems()) {
                    inventoryService.addStock(
                            item.getProduct().getId(),
                            order.getWarehouse().getId(),
                            item.getQuantity()
                    );
                }
            }
        } else if ("CANCELLED".equals(status) && "PROCESSING".equals(oldStatus)) {
            // Release reserved inventory for cancelled outbound orders
            if ("OUTBOUND".equals(order.getOrderType())) {
                for (OrderItem item : order.getOrderItems()) {
                    inventoryService.releaseReservedStock(
                            item.getProduct().getId(),
                            order.getWarehouse().getId(),
                            item.getQuantity()
                    );
                }
            }
        }
        
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        
        if ("COMPLETED".equals(order.getStatus())) {
            throw new RuntimeException("Cannot delete completed order");
        }
        
        orderRepository.delete(order);
    }

    private String generateOrderNumber() {
        return "ORD-" + System.currentTimeMillis() + "-" + 
                UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
