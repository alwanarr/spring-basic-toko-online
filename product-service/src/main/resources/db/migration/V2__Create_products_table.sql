CREATE TABLE products (
                          id BIGSERIAL PRIMARY KEY,
                          category_id BIGINT NOT NULL,
                          sku VARCHAR(50) NOT NULL UNIQUE,
                          name VARCHAR(255) NOT NULL,
                          description TEXT,
                          price DECIMAL(12, 2) NOT NULL CHECK (price >= 0),
                          stock_quantity INT NOT NULL DEFAULT 0 CHECK (stock_quantity >= 0),
                          min_stock_level INT DEFAULT 10,
                          image_url VARCHAR(500),
                          is_active BOOLEAN DEFAULT true,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE RESTRICT
);
