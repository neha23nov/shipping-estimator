-- Insert Warehouses
INSERT INTO warehouses (name, address, city, state, pincode, latitude, longitude, capacity_kg, active) VALUES
('BLR_Warehouse', 'Whitefield, Bangalore', 'Bangalore', 'Karnataka', '560066', 12.99999, 37.923273, 50000.0, true),
('MUMB_Warehouse', 'Andheri East, Mumbai', 'Mumbai', 'Maharashtra', '400069', 11.99999, 27.923273, 60000.0, true);

-- Insert Sellers
INSERT INTO sellers (name, phone_number, email, address, city, state, latitude, longitude, active) VALUES
('Nestle Seller', '9876543210', 'nestle@seller.com', 'MG Road, Bangalore', 'Bangalore', 'Karnataka', 12.97, 37.60, true),
('Rice Seller', '9876543211', 'rice@seller.com', 'Dadar, Mumbai', 'Mumbai', 'Maharashtra', 12.00, 28.00, true),
('Sugar Seller', '9876543212', 'sugar@seller.com', 'Connaught Place, Delhi', 'Delhi', 'Delhi', 13.50, 35.00, true);

-- Insert Customers
INSERT INTO customers (name, phone_number, address, city, state, pincode, latitude, longitude, active) VALUES
('Shree Kirana Store', '9847000001', 'Gandhi Nagar, Pune', 'Pune', 'Maharashtra', '411001', 11.232, 23.445495, true),
('Andheri Mini Mart', '9101000002', 'Andheri West, Mumbai', 'Mumbai', 'Maharashtra', '400058', 17.232, 33.445495, true),
('Delhi Kirana', '9101000003', 'Lajpat Nagar, Delhi', 'Delhi', 'Delhi', '110024', 14.500, 30.000, true);

-- Insert Products
INSERT INTO products (name, seller_id, price, weight_kg, length_cm, width_cm, height_cm, category, stock_quantity, active) VALUES
('Maggie 500g Packet', 1, 10.0, 0.5, 10.0, 10.0, 10.0, 'Food', 1000, true),
('Rice Bag 10Kg', 2, 500.0, 10.0, 1000.0, 800.0, 500.0, 'Food', 500, true),
('Sugar Bag 25kg', 3, 700.0, 25.0, 1000.0, 900.0, 600.0, 'Food', 300, true);