package com.jumbotail.shipping_estimator.model;



import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Warehouse entity - represents a warehouse where sellers drop off products
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "warehouses")
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

  
    private String name;


    private String address;


    private String city;

  
    private String state;

 
    private String pincode;

  
    private Double latitude;
    private Double longitude;


    private Double capacityKg;

 
    private Boolean active = true;
}