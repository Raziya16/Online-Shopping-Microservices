# Development verification (not submission screenshots)

The six-module Maven reactor was compiled and packaged successfully in the development environment using Java 21. Four automated tests passed: ProductApiTest and UserApiTest (H2 integration tests), OrderServiceTest and PaymentServiceTest (unit tests). The development machine has a Java 21 runtime with the compiler module but no full JDK release metadata, so the local build used source/target 21 rather than the normal release flag; the project POM retains standard Java 21 settings for a full JDK.

All six applications then started successfully with the separate H2 demo profile. The following live HTTP smoke test through Eureka and Gateway succeeded:
discovery-server healthy
product-service healthy
user-service healthy
order-service healthy
payment-service healthy
api-gateway healthy
POST :8080/api/products -> 201
POST :8080/api/users -> 201
POST :8080/api/orders -> 201
POST :8080/api/payments -> 201
GET :8080/api/orders/1 -> 200
POST :8080/api/orders -> 201
POST :8080/api/payments -> 201
GET :8080/api/orders/2 -> 200
POST :8080/api/orders -> 409
PUT :8081/api/products/1 -> 200
DELETE :8081/api/products/1 -> 204
GET :8081/api/products/1 -> 404
FULL H2 SMOKE TEST PASSED

The test checked the calculated order total, successful payment -> CONFIRMED and unsuccessful payment -> PAYMENT_FAILED. Actual MySQL execution, Docker image deployment, and Postman Desktop screenshots still need to be completed on your machine. The H2 test is not evidence of a MySQL execution.
