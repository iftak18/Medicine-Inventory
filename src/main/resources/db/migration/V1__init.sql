-- Flyway V1: Initial schema
CREATE TABLE IF NOT EXISTS medicine (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(255) NOT NULL,
  brand VARCHAR(255), strength VARCHAR(50), form VARCHAR(50),
  salt VARCHAR(255), pack_size VARCHAR(50), sku VARCHAR(100) UNIQUE,
  hsn VARCHAR(50), mrp DECIMAL(10,2),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NULL
);

CREATE TABLE IF NOT EXISTS stock (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  medicine_id BIGINT NOT NULL,
  batch_number VARCHAR(100), expiry_date DATE,
  current_qty INT NOT NULL, purchase_cost DECIMAL(10,2), location VARCHAR(255),
  updated_at TIMESTAMP NULL,
  version INT NOT NULL DEFAULT 0,
  CONSTRAINT fk_stock_medicine FOREIGN KEY (medicine_id) REFERENCES medicine(id)
);

CREATE TABLE IF NOT EXISTS stock_audit (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  stock_id BIGINT NOT NULL,
  delta_qty INT NOT NULL, reason VARCHAR(255), user_id VARCHAR(100),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_audit_stock FOREIGN KEY (stock_id) REFERENCES stock(id)
);

CREATE TABLE IF NOT EXISTS price (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  medicine_id BIGINT NOT NULL,
  currency VARCHAR(3) NOT NULL DEFAULT 'INR', amount DECIMAL(10,2) NOT NULL,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_price_medicine FOREIGN KEY (medicine_id) REFERENCES medicine(id),
  UNIQUE KEY uk_price_med_currency (medicine_id, currency)
);
