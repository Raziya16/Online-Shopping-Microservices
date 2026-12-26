-- Docker classroom credentials only. MySQL is not exposed to the host network.
CREATE USER IF NOT EXISTS 'shopping_app'@'%' IDENTIFIED BY 'shopping-local-demo';
GRANT ALL PRIVILEGES ON productdb.* TO 'shopping_app'@'%';
GRANT ALL PRIVILEGES ON userdb.* TO 'shopping_app'@'%';
GRANT ALL PRIVILEGES ON orderdb.* TO 'shopping_app'@'%';
GRANT ALL PRIVILEGES ON paymentdb.* TO 'shopping_app'@'%';
