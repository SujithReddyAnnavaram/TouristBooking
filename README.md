# Tourist Booking REST API

A Spring Boot REST API for managing tourist booking details 
with full CRUD operations.

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /tourists | Get all tourists |
| GET | /tourists/{id} | Get tourist by ID |
| POST | /tourists | Add new tourist |
| PUT | /tourists/{id} | Update tourist |
| DELETE | /tourists/{id} | Delete tourist |

## How to Run
1. Create MySQL database
2. Update `application.properties` with your credentials
3. Run the Spring Boot application
4. Test endpoints on `http://localhost:8080`
