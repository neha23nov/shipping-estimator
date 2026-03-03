package com.jumbotail.shipping_estimator.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Product entity - represents a product sold by a seller
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

 
    private String name;

   
    @ManyToOne
    @JoinColumn(name = "seller_id")
    private Seller seller;

    private Double price;

  
    private Double weightKg;

    
    private Double lengthCm;
    private Double widthCm;
    private Double heightCm;

  
    private String category;

    private Integer stockQuantity;

 
    private Boolean active = true;
}