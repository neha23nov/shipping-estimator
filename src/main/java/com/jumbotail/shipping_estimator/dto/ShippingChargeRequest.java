package com.jumbotail.shipping_estimator.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Request object for shipping charge calculation API
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShippingChargeRequest {
    private Long sellerId;
    private Long customerId;
    private Long productId;
    private String deliverySpeed;
}