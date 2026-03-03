package com.jumbotail.shipping_estimator.repository;


import com.jumbotail.shipping_estimator.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository for Order - handles all database operations for orders
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

 
    List<Order> findByCustomerId(Long customerId);

  
    List<Order> findByWarehouseId(Long warehouseId);

 
    List<Order> findByStatus(Order.OrderStatus status);

  
    List<Order> findByDeliverySpeed(String deliverySpeed);
}
