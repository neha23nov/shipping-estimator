package com.jumbotail.shipping_estimator.service;



import com.jumbotail.shipping_estimator.exception.InvalidRequestException;
import org.springframework.stereotype.Service;

/**
 * Service to calculate shipping charges based on distance, weight and delivery speed
 * 
 * Transport modes:
 * - 0-100km: Mini Van @ Rs 3/km/kg
 * - 100-500km: Truck @ Rs 2/km/kg
 * - 500km+: Aeroplane @ Rs 1/km/kg
 * 
 * Delivery speeds:
 * - Standard: Rs 10 + shipping charge
 * - Express: Rs 10 + Rs 1.2/kg + shipping charge
 */
@Service
public class ShippingChargeCalculatorService {

    // Base courier charge for all deliveries
    private static final double BASE_CHARGE = 10.0;

    // Express extra charge per kg
    private static final double EXPRESS_CHARGE_PER_KG = 1.2;

    // Transport mode rates
    private static final double MINI_VAN_RATE = 3.0;  // Rs per km per kg
    private static final double TRUCK_RATE = 2.0;      // Rs per km per kg
    private static final double AEROPLANE_RATE = 1.0;  // Rs per km per kg

    /**
     * Get transport mode based on distance
     */
    public String getTransportMode(double distanceKm) {
        if (distanceKm <= 100) {
            return "MINI_VAN";
        } else if (distanceKm <= 500) {
            return "TRUCK";
        } else {
            return "AEROPLANE";
        }
    }

    /**
     * Get rate per km per kg based on transport mode
     */
    public double getTransportRate(String transportMode) {
        switch (transportMode) {
            case "MINI_VAN": return MINI_VAN_RATE;
            case "TRUCK": return TRUCK_RATE;
            case "AEROPLANE": return AEROPLANE_RATE;
            default: throw new InvalidRequestException(
                "Invalid transport mode: " + transportMode);
        }
    }

    /**
     * Calculate total shipping charge
     * 
     * @param distanceKm Distance in kilometers
     * @param weightKg Weight in kilograms
     * @param deliverySpeed "standard" or "express"
     * @return Total shipping charge in Rs
     */
    public double calculateShippingCharge(double distanceKm, 
                                         double weightKg, 
                                         String deliverySpeed) {

        // Validate delivery speed
        if (deliverySpeed == null || 
            (!deliverySpeed.equalsIgnoreCase("standard") && 
             !deliverySpeed.equalsIgnoreCase("express"))) {
            throw new InvalidRequestException(
                "Invalid delivery speed. Must be 'standard' or 'express'");
        }

        // Get transport mode and rate
        String transportMode = getTransportMode(distanceKm);
        double rate = getTransportRate(transportMode);

        // Calculate base shipping charge
        double shippingCharge = distanceKm * weightKg * rate;

        // Add base courier charge
        shippingCharge += BASE_CHARGE;

        // Add express charge if express delivery
        if (deliverySpeed.equalsIgnoreCase("express")) {
            shippingCharge += EXPRESS_CHARGE_PER_KG * weightKg;
        }

        // Round to 2 decimal places
        return Math.round(shippingCharge * 100.0) / 100.0;
    }
}