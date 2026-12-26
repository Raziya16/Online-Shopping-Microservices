-- MySQL 8.x. Run as a database administrator on the PROJECT server only.
CREATE DATABASE IF NOT EXISTS productdb;
CREATE DATABASE IF NOT EXISTS userdb;
CREATE DATABASE IF NOT EXISTS orderdb;
CREATE DATABASE IF NOT EXISTS paymentdb;

CREATE TABLE IF NOT EXISTS productdb.products (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  description VARCHAR(500),
  price DECIMAL(12,2) NOT NULL,
  quantity INT NOT NULL,
  CHECK (price > 0), CHECK (quantity >= 0)
);
CREATE TABLE IF NOT EXISTS userdb.users (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  email VARCHAR(180) NOT NULL UNIQUE,
  phone VARCHAR(30),
  address VARCHAR(300)
);
CREATE TABLE IF NOT EXISTS orderdb.shopping_orders (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL, product_id BIGINT NOT NULL,
  quantity INT NOT NULL, total_amount DECIMAL(18,2) NOT NULL,
  status ENUM('PENDING','CONFIRMED','PAYMENT_FAILED','CANCELLED') NOT NULL,
  created_at DATETIME(6) NOT NULL,
  CHECK (quantity > 0), CHECK (total_amount > 0)
);
CREATE TABLE IF NOT EXISTS paymentdb.payments (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  order_id BIGINT NOT NULL UNIQUE, amount DECIMAL(18,2) NOT NULL,
  status ENUM('SUCCESS','FAILED') NOT NULL, created_at DATETIME(6) NOT NULL,
  CHECK (amount > 0)
);
-- IDs across services are logical references, not cross-schema foreign keys.
-- Each microservice is responsible for its own schema.
