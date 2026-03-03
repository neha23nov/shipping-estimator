package com.jumbotail.shipping_estimator;

import com.jumbotail.shipping_estimator.service.DistanceCalculatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for DistanceCalculatorService
 * Tests Haversine formula distance calculations
 */
class DistanceCalculatorServiceTest {

    private DistanceCalculatorService distanceCalculatorService;

    @BeforeEach
    void setUp() {
        distanceCalculatorService = new DistanceCalculatorService();
    }

    @Test
    void testDistance_SameLocation_ReturnsZero() {
      
        double distance = distanceCalculatorService
            .calculateDistance(12.99999, 37.923273, 12.99999, 37.923273);
        assertEquals(0.0, distance, 0.01);
    }

    @Test
    void testDistance_BLRWarehouse_To_Customer() {
        
        double distance = distanceCalculatorService
            .calculateDistance(12.99999, 37.923273, 11.232, 23.445495);
 
        assertTrue(distance > 0);
    }

    @Test
    void testDistance_IsSymmetric() {
  
        double distanceAB = distanceCalculatorService
            .calculateDistance(12.99999, 37.923273, 11.232, 23.445495);
        double distanceBA = distanceCalculatorService
            .calculateDistance(11.232, 23.445495, 12.99999, 37.923273);
        assertEquals(distanceAB, distanceBA, 0.01);
    }

    @Test
    void testDistance_BLR_To_Mumbai_Reasonable() {
        
        double distance = distanceCalculatorService
            .calculateDistance(12.99999, 37.923273, 11.99999, 27.923273);
        assertTrue(distance > 0);
        assertTrue(distance < 5000); 
    }
}