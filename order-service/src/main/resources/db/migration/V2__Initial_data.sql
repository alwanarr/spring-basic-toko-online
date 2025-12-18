INSERT INTO orders (order_number, customer_id, order_date, status, subtotal, discount_amount, tax_amount, shipping_cost, total_amount, payment_method, shipping_address, notes, created_at, updated_at) VALUES
                                                                                                                                                                                                            ('ORD-2024-0001', 1, '2025-11-10 10:30:00', 'DELIVERED', 1650000, 165000, 148500, 20000, 1653500, 'CREDIT_CARD', 'Jl. Sudirman No. 123, Jakarta Pusat, DKI Jakarta 10110', 'Please pack carefully', '2024-11-10 10:30:00', '2024-11-15 14:20:00'),
                                                                                                                                                                                                            ('ORD-2024-0002', 1, '2025-11-18 14:15:00', 'DELIVERED', 850000, 0, 85000, 15000, 950000, 'BANK_TRANSFER', 'Jl. Sudirman No. 123, Jakarta Pusat, DKI Jakarta 10110', NULL, '2024-11-18 14:15:00', '2024-11-22 09:30:00'),
                                                                                                                                                                                                            ('ORD-2024-0003', 1, '2025-11-25 09:20:00', 'DELIVERED', 470000, 47000, 42300, 15000, 480300, 'E_WALLET', 'Jl. Sudirman No. 123, Jakarta Pusat, DKI Jakarta 10110', 'Gift wrap please', '2024-11-25 09:20:00', '2024-11-29 16:45:00'),
                                                                                                                                                                                                            ('ORD-2024-0010', 1, '2025-12-05 11:30:00', 'SHIPPED', 720000, 0, 72000, 20000, 812000, 'CREDIT_CARD', 'Jl. Sudirman No. 123, Jakarta Pusat, DKI Jakarta 10110', NULL, '2024-12-05 11:30:00', '2024-12-10 08:15:00'),
                                                                                                                                                                                                            ('ORD-2024-0015', 1, '2025-12-12 16:20:00', 'PROCESSING', 600000, 60000, 54000, 15000, 609000, 'CREDIT_CARD', 'Jl. Sudirman No. 123, Jakarta Pusat, DKI Jakarta 10110', NULL, '2024-12-12 16:20:00', '2024-12-13 10:00:00');

-- Orders for Customer 2 (Jane Smith - SILVER tier)
INSERT INTO orders (order_number, customer_id, order_date, status, subtotal, discount_amount, tax_amount, shipping_cost, total_amount, payment_method, shipping_address, notes, created_at, updated_at) VALUES
                                                                                                                                                                                                            ('ORD-2024-0004', 2, '2025-11-12 13:45:00', 'DELIVERED', 270000, 0, 27000, 15000, 312000, 'BANK_TRANSFER', 'Jl. Thamrin No. 45, Jakarta Pusat, DKI Jakarta 10230', NULL, '2024-11-12 13:45:00', '2024-11-16 11:20:00'),
                                                                                                                                                                                                            ('ORD-2024-0005', 2, '2025-11-20 10:10:00', 'DELIVERED', 950000, 0, 95000, 20000, 1065000, 'CREDIT_CARD', 'Jl. Thamrin No. 45, Jakarta Pusat, DKI Jakarta 10230', 'Deliver before 5 PM', '2024-11-20 10:10:00', '2024-11-24 15:30:00'),
                                                                                                                                                                                                            ('ORD-2024-0008', 2, '2025-12-01 15:30:00', 'DELIVERED', 1300000, 130000, 117000, 25000, 1312000, 'E_WALLET', 'Jl. Thamrin No. 45, Jakarta Pusat, DKI Jakarta 10230', NULL, '2024-12-01 15:30:00', '2024-12-06 09:45:00'),
                                                                                                                                                                                                            ('ORD-2024-0012', 2, '2025-12-08 09:15:00', 'DELIVERED', 350000, 0, 35000, 15000, 400000, 'BANK_TRANSFER', 'Jl. Thamrin No. 45, Jakarta Pusat, DKI Jakarta 10230', NULL, '2024-12-08 09:15:00', '2024-12-11 14:20:00');

-- Orders for Customer 3 (Bob Wilson - BRONZE tier)
INSERT INTO orders (order_number, customer_id, order_date, status, subtotal, discount_amount, tax_amount, shipping_cost, total_amount, payment_method, shipping_address, notes, created_at, updated_at) VALUES
                                                                                                                                                                                                            ('ORD-2024-0006', 3, '2025-11-22 11:20:00', 'DELIVERED', 240000, 24000, 21600, 15000, 252600, 'COD', 'Jl. Gatot Subroto No. 78, Jakarta Selatan, DKI Jakarta 12930', 'Call before delivery', '2024-11-22 11:20:00', '2024-11-26 10:15:00'),
                                                                                                                                                                                                            ('ORD-2024-0009', 3, '2025-12-03 14:50:00', 'DELIVERED', 350000, 0, 35000, 15000, 400000, 'BANK_TRANSFER', 'Jl. Gatot Subroto No. 78, Jakarta Selatan, DKI Jakarta 12930', NULL, '2024-12-03 14:50:00', '2024-12-07 16:30:00'),
                                                                                                                                                                                                            ('ORD-2024-0014', 3, '2025-12-11 10:40:00', 'PAID', 180000, 0, 18000, 15000, 213000, 'E_WALLET', 'Jl. Gatot Subroto No. 78, Jakarta Selatan, DKI Jakarta 12930', NULL, '2024-12-11 10:40:00', '2024-12-11 10:45:00');

