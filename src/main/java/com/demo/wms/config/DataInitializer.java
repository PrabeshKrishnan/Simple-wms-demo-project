package com.demo.wms.config;

import com.demo.wms.model.*;
import com.demo.wms.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Data initialization class to load sample data on startup
 * Great for demonstrating GitHub Copilot's understanding of data structures
 */
@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final InventoryRepository inventoryRepository;
    private final OrderRepository orderRepository;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // Create Warehouses
            Warehouse warehouse1 = new Warehouse();
            warehouse1.setCode("WH-001");
            warehouse1.setName("Central Warehouse");
            warehouse1.setAddress("123 Main Street");
            warehouse1.setCity("New York");
            warehouse1.setState("NY");
            warehouse1.setZipCode("10001");
            warehouse1.setCountry("USA");
            warehouse1.setPhone("+1-555-0101");
            warehouse1.setEmail("central@warehouse.com");
            warehouse1.setCapacity(10000);
            warehouse1.setStatus("ACTIVE");
            warehouseRepository.save(warehouse1);

            Warehouse warehouse2 = new Warehouse();
            warehouse2.setCode("WH-002");
            warehouse2.setName("West Coast Warehouse");
            warehouse2.setAddress("456 Pacific Ave");
            warehouse2.setCity("Los Angeles");
            warehouse2.setState("CA");
            warehouse2.setZipCode("90001");
            warehouse2.setCountry("USA");
            warehouse2.setPhone("+1-555-0102");
            warehouse2.setEmail("westcoast@warehouse.com");
            warehouse2.setCapacity(8000);
            warehouse2.setStatus("ACTIVE");
            warehouseRepository.save(warehouse2);

            Warehouse warehouse3 = new Warehouse();
            warehouse3.setCode("WH-003");
            warehouse3.setName("Southern Distribution Center");
            warehouse3.setAddress("789 Commerce Blvd");
            warehouse3.setCity("Houston");
            warehouse3.setState("TX");
            warehouse3.setZipCode("77001");
            warehouse3.setCountry("USA");
            warehouse3.setPhone("+1-555-0103");
            warehouse3.setEmail("south@warehouse.com");
            warehouse3.setCapacity(6000);
            warehouse3.setStatus("ACTIVE");
            warehouseRepository.save(warehouse3);

            // Create Products
            List<Product> products = new ArrayList<>();

            Product p1 = new Product();
            p1.setSku("LAPTOP-001");
            p1.setName("Business Laptop");
            p1.setDescription("High-performance laptop for business use");
            p1.setCategory("Electronics");
            p1.setPrice(new BigDecimal("1299.99"));
            p1.setUnit("piece");
            p1.setReorderLevel(10);
            p1.setReorderQuantity(50);
            products.add(p1);

            Product p2 = new Product();
            p2.setSku("DESK-001");
            p2.setName("Office Desk");
            p2.setDescription("Ergonomic office desk with adjustable height");
            p2.setCategory("Furniture");
            p2.setPrice(new BigDecimal("599.99"));
            p2.setUnit("piece");
            p2.setReorderLevel(5);
            p2.setReorderQuantity(20);
            products.add(p2);

            Product p3 = new Product();
            p3.setSku("CHAIR-001");
            p3.setName("Ergonomic Chair");
            p3.setDescription("Comfortable ergonomic office chair");
            p3.setCategory("Furniture");
            p3.setPrice(new BigDecimal("399.99"));
            p3.setUnit("piece");
            p3.setReorderLevel(8);
            p3.setReorderQuantity(30);
            products.add(p3);

            Product p4 = new Product();
            p4.setSku("MONITOR-001");
            p4.setName("27-inch Monitor");
            p4.setDescription("High-resolution 27-inch display");
            p4.setCategory("Electronics");
            p4.setPrice(new BigDecimal("449.99"));
            p4.setUnit("piece");
            p4.setReorderLevel(12);
            p4.setReorderQuantity(40);
            products.add(p4);

            Product p5 = new Product();
            p5.setSku("KEYBOARD-001");
            p5.setName("Mechanical Keyboard");
            p5.setDescription("Wireless mechanical keyboard");
            p5.setCategory("Electronics");
            p5.setPrice(new BigDecimal("149.99"));
            p5.setUnit("piece");
            p5.setReorderLevel(20);
            p5.setReorderQuantity(100);
            products.add(p5);

            Product p6 = new Product();
            p6.setSku("MOUSE-001");
            p6.setName("Wireless Mouse");
            p6.setDescription("Ergonomic wireless mouse");
            p6.setCategory("Electronics");
            p6.setPrice(new BigDecimal("59.99"));
            p6.setUnit("piece");
            p6.setReorderLevel(25);
            p6.setReorderQuantity(150);
            products.add(p6);

            Product p7 = new Product();
            p7.setSku("PAPER-001");
            p7.setName("A4 Paper Ream");
            p7.setDescription("500 sheets of A4 paper");
            p7.setCategory("Office Supplies");
            p7.setPrice(new BigDecimal("15.99"));
            p7.setUnit("ream");
            p7.setReorderLevel(50);
            p7.setReorderQuantity(200);
            products.add(p7);

            Product p8 = new Product();
            p8.setSku("PEN-001");
            p8.setName("Ballpoint Pen (Pack of 12)");
            p8.setDescription("Premium ballpoint pens");
            p8.setCategory("Office Supplies");
            p8.setPrice(new BigDecimal("9.99"));
            p8.setUnit("pack");
            p8.setReorderLevel(30);
            p8.setReorderQuantity(150);
            products.add(p8);

            productRepository.saveAll(products);

            // Create Inventory
            createInventory(products.get(0), warehouse1, 45);
            createInventory(products.get(0), warehouse2, 30);
            createInventory(products.get(1), warehouse1, 25);
            createInventory(products.get(2), warehouse1, 40);
            createInventory(products.get(2), warehouse2, 35);
            createInventory(products.get(3), warehouse1, 50);
            createInventory(products.get(3), warehouse2, 45);
            createInventory(products.get(4), warehouse1, 100);
            createInventory(products.get(4), warehouse2, 80);
            createInventory(products.get(4), warehouse3, 60);
            createInventory(products.get(5), warehouse1, 120);
            createInventory(products.get(5), warehouse2, 100);
            createInventory(products.get(6), warehouse1, 200);
            createInventory(products.get(6), warehouse2, 150);
            createInventory(products.get(6), warehouse3, 100);
            createInventory(products.get(7), warehouse1, 300);
            createInventory(products.get(7), warehouse2, 250);

            // Create Sample Orders
            Order order1 = createOrder(warehouse1, "OUTBOUND", "John Doe", 
                    "john.doe@example.com", "123 Customer St, New York, NY 10001", 
                    "PENDING");
            addOrderItem(order1, products.get(0), 2, products.get(0).getPrice());
            addOrderItem(order1, products.get(3), 2, products.get(3).getPrice());
            orderRepository.save(order1);

            Order order2 = createOrder(warehouse2, "OUTBOUND", "Jane Smith", 
                    "jane.smith@example.com", "456 Client Ave, Los Angeles, CA 90001", 
                    "PROCESSING");
            addOrderItem(order2, products.get(2), 5, products.get(2).getPrice());
            addOrderItem(order2, products.get(4), 10, products.get(4).getPrice());
            orderRepository.save(order2);

            Order order3 = createOrder(warehouse1, "INBOUND", "Supplier ABC", 
                    "supplier@abc.com", "789 Vendor Rd, Chicago, IL 60007", 
                    "COMPLETED");
            order3.setCompletedDate(LocalDateTime.now().minusDays(2));
            addOrderItem(order3, products.get(6), 100, products.get(6).getPrice());
            orderRepository.save(order3);

            System.out.println("==========================================================");
            System.out.println("Sample data loaded successfully!");
            System.out.println("==========================================================");
            System.out.println("Warehouses: " + warehouseRepository.count());
            System.out.println("Products: " + productRepository.count());
            System.out.println("Inventory Items: " + inventoryRepository.count());
            System.out.println("Orders: " + orderRepository.count());
            System.out.println("==========================================================");
        };
    }

    private void createInventory(Product product, Warehouse warehouse, int quantity) {
        Inventory inventory = new Inventory();
        inventory.setProduct(product);
        inventory.setWarehouse(warehouse);
        inventory.setQuantity(quantity);
        inventory.setReservedQuantity(0);
        inventory.setLastRestocked(LocalDateTime.now().minusDays(7));
        inventoryRepository.save(inventory);
    }

    private Order createOrder(Warehouse warehouse, String orderType, String customerName, 
                            String customerEmail, String shippingAddress, String status) {
        Order order = new Order();
        order.setOrderNumber("ORD-" + System.currentTimeMillis() + "-" + 
                String.format("%04d", (int)(Math.random() * 10000)));
        order.setWarehouse(warehouse);
        order.setOrderType(orderType);
        order.setStatus(status);
        order.setCustomerName(customerName);
        order.setCustomerEmail(customerEmail);
        order.setShippingAddress(shippingAddress);
        order.setOrderDate(LocalDateTime.now().minusDays(1));
        order.setTotalAmount(BigDecimal.ZERO);
        return order;
    }

    private void addOrderItem(Order order, Product product, int quantity, BigDecimal unitPrice) {
        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setUnitPrice(unitPrice);
        item.setTotalPrice(unitPrice.multiply(BigDecimal.valueOf(quantity)));
        order.getOrderItems().add(item);
        
        BigDecimal newTotal = order.getTotalAmount().add(item.getTotalPrice());
        order.setTotalAmount(newTotal);
    }
}
