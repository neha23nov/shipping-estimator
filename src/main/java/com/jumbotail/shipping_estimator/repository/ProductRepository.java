package com.jumbotail.shipping_estimator.repository;



import com.jumbotail.shipping_estimator.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository for Product - handles all database operations for products
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

  
    List<Product> findBySellerId(Long sellerId);

    List<Product> findByActiveTrue();

    List<Product> findByCategory(String category);

    List<Product> findBySellerIdAndActiveTrue(Long sellerId);
}