# Learning Microservices with REST Client - Complete Documentation

## Table of Contents
1. [Project Structure](#1-project-structure)

2. [How These Two Services Connect](#2-how-these-two-services-connect)
2. [What is REST Client and Why REST Client](#3-what-is-rest-client-and-why-rest-client)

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


# Inter-Service Communication
- Order Service uses **Spring RestClient** to call Product Service
- Communication happens over HTTP using REST APIs

```

## 2. How These Two Services Connect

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

## 3. What is REST Client and Why REST Client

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
