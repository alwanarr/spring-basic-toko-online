INSERT INTO categories (name, description) VALUES
                                               ('Electronics', 'Electronic devices and accessories'),
                                               ('Fashion', 'Clothing and fashion items'),
                                               ('Home & Living', 'Home decor and living essentials'),
                                               ('Books', 'Books and educational materials'),
                                               ('Sports', 'Sports equipment and accessories');

-- Insert Products
INSERT INTO products (category_id, sku, name, description, price, stock_quantity, min_stock_level) VALUES
                                                                                                       (1, 'ELEC-001', 'Wireless Mouse', 'Ergonomic wireless mouse with USB receiver', 150000, 50, 10),
                                                                                                       (1, 'ELEC-002', 'Mechanical Keyboard', 'RGB mechanical keyboard with blue switches', 850000, 30, 5),
                                                                                                       (1, 'ELEC-003', 'USB-C Hub', '7-in-1 USB-C hub with HDMI and card reader', 350000, 40, 10),
                                                                                                       (2, 'FASH-001', 'Cotton T-Shirt', 'Premium cotton t-shirt, various colors', 120000, 100, 20),
                                                                                                       (2, 'FASH-002', 'Denim Jeans', 'Slim fit denim jeans', 350000, 60, 15),
                                                                                                       (3, 'HOME-001', 'Coffee Maker', 'Automatic drip coffee maker', 450000, 25, 5),
                                                                                                       (4, 'BOOK-001', 'Java Programming Guide', 'Comprehensive guide to Java programming', 200000, 35, 10),
                                                                                                       (5, 'SPRT-001', 'Yoga Mat', 'Non-slip yoga mat with carrying bag', 180000, 45, 10);


INSERT INTO product_reviews (product_id, customer_id, rating, comment, created_at) VALUES
                                                                                       (1, 1, 5, 'Sangat nyaman digunakan! Ergonomis dan responsif. Worth the price!', '2024-11-15 10:30:00'),
                                                                                       (1, 2, 4, 'Mouse bagus, tapi baterai agak boros. Overall satisfied.', '2024-11-20 14:15:00'),
                                                                                       (1, 3, 5, 'Best wireless mouse I ever bought! Highly recommended.', '2024-12-01 09:20:00'),
                                                                                       (1, 1, 4, 'Repeat order, kualitas konsisten. Delivery cepat.', '2024-12-10 16:45:00'),
                                                                                       (1, 2, 5, 'Perfect for daily work. No lag at all!', '2024-12-12 11:00:00');

INSERT INTO product_reviews (product_id, customer_id, rating, comment, created_at) VALUES
                                                                                       (2, 1, 5, 'Suara click-nya memuaskan! RGB nya keren banget.', '2024-11-18 13:25:00'),
                                                                                       (2, 3, 5, 'Build quality premium, switches blue switches mantap!', '2024-11-25 15:40:00'),
                                                                                       (2, 2, 4, 'Keyboard bagus, tapi agak berisik untuk office environment.', '2024-12-03 10:15:00'),
                                                                                       (2, 1, 5, 'Gaming performance excellent! No ghosting.', '2024-12-08 20:30:00');

INSERT INTO product_reviews (product_id, customer_id, rating, comment, created_at) VALUES
                                                                                       (3, 2, 4, 'Semua port berfungsi dengan baik. HDMI output jernih.', '2024-11-22 09:10:00'),
                                                                                       (3, 3, 5, 'Must-have untuk laptop dengan USB-C! Very practical.', '2024-12-05 14:20:00'),
                                                                                       (3, 1, 4, 'Good quality, agak panas saat semua port dipakai bersamaan.', '2024-12-11 11:35:00');

INSERT INTO product_reviews (product_id, customer_id, rating, comment, created_at) VALUES
                                                                                       (4, 1, 5, 'Bahannya adem dan nyaman! Fit to body.', '2024-11-10 08:15:00'),
                                                                                       (4, 2, 5, 'Kualitas cotton premium, tidak berbulu setelah dicuci.', '2024-11-28 13:50:00'),
                                                                                       (4, 3, 4, 'Nice shirt, warna sedikit pudar setelah 3x cuci.', '2024-12-02 16:25:00'),
                                                                                       (4, 1, 5, 'Repeat order warna berbeda. Love it!', '2024-12-07 10:40:00'),
                                                                                       (4, 2, 4, 'Good value for money. Recommended!', '2024-12-13 15:10:00'),
                                                                                       (4, 3, 5, 'Size chart akurat, pas banget di badan.', '2024-12-14 09:30:00');

INSERT INTO product_reviews (product_id, customer_id, rating, comment, created_at) VALUES
                                                                                       (5, 2, 5, 'Slim fit nya pas! Bahan denim tebal dan berkualitas.', '2024-11-12 11:20:00'),
                                                                                       (5, 3, 4, 'Jeans bagus tapi agak kaku di awal, perlu beberapa kali pakai.', '2024-12-01 14:15:00'),
                                                                                       (5, 1, 5, 'Perfect fit and comfortable. Highly recommended!', '2024-12-09 10:25:00');

INSERT INTO product_reviews (product_id, customer_id, rating, comment, created_at) VALUES
                                                                                       (6, 1, 5, 'Kopi hasil seduhan enak! Auto-timer sangat membantu di pagi hari.', '2024-11-16 07:45:00'),
                                                                                       (6, 3, 4, 'Good coffee maker, noise level acceptable.', '2024-11-30 08:30:00'),
                                                                                       (6, 2, 5, 'Best investment for coffee lovers! Easy to clean.', '2024-12-06 09:15:00'),
                                                                                       (6, 1, 5, 'Repeat review: still working perfectly after 1 month!', '2024-12-15 07:50:00');

INSERT INTO product_reviews (product_id, customer_id, rating, comment, created_at) VALUES
                                                                                       (7, 1, 5, 'Comprehensive guide! Cocok untuk beginner sampai intermediate.', '2024-11-08 19:30:00'),
                                                                                       (7, 2, 5, 'Penjelasan detail dengan contoh kode yang lengkap. Recommended!', '2024-11-24 20:15:00'),
                                                                                       (7, 3, 4, 'Buku bagus, tapi beberapa chapter agak advance.', '2024-12-04 18:40:00'),
                                                                                       (7, 1, 5, 'Best Java book I ever read. Now buying for my friend!', '2024-12-10 19:20:00');
