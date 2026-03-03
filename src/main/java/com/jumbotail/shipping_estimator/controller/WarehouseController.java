package com.jumbotail.shipping_estimator.controller;



import com.jumbotail.shipping_estimator.dto.WarehouseResponse;
import com.jumbotail.shipping_estimator.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for warehouse related APIs
 */
@RestController
@RequestMapping("/api/v1/warehouse")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    /**
     * API 1: Get nearest warehouse for a seller
     * GET /api/v1/warehouse/nearest?sellerId=1
     */
    @GetMapping("/nearest")
    public ResponseEntity<WarehouseResponse> getNearestWarehouse(
            @RequestParam Long sellerId) {

        WarehouseResponse response = warehouseService
                .findNearestWarehouse(sellerId);

        return ResponseEntity.ok(response);
    }
}