# Actual execution evidence — capture on your laptop
No fabricated or stock screenshots. Use macOS Shift+Command+4 and save images under a folder named screenshots/ if required.

## First stage
- Java 21 and Maven version terminal output.
- MySQL setup output showing productdb, userdb, orderdb, paymentdb. Do not capture credentials.
- ProductServiceApplication startup on port 8081.
- Postman POST /api/products — 201 with generated id.
- GET list — 200; GET by id — 200; PUT — 200; DELETE — 204.
- Postman validation (400) and missing item (404), if time permits.
- MySQL query results showing products BEFORE deletion: execute SELECT * FROM productdb.products;.
  For the project-specific Mac server: run this in the shell:
  ```bash
  /opt/homebrew/opt/mysql@8.4/bin/mysql --defaults-file="$HOME/.online-shopping-mysql/root-client.cnf" --socket="$HOME/.online-shopping-mysql/mysql.sock" -e "SELECT * FROM productdb.products;"
  ```

## Integrated services
- Full startup terminal output, showing all six services healthy.
- Eureka dashboard http://localhost:8761, four business service registrations and gateway.
- Postman POST user (201), POST order (201 PENDING), POST payment (201 SUCCESS), GET order (200 CONFIRMED).
- Failed payment example and cancelled order.
- Gateway requests at port 8080.
- MySQL records for all four schemas:
  ```bash
  /opt/homebrew/opt/mysql@8.4/bin/mysql --defaults-file="$HOME/.online-shopping-mysql/root-client.cnf" --socket="$HOME/.online-shopping-mysql/mysql.sock" < database/verify.sql
  ```
- Docker optional evidence: docker compose ps and actual API responses.

Suggested submission: project source, database SQL, architecture.png, filled project documentation, and actual screenshot files.
