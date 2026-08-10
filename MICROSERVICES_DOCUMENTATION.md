# Learning Microservices with REST Client - Complete Documentation

## Table of Contents
1. [Project Structure](#1-project-structure)
2. [Learning Microservices with REST Client](#2-learning-microservices-with-rest-client)
3. [How These Two Services Connect](#3-how-these-two-services-connect)
4. [What is REST Client and Why REST Client](#4-what-is-rest-client-and-why-rest-client)

---

## 1. Project Structure

This project demonstrates a **microservices architecture** with two independent Spring Boot services that communicate with each other using REST Client.

### Overall Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        MICROSERVICES                            │
├─────────────────────────────┬───────────────────────────────────┤
│       ORDER-SERVICE         │         PRODUCT-SERVICE          │
│         (Port 9090)         │           (Port 9091)            │
│                             │                                   │
│  ┌─────────────────────┐    │    ┌─────────────────────┐       │
│  │   OrderController   │    │    │  ProductController  │       │
│  └──────────┬──────────┘    │    └──────────┬──────────┘       │
│             │               │               │                   │
│  ┌──────────▼──────────┐    │    ┌──────────▼──────────┐       │
│  │    OrderService     │    │    │   ProductService    │       │
│  └──────────┬──────────┘    │    └─────────────────────┘       │
│             │               │                                   │
│  ┌──────────▼──────────┐    │                                   │
│  │   ProductClient     │────┼──────────► REST API              │
│  │   (REST Client)     │    │           /products/{id}         │
│  └─────────────────────┘    │                                   │
└─────────────────────────────┴───────────────────────────────────┘
```

### Order Service Structure (Port 9090)

```
order-service/
├── pom.xml                                    # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── ritu/
│   │   │           └── order/
│   │   │               └── order_service/
│   │   │                   ├── OrderServiceApplication.java    # Main Spring Boot Application
│   │   │                   ├── client/
│   │   │                   │   └── ProductClient.java          # REST Client to call Product Service
│   │   │                   ├── controller/
│   │   │                   │   └── OrderController.java        # REST API Endpoints
│   │   │                   ├── model/
│   │   │                   │   ├── Order.java                  # Order Entity
│   │   │                   │   └── ProductResponse.java        # DTO for Product Response
│   │   │                   └── service/
│   │   │                       └── OrderService.java           # Business Logic
│   │   └── resources/
│   │       └── application.properties                          # Configuration (port: 9090)
│   └── test/
│       └── java/
│           └── com/
│               └── ritu/
│                   └── order/
│                       └── order_service/
│                           └── OrderServiceApplicationTests.java
└── target/
    └── order-service-0.0.1-SNAPSHOT.jar                        # Built JAR file
```

### Product Service Structure (Port 9091)

```
product-service/
├── pom.xml                                    # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── ritu/
│   │   │           └── product/
│   │   │               └── product_service/
│   │   │                   ├── ProductServiceApplication.java  # Main Spring Boot Application
│   │   │                   ├── controller/
│   │   │                   │   └── ProductController.java      # REST API Endpoints
│   │   │                   ├── model/
│   │   │                   │   └── Product.java                # Product Entity
│   │   │                   └── service/
│   │   │                       └── ProductService.java         # Business Logic
│   │   └── resources/
│   │       └── application.properties                          # Configuration (port: 9091)
│   └── test/
│       └── java/
│           └── com/
│               └── ritu/
│                   └── product/
│                       └── product_service/
│                           └── ProductServiceApplicationTests.java
└── target/
    └── product-service-0.0.1-SNAPSHOT.jar                      # Built JAR file
```

### Key Files and Their Purpose

| File | Service | Purpose |
|------|---------|---------|
| `OrderController.java` | Order | Exposes REST endpoints for orders |
| `ProductController.java` | Product | Exposes REST endpoints for products |
| `OrderService.java` | Order | Contains business logic for orders |
| `ProductService.java` | Product | Contains business logic for products |
| `ProductClient.java` | Order | **REST Client** to communicate with Product Service |
| `ProductResponse.java` | Order | DTO to receive product data from Product Service |
| `Order.java` | Order | Order data model |
| `Product.java` | Product | Product data model |

---

## 2. Learning Microservices with REST Client

### What are Microservices?

Microservices is an architectural style where an application is built as a collection of **small, independent services** that:

- Run in their own process
- Communicate over lightweight protocols (like HTTP/REST)
- Are independently deployable
- Can be developed in different programming languages
- Have their own database (if needed)

### Key Concepts Demonstrated in This Project

#### 2.1 Service Independence
- **Order Service** runs on port `9090`
- **Product Service** runs on port `9091`
- Both services can be started, stopped, and deployed independently

#### 2.2 Single Responsibility
- **Product Service**: Manages product information (id, name, price)
- **Order Service**: Manages orders and retrieves product details when needed

#### 2.3 Inter-Service Communication
- Order Service uses **Spring RestClient** to call Product Service
- Communication happens over HTTP using REST APIs

### Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Spring Boot | 4.1.0 | Application Framework |
| Java | 17 | Programming Language |
| Maven | - | Build Tool |
| Spring Web | - | REST API Development |
| RestClient | - | HTTP Client for Service Communication |

### API Endpoints

#### Product Service (http://localhost:9091)

| Method | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| GET | `/products` | Get all products | List of Products |
| GET | `/products/{id}` | Get product by ID | Single Product |

**Sample Response:**
```json
{
    "id": 1,
    "name": "Laptop",
    "price": 70000
}
```

#### Order Service (http://localhost:9090)

| Method | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| GET | `/orders` | Get all orders | List of Orders |
| GET | `/orders/{id}` | Get order by ID | Single Order |
| GET | `/orders/product/{productId}` | Get product details for order | Product Response |

---

## 3. How These Two Services Connect

### The Connection Flow

```
┌───────────────┐          ┌────────────────┐          ┌─────────────────┐
│    Client     │──HTTP──▶│ Order Service  │──HTTP──▶│ Product Service │
│  (Browser/    │          │   :9090        │          │     :9091       │
│   Postman)    │          │                │          │                 │
└───────────────┘          └────────────────┘          └─────────────────┘
                                   │                           │
                                   │    GET /products/{id}     │
                                   │─────────────────────────▶│
                                   │                           │
                                   │     ProductResponse       │
                                   │◀─────────────────────────│
```

### Step-by-Step Implementation

#### Step 1: Create the Product Service (Provider)

**ProductController.java** - Exposes the REST API:
```java
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
}
```

**ProductService.java** - Business Logic:
```java
@Service
public class ProductService {

    public Product getProductById(Long id) {
        return getProducts()
                .stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Product> getProducts() {
        return List.of(
                new Product(1L, "Laptop", 70000),
                new Product(2L, "Mobile", 30000),
                new Product(3L, "Keyboard", 2000)
        );
    }
}
```

**application.properties:**
```properties
spring.application.name=product-service
server.port=9091
```

#### Step 2: Create REST Client in Order Service (Consumer)

**ProductClient.java** - The REST Client:
```java
@Component
public class ProductClient {
    
    private RestClient restClient;
    
    // Initialize RestClient with Product Service base URL
    public ProductClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:9091")
                .build();
    }
    
    // Call Product Service to get product by ID
    public ProductResponse getProductById(Long productId) {
        return restClient.get()
                .uri("/products/{id}", productId)
                .retrieve()
                .body(ProductResponse.class);
    }
}
```

#### Step 3: Create DTO to Receive Product Data

**ProductResponse.java** (in Order Service):
```java
public class ProductResponse {
    private Long id;
    private String name;
    private double price;
    
    // Constructors, Getters, and Setters
}
```

> **Note:** The `ProductResponse` in Order Service mirrors the `Product` entity in Product Service. This allows deserialization of the JSON response.

#### Step 4: Use ProductClient in OrderService

**OrderService.java:**
```java
@Service
public class OrderService {
    
    private ProductClient productClient;
    
    OrderService(ProductClient productClient){
        this.productClient = productClient;
    }
    
    // Use ProductClient to fetch product details
    public ProductResponse getProductsForOrdes(Long productId) {
        return productClient.getProductById(productId);
    }
}
```

#### Step 5: Expose Endpoint in OrderController

**OrderController.java:**
```java
@RestController
@RequestMapping("/orders")
public class OrderController {
    
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    
    @GetMapping("/product/{productId}")
    public ProductResponse getProductsForOrdes(@PathVariable Long productId) {
        return orderService.getProductsForOrdes(productId);
    }
}
```

### Testing the Connection

1. **Start Product Service** (Port 9091)
   ```cmd
   cd product-service
   mvnw.cmd spring-boot:run
   ```

2. **Start Order Service** (Port 9090)
   ```cmd
   cd order-service
   mvnw.cmd spring-boot:run
   ```

3. **Test Product Service directly:**
   ```
   GET http://localhost:9091/products/1
   ```
   Response:
   ```json
   {"id": 1, "name": "Laptop", "price": 70000}
   ```

4. **Test Order Service calling Product Service:**
   ```
   GET http://localhost:9090/orders/product/1
   ```
   Response:
   ```json
   {"id": 1, "name": "Laptop", "price": 70000}
   ```

---

## 4. What is REST Client and Why REST Client

### What is REST Client?

**REST Client** is a component or library that allows one service to make **HTTP requests** to another service's REST API. In Spring Boot, the `RestClient` is a modern, fluent API introduced in Spring Framework 6.1 for making synchronous HTTP requests.

### Evolution of HTTP Clients in Spring

| Client | Era | Description |
|--------|-----|-------------|
| `RestTemplate` | Legacy | Traditional synchronous HTTP client |
| `WebClient` | Reactive | Non-blocking, reactive HTTP client (Spring WebFlux) |
| `RestClient` | Modern (Spring 6.1+) | **Modern fluent API for synchronous HTTP calls** |

### Why RestClient over Other Options?

#### Advantages of RestClient

1. **Fluent API**: Clean, readable, and chainable method calls
   ```java
   restClient.get()
       .uri("/products/{id}", productId)
       .retrieve()
       .body(ProductResponse.class);
   ```

2. **Modern Alternative**: Replaces the deprecated `RestTemplate`

3. **Type-Safe**: Automatic JSON deserialization to Java objects

4. **Builder Pattern**: Easy configuration
   ```java
   RestClient.builder()
       .baseUrl("http://localhost:9091")
       .defaultHeader("Content-Type", "application/json")
       .build();
   ```

5. **Synchronous by Design**: Perfect for simple microservice communication without reactive complexity

6. **Built-in Error Handling**: Easy to handle HTTP errors

### RestClient vs Other HTTP Clients

| Feature | RestTemplate | WebClient | RestClient |
|---------|--------------|-----------|------------|
| Synchronous | ✅ | ❌ (Reactive) | ✅ |
| Fluent API | ❌ | ✅ | ✅ |
| Modern | ❌ (Deprecated) | ✅ | ✅ |
| Easy to Use | Medium | Complex | Easy |
| Learning Curve | Medium | High | Low |

### How RestClient Works

```
┌─────────────────────────────────────────────────────────────────┐
│                        RestClient Flow                          │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  1. Create RestClient with base URL                             │
│     ┌────────────────────────────────────────┐                  │
│     │ RestClient.builder()                   │                  │
│     │     .baseUrl("http://localhost:9091")  │                  │
│     │     .build();                          │                  │
│     └────────────────────────────────────────┘                  │
│                           │                                     │
│                           ▼                                     │
│  2. Make HTTP Request                                           │
│     ┌────────────────────────────────────────┐                  │
│     │ restClient.get()                       │                  │
│     │     .uri("/products/{id}", productId)  │                  │
│     │     .retrieve()                        │                  │
│     │     .body(ProductResponse.class);      │                  │
│     └────────────────────────────────────────┘                  │
│                           │                                     │
│                           ▼                                     │
│  3. HTTP Request sent to Product Service                        │
│     ┌─────────────────────────────────────────┐                 │
│     │ GET http://localhost:9091/products/1    │                 │
│     └─────────────────────────────────────────┘                 │
│                           │                                     │
│                           ▼                                     │
│  4. JSON Response received and deserialized                     │
│     ┌─────────────────────────────────────────┐                 │
│     │ {"id":1,"name":"Laptop","price":70000}  │                 │
│     │              │                          │                 │
│     │              ▼                          │                 │
│     │ ProductResponse Object                  │                 │
│     └─────────────────────────────────────────┘                 │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

### Complete ProductClient Code Explained

```java
@Component  // Makes this class a Spring Bean (auto-detected)
public class ProductClient {
    
    private RestClient restClient;
    
    // Constructor - Initialize RestClient
    public ProductClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:9091")  // Product Service URL
                .build();
    }
    
    // Method to call Product Service API
    public ProductResponse getProductById(Long productId) {
        return restClient.get()                          // HTTP GET method
                .uri("/products/{id}", productId)        // URL path with variable
                .retrieve()                               // Execute request
                .body(ProductResponse.class);            // Deserialize JSON to object
    }
}
```

### When to Use RestClient

| Scenario | Use RestClient? |
|----------|-----------------|
| Simple microservice-to-microservice calls | ✅ Yes |
| Synchronous operations | ✅ Yes |
| CRUD operations to external APIs | ✅ Yes |
| High-throughput reactive applications | ❌ Use WebClient |
| Legacy Spring applications (pre 6.1) | ❌ Use RestTemplate |

---

## Summary

### What You Learned

1. **Microservices Architecture**: Two independent services (Order & Product) running on different ports
2. **REST API Development**: Creating endpoints using `@RestController`
3. **Service Communication**: Using `RestClient` to call one service from another
4. **DTO Pattern**: Using `ProductResponse` to transfer data between services
5. **Dependency Injection**: Spring managing component dependencies automatically

### Key Takeaways

- ✅ Microservices are **independent, deployable services**
- ✅ Services communicate over **HTTP using REST APIs**
- ✅ **RestClient** is the modern way to make HTTP calls in Spring
- ✅ Always create **DTOs** to receive external service responses
- ✅ Each service has its own **port** and **configuration**

### Next Steps

1. Add **Service Discovery** (Eureka) for dynamic service registration
2. Implement **Load Balancing** for high availability
3. Add **Circuit Breaker** (Resilience4j) for fault tolerance
4. Use **API Gateway** for routing and security
5. Add **Distributed Tracing** (Zipkin/Sleuth) for debugging

---

## Author

**Ritu** - Learning Microservices with Spring Boot

## Project Info

- **Spring Boot Version**: 4.1.0
- **Java Version**: 17
- **Build Tool**: Maven
- **Created**: 2026

---

*This documentation provides a comprehensive overview of building microservices with REST Client communication in Spring Boot.*
