-- Manual setup ONLY: replace CHOOSE_YOUR_OWN_PASSWORD locally before executing.
-- The Mac setup script creates its own random password instead.
CREATE USER IF NOT EXISTS 'shopping_app'@'localhost' IDENTIFIED BY 'CHOOSE_YOUR_OWN_PASSWORD';
GRANT ALL PRIVILEGES ON productdb.* TO 'shopping_app'@'localhost';
GRANT ALL PRIVILEGES ON userdb.* TO 'shopping_app'@'localhost';
GRANT ALL PRIVILEGES ON orderdb.* TO 'shopping_app'@'localhost';
GRANT ALL PRIVILEGES ON paymentdb.* TO 'shopping_app'@'localhost';
