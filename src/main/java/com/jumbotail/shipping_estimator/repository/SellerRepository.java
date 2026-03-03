package com.jumbotail.shipping_estimator.repository;



import com.jumbotail.shipping_estimator.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository for Seller - handles all database operations for sellers
 */
@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {

    Seller findByEmail(String email);


    List<Seller> findByActiveTrue();

  
    List<Seller> findByCity(String city);
}