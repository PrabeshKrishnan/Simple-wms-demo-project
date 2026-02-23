package com.demo.wms.controller;

import com.demo.wms.service.InventoryService;
import com.demo.wms.service.OrderService;
import com.demo.wms.service.ProductService;
import com.demo.wms.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Home controller for web UI
 */
@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ProductService productService;
    private final WarehouseService warehouseService;
    private final InventoryService inventoryService;
    private final OrderService orderService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("warehouses", warehouseService.getAllWarehouses());
        model.addAttribute("inventory", inventoryService.getAllInventory());
        model.addAttribute("orders", orderService.getAllOrders());
        return "index";
    }

    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("categories", productService.getAllCategories());
        return "products";
    }

    @GetMapping("/warehouses")
    public String warehouses(Model model) {
        model.addAttribute("warehouses", warehouseService.getAllWarehouses());
        return "warehouses";
    }

    @GetMapping("/inventory")
    public String inventory(Model model) {
        model.addAttribute("inventory", inventoryService.getAllInventory());
        model.addAttribute("lowStock", inventoryService.getLowStockItems(20));
        return "inventory";
    }

    @GetMapping("/orders")
    public String orders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "orders";
    }
}
