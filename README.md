# Low-Latency Order Matching Engine

## Overview
This project implements a high-throughput, in-memory order matching engine designed for low-latency financial trading systems. It matches buy and sell orders based on price-time priority using efficient concurrent data structures.

## Tech Stack
- [x] Java 17  
- [x] Spring Boot  
- [x] Concurrency with `LinkedBlockingQueue` and `ConcurrentSkipListMap`  
- [x] Docker for containerization  
- [ ] JUnit for unit testing  
- [ ] GitHub Actions for CI  

## Features
- Producer-consumer architecture: orders submitted asynchronously via a thread-safe queue.  
- Deterministic matching logic supporting full and partial fills.  
- In-memory order book using price-time priority with concurrent skip lists.  
- REST API endpoints for order submission and order book inspection.  
- Real-time trade recording.  
- Sub-millisecond median matching latency on local benchmarks.  
- Containerized with Docker for easy deployment.  

## Project Structure
- `engine/` — core matching engine and order book logic  
- `model/` — domain models: `Order`, `Trade`, `OrderType`  
- `service/` — business logic layer  
- `controller/` — REST endpoints  
- `dto/` — data transfer objects for API responses  
- `tests/` — unit and integration tests  (not done)

## How to Run

### Prerequisites
- Java 17+  
- Docker (optional)  
- Maven or Gradle  

### Running Locally
#### Running from terminal
`mvn clean package -DskipTests`,
`java -jar target/order-matching-engine-0.0.1-SNAPSHOT.jar`

#### Running with Docker
`docker build -t order-matching-engine .`,
`docker run -p 8080:8080 order-matching-engine`

