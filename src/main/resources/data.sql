-- Fixed SKU values to match the required format (SKU- followed by 8 alphanumeric characters)
INSERT INTO products (name, description, sku, price, quantity, status)
VALUES ('Laptop', 'High-performance laptop with 16GB RAM', 'SKU-LAP12345', 999.99, 10, 'ACTIVE');

INSERT INTO products (name, description, sku, price, quantity, status)
VALUES ('Mouse', 'Wireless optical mouse', 'SKU-MOU67890', 29.99, 50, 'ACTIVE');

INSERT INTO products (name, description, sku, price, quantity, status)
VALUES ('Keyboard', 'Mechanical gaming keyboard', 'SKU-KEY54321', 89.99, 25, 'ACTIVE');