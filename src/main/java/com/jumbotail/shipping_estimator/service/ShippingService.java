package com.jumbotail.shipping_estimator.service;
import org.springframework.cache.annotation.Cacheable;





import com.jumbotail.shipping_estimator.dto.ShippingChargeRequest;
import com.jumbotail.shipping_estimator.dto.ShippingChargeResponse;
import com.jumbotail.shipping_estimator.dto.WarehouseResponse;
import com.jumbotail.shipping_estimator.exception.ResourceNotFoundException;
import com.jumbotail.shipping_estimator.exception.InvalidRequestException;
import com.jumbotail.shipping_estimator.model.Customer;
import com.jumbotail.shipping_estimator.model.Product;
import com.jumbotail.shipping_estimator.model.Warehouse;
import com.jumbotail.shipping_estimator.repository.CustomerRepository;
import com.jumbotail.shipping_estimator.repository.ProductRepository;
import com.jumbotail.shipping_estimator.repository.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Main shipping service - handles all shipping charge calculations
 */
@Service
@RequiredArgsConstructor
public class ShippingService {

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final DistanceCalculatorService distanceCalculatorService;
    private final ShippingChargeCalculatorService shippingChargeCalculatorService;
    private final WarehouseService warehouseService;

    /**
     * Calculate shipping charge from a warehouse to a customer
     * 
     * @param warehouseId ID of the warehouse
     * @param customerId ID of the customer
     * @param productId ID of the product
     * @param deliverySpeed "standard" or "express"
     * @return ShippingChargeResponse with charge details
     */
   @Cacheable(value = "shippingCharge", 
           key = "#warehouseId + '-' + #customerId + '-' + #productId + '-' + #deliverySpeed")
public ShippingChargeResponse calculateShippingFromWarehouse(
        Long warehouseId, Long customerId, 
        Long productId, String deliverySpeed) {

        // Validate inputs
        if (warehouseId == null || customerId == null) {
            throw new InvalidRequestException(
                "warehouseId and customerId are required");
        }

        // Get warehouse
        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Warehouse not found with ID: " + warehouseId));

        // Get customer
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Customer not found with ID: " + customerId));

        // Get product
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Product not found with ID: " + productId));

        // Calculate distance from warehouse to customer
        double distanceKm = distanceCalculatorService.calculateDistance(
                warehouse.getLatitude(), warehouse.getLongitude(),
                customer.getLatitude(), customer.getLongitude());

        // Get transport mode
        String transportMode = shippingChargeCalculatorService
                .getTransportMode(distanceKm);

        // Calculate shipping charge
        double shippingCharge = shippingChargeCalculatorService
                .calculateShippingCharge(
                    distanceKm, product.getWeightKg(), deliverySpeed);

        // Build warehouse response
        WarehouseResponse warehouseResponse = new WarehouseResponse(
                warehouse.getId(),
                warehouse.getName(),
                warehouse.getLatitude(),
                warehouse.getLongitude(),
                Math.round(distanceKm * 100.0) / 100.0);

        return new ShippingChargeResponse(
                shippingCharge,
                transportMode,
                Math.round(distanceKm * 100.0) / 100.0,
                deliverySpeed,
                warehouseResponse);
    }

    /**
     * Calculate full shipping charge for seller to customer
     * Combines nearest warehouse finding + shipping charge calculation
     * 
     * @param request ShippingChargeRequest with sellerId, customerId, productId, deliverySpeed
     * @return ShippingChargeResponse with full details
     */
    public ShippingChargeResponse calculateFullShippingCharge(
            ShippingChargeRequest request) {

        // Validate request
        if (request.getSellerId() == null || 
            request.getCustomerId() == null || 
            request.getProductId() == null) {
            throw new InvalidRequestException(
                "sellerId, customerId and productId are required");
        }

        // Find nearest warehouse to seller
        WarehouseResponse nearestWarehouse = warehouseService
                .findNearestWarehouse(request.getSellerId());

        // Calculate shipping from that warehouse to customer
        return calculateShippingFromWarehouse(
                nearestWarehouse.getWarehouseId(),
                request.getCustomerId(),
                request.getProductId(),
                request.getDeliverySpeed());
    }
}