package com.demo.wms.repository;

import com.demo.wms.model.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Warehouse entity
 */
@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

    Optional<Warehouse> findByCode(String code);

    List<Warehouse> findByStatus(String status);

    List<Warehouse> findByCity(String city);

    List<Warehouse> findByState(String state);

    List<Warehouse> findByCountry(String country);
}
