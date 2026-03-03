
package com.jumbotail.shipping_estimator.service;

import org.springframework.cache.annotation.Cacheable;


import com.jumbotail.shipping_estimator.dto.WarehouseResponse;
import com.jumbotail.shipping_estimator.exception.ResourceNotFoundException;
import com.jumbotail.shipping_estimator.model.Seller;
import com.jumbotail.shipping_estimator.model.Warehouse;
import com.jumbotail.shipping_estimator.repository.SellerRepository;
import com.jumbotail.shipping_estimator.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service to handle warehouse operations
 * Main job: find nearest warehouse to a seller
 */
@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final SellerRepository sellerRepository;
    private final DistanceCalculatorService distanceCalculatorService;

    /**
     * Find the nearest warehouse to a seller
     * 
     * @param sellerId ID of the seller
     * @return WarehouseResponse with nearest warehouse details
     */
   
    @Cacheable(value = "nearestWarehouse", key = "#sellerId")
    public WarehouseResponse findNearestWarehouse(Long sellerId) {

        // Get seller or throw error if not found
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Seller not found with ID: " + sellerId));

        // Get all active warehouses
        List<Warehouse> warehouses = warehouseRepository.findByActiveTrue();

        if (warehouses.isEmpty()) {
            throw new ResourceNotFoundException(
                "No active warehouses found in the system");
        }

        // Find nearest warehouse using distance calculation
        Warehouse nearestWarehouse = null;
        double minDistance = Double.MAX_VALUE;

        for (Warehouse warehouse : warehouses) {
            double distance = distanceCalculatorService.calculateDistance(
                    seller.getLatitude(), seller.getLongitude(),
                    warehouse.getLatitude(), warehouse.getLongitude());

            if (distance < minDistance) {
                minDistance = distance;
                nearestWarehouse = warehouse;
            }
        }

        // Round distance to 2 decimal places
        double roundedDistance = Math.round(minDistance * 100.0) / 100.0;

        return new WarehouseResponse(
                nearestWarehouse.getId(),
                nearestWarehouse.getName(),
                nearestWarehouse.getLatitude(),
                nearestWarehouse.getLongitude(),
                roundedDistance);
    }
}