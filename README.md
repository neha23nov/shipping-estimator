# Shipping Charge Estimator API
A B2B e-commerce shipping calculator for Jumbotail marketplace.
Built with Java 17 + Spring Boot 3.2 + H2 Database.

## How to Run

### Prerequisites
- Java 17
- Maven 3.9+

### Steps
```bash
mvn spring-boot:run
```
Server starts at: http://localhost:8080

---

## API Documentation

### API 1: Get Nearest Warehouse for Seller
```
GET /api/v1/warehouse/nearest?sellerId=1
```
**Response:**
```json
{
    "warehouseId": 1,
    "warehouseName": "BLR_Warehouse",
    "latitude": 12.99999,
    "longitude": 37.923273,
    "distanceKm": 35.19
}
```

---

### API 2: Get Shipping Charge from Warehouse to Customer
```
GET /api/v1/shipping-charge?warehouseId=1&customerId=1&productId=1&deliverySpeed=standard
```
**Response:**
```json
{
    "shippingCharge": 802.99,
    "transportMode": "AEROPLANE",
    "distanceKm": 1585.97,
    "deliverySpeed": "standard",
    "nearestWarehouse": {
        "warehouseId": 1,
        "warehouseName": "BLR_Warehouse",
        "latitude": 12.99999,
        "longitude": 37.923273,
        "distanceKm": 1585.97
    }
}
```

---

### API 3: Calculate Full Shipping Charge (Seller to Customer)
```
POST /api/v1/shipping-charge/calculate
```
**Request Body:**
```json
{
    "sellerId": 1,
    "customerId": 1,
    "productId": 1,
    "deliverySpeed": "express"
}
```
**Response:**
```json
{
    "shippingCharge": 803.59,
    "transportMode": "AEROPLANE",
    "distanceKm": 1585.97,
    "deliverySpeed": "express",
    "nearestWarehouse": {
        "warehouseId": 1,
        "warehouseName": "BLR_Warehouse",
        "latitude": 12.99999,
        "longitude": 37.923273,
        "distanceKm": 1585.97
    }
}
```

---

## Shipping Rules

| Distance | Transport Mode | Rate |
|----------|---------------|------|
| 0-100 km | Mini Van | Rs 3/km/kg |
| 100-500 km | Truck | Rs 2/km/kg |
| 500 km+ | Aeroplane | Rs 1/km/kg |

| Delivery Speed | Charge |
|---------------|--------|
| Standard | Rs 10 + shipping |
| Express | Rs 10 + Rs 1.2/kg + shipping |

---

## Project Structure
```
src/main/java/com/jumbotail/shippingestimator/
├── controller/     → API endpoints
├── service/        → Business logic
├── repository/     → Database queries
├── model/          → Entities
├── dto/            → Request/Response objects
└── exception/      → Error handling
```

---

## Sample Data
System comes preloaded with:
- 2 Warehouses (Bangalore, Mumbai)
- 3 Sellers (Nestle, Rice, Sugar)
- 3 Customers (Pune, Mumbai, Delhi)
- 3 Products (Maggie, Rice Bag, Sugar Bag)

---

## Error Handling
| Error | Status Code |
|-------|------------|
| Resource not found | 404 |
| Invalid parameters | 400 |
| Server error | 500 |

---

## H2 Database Console
View database at: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:shippingdb`
- Username: `sa`
- Password: (empty)