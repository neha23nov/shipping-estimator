package com.jumbotail.shipping_estimator.controller;


import com.jumbotail.shipping_estimator.dto.ShippingChargeRequest;
import com.jumbotail.shipping_estimator.dto.ShippingChargeResponse;
import com.jumbotail.shipping_estimator.service.ShippingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for shipping charge APIs
 */
@RestController
@RequestMapping("/api/v1/shipping-charge")
@RequiredArgsConstructor
public class ShippingController {

    private final ShippingService shippingService;

    /**
     * API 2: Get shipping charge from warehouse to customer
     * GET /api/v1/shipping-charge?warehouseId=1&customerId=1&productId=1&deliverySpeed=standard
     */
    @GetMapping
    public ResponseEntity<ShippingChargeResponse> getShippingCharge(
            @RequestParam Long warehouseId,
            @RequestParam Long customerId,
            @RequestParam Long productId,
            @RequestParam String deliverySpeed) {

        ShippingChargeResponse response = shippingService
                .calculateShippingFromWarehouse(
                    warehouseId, customerId, productId, deliverySpeed);

        return ResponseEntity.ok(response);
    }

    /**
     * API 3: Calculate full shipping charge for seller to customer
     * POST /api/v1/shipping-charge/calculate
     */
    
    @PostMapping("/calculate")
    public ResponseEntity<ShippingChargeResponse> calculateShippingCharge(
            @RequestBody ShippingChargeRequest request) {

        ShippingChargeResponse response = shippingService
                .calculateFullShippingCharge(request);

        return ResponseEntity.ok(response);
    }
}