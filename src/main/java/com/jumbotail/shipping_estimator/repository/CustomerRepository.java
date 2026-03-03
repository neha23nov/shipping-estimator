package com.jumbotail.shipping_estimator.repository;


import com.jumbotail.shipping_estimator.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository for Customer - handles all database operations for customers
 * JpaRepository gives us free methods like findById, findAll, save, delete
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

   
    Customer findByPhoneNumber(String phoneNumber);

 
    List<Customer> findByActiveTrue();

  
    List<Customer> findByCity(String city);
}