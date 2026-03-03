package com.jumbotail.shipping_estimator.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Response object for shipping charge API
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShippingChargeResponse {
    private Double shippingCharge;
    private String transportMode;
    private Double distanceKm;
    private String deliverySpeed;
    private WarehouseResponse nearestWarehouse;
}