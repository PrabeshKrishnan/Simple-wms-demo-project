package com.demo.wms.service;

import com.demo.wms.model.Warehouse;
import com.demo.wms.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service class for Warehouse operations
 */
@Service
@RequiredArgsConstructor
@Transactional
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public List<Warehouse> getAllWarehouses() {
        return warehouseRepository.findAll();
    }

    public Warehouse getWarehouseById(Long id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));
    }

    public Warehouse getWarehouseByCode(String code) {
        return warehouseRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with code: " + code));
    }

    public List<Warehouse> getWarehousesByStatus(String status) {
        return warehouseRepository.findByStatus(status);
    }

    public List<Warehouse> getActiveWarehouses() {
        return warehouseRepository.findByStatus("ACTIVE");
    }

    public Warehouse createWarehouse(Warehouse warehouse) {
        // Check if code already exists
        warehouseRepository.findByCode(warehouse.getCode())
                .ifPresent(w -> {
                    throw new RuntimeException("Warehouse with code " + warehouse.getCode() + " already exists");
                });
        return warehouseRepository.save(warehouse);
    }

    public Warehouse updateWarehouse(Long id, Warehouse warehouseDetails) {
        Warehouse warehouse = getWarehouseById(id);
        
        warehouse.setName(warehouseDetails.getName());
        warehouse.setAddress(warehouseDetails.getAddress());
        warehouse.setCity(warehouseDetails.getCity());
        warehouse.setState(warehouseDetails.getState());
        warehouse.setZipCode(warehouseDetails.getZipCode());
        warehouse.setCountry(warehouseDetails.getCountry());
        warehouse.setPhone(warehouseDetails.getPhone());
        warehouse.setEmail(warehouseDetails.getEmail());
        warehouse.setCapacity(warehouseDetails.getCapacity());
        warehouse.setStatus(warehouseDetails.getStatus());
        
        return warehouseRepository.save(warehouse);
    }

    public void deleteWarehouse(Long id) {
        Warehouse warehouse = getWarehouseById(id);
        warehouseRepository.delete(warehouse);
    }
}
