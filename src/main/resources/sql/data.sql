USE retail_order_db;

-- Insert categories
INSERT INTO categories (name, description) VALUES
('Electronics', 'Phones, laptops, and accessories'),
('Clothing', 'Mens and womens apparel'),
('Groceries', 'Daily essentials and food items'),
('Furniture', 'Home and office furniture');

-- Insert products
INSERT INTO products (product_code, name, unit_price, stock_quantity, category_id, brand) VALUES
('PRD-001', 'Wireless Mouse', 599.00, 150, 1, 'Logitech'),
('PRD-002', 'USB-C Hub', 1299.00, 80, 1, 'Anker'),
('PRD-003', 'Cotton T-Shirt', 499.00, 300, 2, 'Jockey'),
('PRD-004', 'Basmati Rice 5kg', 450.00, 200, 3, 'India Gate'),
('PRD-005', 'Office Chair', 8999.00, 40, 4, 'Featherlite');

-- Insert customers
INSERT INTO customers (customer_code, first_name, last_name, email, phone, city, state, pincode) VALUES
('CUST-001', 'Durga', 'Parvathi', 'parvathi@email.com', '9876543210', 'Hyderabad', 'Telangana', '500001'),
('CUST-002', 'Lakshmi', 'Sita', 'Lakshmi@email.com', '9876543211', 'Vijayawada', 'Andhra Pradesh', '520001'),
('CUST-003', 'Saraswathi', 'Gowthami', 'saraswathi@email.com', '9876543212', 'Chennai', 'Tamil Nadu', '600001');