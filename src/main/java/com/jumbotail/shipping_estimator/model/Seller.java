package com.jumbotail.shipping_estimator.model;



import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Seller entity - represents a seller who sells products on the marketplace
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sellers")
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

 
    private String phoneNumber;

  
    private String email;

 
    private String address;

  
    private String city;

   
    private String state;

 
    private Double latitude;
    private Double longitude;


    private Boolean active = true;
}