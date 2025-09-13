-- Categories
INSERT INTO category (id, name, description) VALUES (1, 'Electronics', 'Electronic items');
INSERT INTO category (id, name, description) VALUES (2, 'Groceries', 'Daily grocery items');

-- Products
INSERT INTO product (id, name, category_id, price, quantity) VALUES (1, 'Laptop', 1, 55000, 10);
INSERT INTO product (id, name, category_id, price, quantity) VALUES (2, 'Smartphone', 1, 30000, 20);
INSERT INTO product (id, name, category_id, price, quantity) VALUES (3, 'Rice', 2, 45, 100);
INSERT INTO product (id, name, category_id, price, quantity) VALUES (4, 'Wheat Flour', 2, 55, 80);
