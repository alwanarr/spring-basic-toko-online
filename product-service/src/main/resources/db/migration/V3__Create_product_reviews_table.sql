CREATE TABLE product_reviews (
                                 id BIGSERIAL PRIMARY KEY,
                                 product_id BIGINT NOT NULL,
                                 customer_id BIGINT NOT NULL,
                                 rating INT NOT NULL CHECK (rating BETWEEN 1 AND 5),
                                 comment TEXT,
                                 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                 FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);
