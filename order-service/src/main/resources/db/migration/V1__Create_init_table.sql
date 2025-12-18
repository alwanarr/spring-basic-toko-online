
CREATE TABLE orders (
                        id BIGSERIAL PRIMARY KEY,
                        order_number VARCHAR(50) NOT NULL UNIQUE,
                        customer_id BIGINT NOT NULL,
                        order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    -- Status: PENDING, PAID, PROCESSING, SHIPPED, DELIVERED, CANCELLED
                        subtotal DECIMAL(12, 2) ,
                        discount_amount DECIMAL(12, 2) DEFAULT 0,
                        tax_amount DECIMAL(12, 2) DEFAULT 0,
                        shipping_cost DECIMAL(12, 2) DEFAULT 0,
                        total_amount DECIMAL(12, 2) NOT NULL,
                        payment_method VARCHAR(50),
                        shipping_address TEXT NOT NULL,
                        notes TEXT,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        CHECK (status IN ('PENDING', 'PAID', 'PROCESSING', 'SHIPPED', 'DELIVERED', 'CANCELLED'))
);


CREATE TABLE order_items (
                             id BIGSERIAL PRIMARY KEY,
                             order_id BIGINT NOT NULL,
                             product_id BIGINT NOT NULL,
                             product_name VARCHAR(255) NOT NULL,
                             quantity INT NOT NULL CHECK (quantity > 0),
                             unit_price DECIMAL(12, 2) NOT NULL,
                             discount_amount DECIMAL(12, 2) DEFAULT 0,
                             subtotal DECIMAL(12, 2) NOT NULL,
                             created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                             FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE
);

CREATE TABLE order_status_history (
                                      id BIGSERIAL PRIMARY KEY,
                                      order_id BIGINT NOT NULL,
                                      old_status VARCHAR(20),
                                      new_status VARCHAR(20) NOT NULL,
                                      changed_by VARCHAR(100),
                                      notes TEXT,
                                      changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                      FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE
);


CREATE TABLE vouchers (
                          id BIGSERIAL PRIMARY KEY,
                          code VARCHAR(50) NOT NULL UNIQUE,
                          discount_type VARCHAR(20) NOT NULL, -- PERCENTAGE, FIXED_AMOUNT
                          discount_value DECIMAL(12, 2) NOT NULL,
                          min_purchase DECIMAL(12, 2) DEFAULT 0,
                          max_discount DECIMAL(12, 2),
                          usage_limit INT,
                          used_count INT DEFAULT 0,
                          valid_from TIMESTAMP NOT NULL,
                          valid_until TIMESTAMP NOT NULL,
                          is_active BOOLEAN DEFAULT true,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          CHECK (discount_type IN ('PERCENTAGE', 'FIXED_AMOUNT'))
);