-- Additional orders for variety
INSERT INTO orders (order_number, customer_id, order_date, status, subtotal, discount_amount, tax_amount, shipping_cost, total_amount, payment_method, shipping_address, notes, created_at, updated_at) VALUES
                                                                                                                                                                                                            ('ORD-2024-0007', 1, '2025-11-28 16:25:00', 'CANCELLED', 450000, 45000, 40500, 15000, 460500, 'CREDIT_CARD', 'Jl. Sudirman No. 123, Jakarta Pusat, DKI Jakarta 10110', 'Customer requested cancellation', '2024-11-28 16:25:00', '2024-11-29 08:20:00'),
                                                                                                                                                                                                            ('ORD-2024-0011', 2, '2025-12-06 13:10:00', 'CANCELLED', 700000, 0, 70000, 20000, 790000, 'BANK_TRANSFER', 'Jl. Thamrin No. 45, Jakarta Pusat, DKI Jakarta 10230', 'Wrong address provided', '2024-12-06 13:10:00', '2024-12-06 15:30:00'),
                                                                                                                                                                                                            ('ORD-2024-0013', 1, '2025-12-09 08:45:00', 'PENDING', 1200000, 0, 120000, 25000, 1345000, 'BANK_TRANSFER', 'Jl. Sudirman No. 123, Jakarta Pusat, DKI Jakarta 10110', 'Waiting for payment confirmation', '2024-12-09 08:45:00', '2024-12-09 08:45:00');


-- ====================================
-- ORDER ITEMS TABLE - Sample Data
-- ====================================

-- Order 1 Items (Customer 1) - ORD-2024-0001
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
                                                                                                                              (1, 1, 'Wireless Mouse', 2, 150000, 0, 300000, '2024-11-10 10:30:00'),
                                                                                                                              (1, 2, 'Mechanical Keyboard', 1, 850000, 0, 850000, '2024-11-10 10:30:00'),
                                                                                                                              (1, 3, 'USB-C Hub', 1, 350000, 0, 350000, '2024-11-10 10:30:00'),
                                                                                                                              (1, 8, 'Yoga Mat', 1, 180000, 30000, 150000, '2024-11-10 10:30:00');

-- Order 2 Items (Customer 1) - ORD-2024-0002
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
    (2, 2, 'Mechanical Keyboard', 1, 850000, 0, 850000, '2024-11-18 14:15:00');

-- Order 3 Items (Customer 1) - ORD-2024-0003
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
                                                                                                                              (3, 6, 'Coffee Maker', 1, 450000, 0, 450000, '2024-11-25 09:20:00'),
                                                                                                                              (3, 1, 'Wireless Mouse', 1, 150000, 30000, 120000, '2024-11-25 09:20:00');

-- Order 4 Items (Customer 2) - ORD-2024-0004
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
                                                                                                                              (4, 4, 'Cotton T-Shirt', 2, 120000, 0, 240000, '2024-11-12 13:45:00'),
                                                                                                                              (4, 1, 'Wireless Mouse', 1, 150000, 30000, 120000, '2024-11-12 13:45:00');

-- Order 5 Items (Customer 2) - ORD-2024-0005
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
                                                                                                                              (5, 2, 'Mechanical Keyboard', 1, 850000, 0, 850000, '2024-11-20 10:10:00'),
                                                                                                                              (5, 1, 'Wireless Mouse', 1, 150000, 30000, 120000, '2024-11-20 10:10:00');

-- Order 6 Items (Customer 3) - ORD-2024-0006
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
    (6, 4, 'Cotton T-Shirt', 2, 120000, 0, 240000, '2024-11-22 11:20:00');

-- Order 7 Items (Customer 1 - CANCELLED) - ORD-2024-0007
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
    (7, 6, 'Coffee Maker', 1, 450000, 0, 450000, '2024-11-28 16:25:00');

-- Order 8 Items (Customer 2) - ORD-2024-0008
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
                                                                                                                              (8, 2, 'Mechanical Keyboard', 1, 850000, 0, 850000, '2024-12-01 15:30:00'),
                                                                                                                              (8, 6, 'Coffee Maker', 1, 450000, 0, 450000, '2024-12-01 15:30:00');

-- Order 9 Items (Customer 3) - ORD-2024-0009
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
    (9, 3, 'USB-C Hub', 1, 350000, 0, 350000, '2025-12-03 14:50:00');

