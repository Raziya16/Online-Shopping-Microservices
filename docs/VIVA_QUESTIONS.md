# Quick Viva Preparation

**1. What is microservices architecture?** A system split into services responsible for different business capabilities, independently executable and communicating over defined interfaces.

**2. Why four schemas?** Ownership and isolation. Each service writes its own database. Orders store user/product IDs as references and call the respective APIs.

**3. Why Spring Boot?** Starter dependencies, embedded server, auto-configuration, dependency injection and easy REST API creation.

**4. Explain Product Service.** ProductController handles HTTP; ProductService implements CRUD; ProductRepository extends JpaRepository; Product maps to products table. Validation protects inputs.

**5. What is JPA?** Specification for object-relational mapping; Hibernate is the implementation used here. JpaRepository gives save, findAll, findById, delete and more.

**6. Explain @RestController, @Service, @Entity.** REST controller serializes results to JSON, service marks a business component, and entity describes a persistent object. @Id and @GeneratedValue define the generated primary key.

**7. What is dependency injection?** Spring provides the dependencies to a class via its constructor, making components testable and loosely coupled.

**8. What is Eureka?** A registry where participating services register their addresses. Gateway resolves service names through discovery to route requests.

**9. What is an API Gateway?** The public entry point routing client requests to appropriate backend services. A client uses port 8080 instead of knowing each service port.

**10. How is order total calculated?** Order Service calls Product Service, validates quantity against stock, multiplies product price by requested quantity using BigDecimal, and starts with PENDING status.

**11. How does payment work?** Payment Service retrieves the persisted order amount and accepts a simulated boolean decision. Success sets order CONFIRMED; failure sets PAYMENT_FAILED. It never takes card or bank details.

**12. What is Docker Compose?** A tool to declare and start multiple containers and their networks, volumes, dependencies and environment variables together.

**13. What status codes did you use?** 201 Created, 200 OK, 204 No Content, 400 validation error, 404 not found, 409 conflict, 502/503 upstream error.

**14. What are this demo's weaknesses?** No auth, true stock reservations, distributed transactions, frontend or live payment processing. One simulated payment per order. In production these require additional designs.

## 60-second opening
"Good afternoon. My project is an Online Shopping backend implemented with Java Spring Boot microservices. It has four independent business services and two infrastructure services. Each business module owns a separate MySQL schema. The Product module supports CRUD, User manages customer profiles, Order validates the user and product and computes a total, and Payment simulates approval or failure. Eureka registers services, while the API Gateway exposes a single entry point. I tested the REST endpoints using Postman and checked database data. Now I will demonstrate the Product Service first, followed by the complete order-to-payment flow."
