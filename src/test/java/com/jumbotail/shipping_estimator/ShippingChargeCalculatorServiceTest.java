package com.jumbotail.shipping_estimator;

import com.jumbotail.shipping_estimator.exception.InvalidRequestException;
import com.jumbotail.shipping_estimator.service.ShippingChargeCalculatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ShippingChargeCalculatorService
 * Tests all shipping charge calculations and edge cases
 */
class ShippingChargeCalculatorServiceTest {

    private ShippingChargeCalculatorService calculatorService;

    @BeforeEach
    void setUp() {
        calculatorService = new ShippingChargeCalculatorService();
    }

    // ==================== Transport Mode Tests ====================

    @Test
    void testTransportMode_MiniVan_Under100km() {
        assertEquals("MINI_VAN", calculatorService.getTransportMode(50));
    }

    @Test
    void testTransportMode_MiniVan_Exactly100km() {
        assertEquals("MINI_VAN", calculatorService.getTransportMode(100));
    }

    @Test
    void testTransportMode_Truck_Between100And500km() {
        assertEquals("TRUCK", calculatorService.getTransportMode(300));
    }

    @Test
    void testTransportMode_Truck_Exactly500km() {
        assertEquals("TRUCK", calculatorService.getTransportMode(500));
    }

    @Test
    void testTransportMode_Aeroplane_Over500km() {
        assertEquals("AEROPLANE", calculatorService.getTransportMode(1000));
    }

    // ==================== Shipping Charge Tests ====================

    @Test
    void testStandardShipping_MiniVan() {
    
        double charge = calculatorService
            .calculateShippingCharge(50, 1.0, "standard");
        assertEquals(160.0, charge);
    }

    @Test
    void testStandardShipping_Truck() {
    
        double charge = calculatorService
            .calculateShippingCharge(200, 1.0, "standard");
        assertEquals(410.0, charge);
    }

    @Test
    void testStandardShipping_Aeroplane() {
     
        double charge = calculatorService
            .calculateShippingCharge(1000, 1.0, "standard");
        assertEquals(1010.0, charge);
    }

    @Test
    void testExpressShipping_ExtraCharge() {
      
        double charge = calculatorService
            .calculateShippingCharge(1000, 1.0, "express");
        assertEquals(1011.2, charge);
    }

    @Test
    void testExpressShipping_HeavyProduct() {
      
        double charge = calculatorService
            .calculateShippingCharge(1000, 10.0, "express");
        assertEquals(10022.0, charge);
    }

    // ==================== Edge Case Tests ====================

    @Test
    void testInvalidDeliverySpeed_ThrowsException() {
        assertThrows(InvalidRequestException.class, () ->
            calculatorService.calculateShippingCharge(
                100, 1.0, "superfast"));
    }

    @Test
    void testNullDeliverySpeed_ThrowsException() {
        assertThrows(InvalidRequestException.class, () ->
            calculatorService.calculateShippingCharge(
                100, 1.0, null));
    }

    @Test
    void testCaseInsensitiveDeliverySpeed() {
        
        double charge1 = calculatorService
            .calculateShippingCharge(50, 1.0, "STANDARD");
        double charge2 = calculatorService
            .calculateShippingCharge(50, 1.0, "standard");
        assertEquals(charge1, charge2);
    }

    @Test
    void testZeroDistance() {
      
        double charge = calculatorService
            .calculateShippingCharge(0, 1.0, "standard");
        assertEquals(10.0, charge);
    }
}