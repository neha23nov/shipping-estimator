package com.jumbotail.shipping_estimator.repository;



import com.jumbotail.shipping_estimator.model.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository for Warehouse - handles all database operations for warehouses
 */
@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

  
    List<Warehouse> findByActiveTrue();

    Warehouse findByName(String name);


    List<Warehouse> findByCity(String city);
}