package com.jumbotail.shipping_estimator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * Main application class
 * EnableCaching - turns on caching for the whole app
 */
@SpringBootApplication
@EnableCaching
public class ShippingEstimatorApplication {
    public static void main(String[] args) {
        SpringApplication.run(ShippingEstimatorApplication.class, args);
    }
}