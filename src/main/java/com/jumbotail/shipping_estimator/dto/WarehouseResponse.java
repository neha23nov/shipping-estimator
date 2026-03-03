package com.jumbotail.shipping_estimator.dto;



import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Response object for warehouse API
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WarehouseResponse {
    private Long warehouseId;
    private String warehouseName;
    private Double latitude;
    private Double longitude;
    private Double distanceKm;
}