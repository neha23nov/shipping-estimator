package com.jumbotail.shipping_estimator.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Customer entity - represents a Kirana store that orders products
 */

@Data                 
@NoArgsConstructor     
@AllArgsConstructor    
@Entity                
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   
    private String name;

   
    private String phoneNumber;

  
    private String address;


    private String city;

  
    private String state;

   
    private String pincode;

 
    private Double latitude;
    private Double longitude;

  
    private Boolean active = true;
}