-- Order 10 Items (Customer 1) - ORD-2024-0010
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
                                                                                                                              (10, 4, 'Cotton T-Shirt', 3, 120000, 0, 360000, '2024-12-05 11:30:00'),
                                                                                                                              (10, 5, 'Denim Jeans', 1, 350000, 0, 350000, '2024-12-05 11:30:00');

-- Order 11 Items (Customer 2 - CANCELLED) - ORD-2024-0011
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
                                                                                                                              (11, 7, 'Java Programming Guide', 2, 200000, 0, 400000, '2024-12-06 13:10:00'),
                                                                                                                              (11, 1, 'Wireless Mouse', 2, 150000, 0, 300000, '2024-12-06 13:10:00');

-- Order 12 Items (Customer 2) - ORD-2024-0012
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
    (12, 3, 'USB-C Hub', 1, 350000, 0, 350000, '2025-12-08 09:15:00');

-- Order 13 Items (Customer 1 - PENDING) - ORD-2024-0013
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
                                                                                                                              (13, 2, 'Mechanical Keyboard', 1, 850000, 0, 850000, '2024-12-09 08:45:00'),
                                                                                                                              (13, 3, 'USB-C Hub', 1, 350000, 0, 350000, '2024-12-09 08:45:00');

-- Order 14 Items (Customer 3) - ORD-2024-0014
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
    (14, 8, 'Yoga Mat', 1, 180000, 0, 180000, '2024-12-11 10:40:00');

-- Order 15 Items (Customer 1) - ORD-2024-0015
INSERT INTO order_items (order_id, product_id, product_name, quantity, unit_price, discount_amount, subtotal, created_at) VALUES
    (15, 4, 'Cotton T-Shirt', 5, 120000, 0, 600000, '2024-12-12 16:20:00');


-- ====================================
-- ORDER STATUS HISTORY - Sample Data
-- ====================================

-- Order 1 Status History
INSERT INTO order_status_history (order_id, old_status, new_status, changed_by, notes, changed_at) VALUES
                                                                                                       (1, NULL, 'PENDING', 'SYSTEM', 'Order created', '2024-11-10 10:30:00'),
                                                                                                       (1, 'PENDING', 'PAID', 'PAYMENT_GATEWAY', 'Payment confirmed', '2024-11-10 10:35:00'),
                                                                                                       (1, 'PAID', 'PROCESSING', 'ADMIN', 'Order is being prepared', '2024-11-10 14:20:00'),
                                                                                                       (1, 'PROCESSING', 'SHIPPED', 'ADMIN', 'Shipped via JNE - Resi: JNE123456789', '2024-11-12 09:15:00'),
                                                                                                       (1, 'SHIPPED', 'DELIVERED', 'SYSTEM', 'Package delivered successfully', '2024-11-15 14:20:00');

-- Order 2 Status History
INSERT INTO order_status_history (order_id, old_status, new_status, changed_by, notes, changed_at) VALUES
                                                                                                       (2, NULL, 'PENDING', 'SYSTEM', 'Order created', '2024-11-18 14:15:00'),
                                                                                                       (2, 'PENDING', 'PAID', 'PAYMENT_GATEWAY', 'Bank transfer confirmed', '2024-11-18 16:30:00'),
                                                                                                       (2, 'PAID', 'PROCESSING', 'ADMIN', 'Order is being prepared', '2024-11-19 09:00:00'),
                                                                                                       (2, 'PROCESSING', 'SHIPPED', 'ADMIN', 'Shipped via JNE - Resi: JNE987654321', '2024-11-20 10:45:00'),
                                                                                                       (2, 'SHIPPED', 'DELIVERED', 'SYSTEM', 'Package delivered successfully', '2024-11-22 09:30:00');

-- Order 7 Status History (CANCELLED)
INSERT INTO order_status_history (order_id, old_status, new_status, changed_by, notes, changed_at) VALUES
                                                                                                       (7, NULL, 'PENDING', 'SYSTEM', 'Order created', '2024-11-28 16:25:00'),
                                                                                                       (7, 'PENDING', 'CANCELLED', 'CUSTOMER', 'Customer requested cancellation - wrong item selected', '2024-11-29 08:20:00');

-- Order 10 Status History
INSERT INTO order_status_history (order_id, old_status, new_status, changed_by, notes, changed_at) VALUES
                                                                                                       (10, NULL, 'PENDING', 'SYSTEM', 'Order created', '2024-12-05 11:30:00'),
                                                                                                       (10, 'PENDING', 'PAID', 'PAYMENT_GATEWAY', 'Payment confirmed', '2024-12-05 11:35:00'),
                                                                                                       (10, 'PAID', 'PROCESSING', 'ADMIN', 'Order is being prepared', '2024-12-06 08:15:00'),
                                                                                                       (10, 'PROCESSING', 'SHIPPED', 'ADMIN', 'Shipped via JNE - Resi: JNE555777888', '2024-12-08 10:30:00');
