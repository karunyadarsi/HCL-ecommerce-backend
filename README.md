# Ecommerce Backend

A Spring Boot REST API for product management with FakeStore API integration, input validation, pagination, and centralized exception handling.

## Project Details

- **Project:** ecommerce-backend
- **Java:** 21
- **Spring Boot:** 3.5.9
- **Build Tool:** Maven
- **Database:** MySQL 8
- **Test Database:** H2
- **API Base URL:** `http://localhost:8080`

## Features

- Create, retrieve, update, and delete products.
- Retrieve products using pagination.
- Search products by name.
- Integrate with the FakeStore API to retrieve external products.
- Import FakeStore products into the local MySQL database.
- Validate incoming product data.
- Handle exceptions using a centralized `GlobalExceptionHandler`.
- Return appropriate HTTP status codes and structured error responses.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- H2 Database
- Maven
- REST APIs
- Postman

## Project Setup

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/ecommerce-backend.git
cd ecommerce-backend
```

Replace `YOUR_USERNAME` with your GitHub username.

### 2. Create the MySQL database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE ecommerce_backend;
```

### 3. Configure environment variables

The application uses environment variables for database credentials. Do not store actual database passwords in the source code.

Configure the following variables:

| Variable | Value |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/ecommerce_backend` |
| `DB_USERNAME` | Your MySQL username |
| `DB_PASSWORD` | Your MySQL password |

**Windows PowerShell:**

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/ecommerce_backend"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

Replace the username and password with your actual MySQL credentials.

Alternatively, configure these variables in the IntelliJ IDEA Run Configuration under Environment Variables.

### 4. Run the application

Open the project in IntelliJ IDEA, select Java 21 as the Project SDK, load the Maven dependencies, and run `SpringDemoApplication`.

Alternatively, use Maven:

**Windows:**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS/Linux:**

```bash
./mvnw spring-boot:run
```

The application runs at:

`http://localhost:8080`

## Product REST API Endpoints

| Method | Endpoint | Description | Status |
|---|---|---|---|
| POST | `/api/products` | Create a product | 201 |
| GET | `/api/products` | Retrieve paginated products | 200 |
| GET | `/api/products/{id}` | Retrieve a product by ID | 200 |
| PUT | `/api/products/{id}` | Update a product | 200 |
| DELETE | `/api/products/{id}` | Delete a product | 200 |
| GET | `/api/products/search?name=mouse` | Search products by name | 200 |

### Sample Product JSON

```json
{
  "name": "Wireless Mouse",
  "qty": 25,
  "price": 799.00,
  "description": "Rechargeable wireless mouse",
  "category": "electronics",
  "image": "https://example.com/mouse.jpg"
}
```

### Pagination

Pagination is zero-based.

Example:

```http
GET /api/products?page=0&size=10
```

- Default page: `0`
- Default page size: `10`
- Maximum page size: `100`

### Input Validation

Product requests are validated using Jakarta Bean Validation annotations.

- Product name is required and cannot exceed 120 characters.
- Quantity is required and cannot be negative.
- Price is required, must be positive, and supports at most two decimal places.

Invalid requests return HTTP `400 Bad Request` with validation details.

## FakeStore API Integration

The application integrates with the FakeStore API to retrieve external product information.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products/fakestore` | Retrieve all FakeStore products |
| GET | `/api/products/fakestore/{id}` | Retrieve a FakeStore product by ID |
| POST | `/api/products/fakestore/{id}/import` | Import a FakeStore product into the local database |

### Product Import

When a FakeStore product is imported:

- A new product record is created in the local database.
- The local database generates a new product ID.
- Quantity is initialized to `0`, since FakeStore does not provide inventory quantity.
- Product information such as name, price, description, category, and image is retained.

## Exception Handling

A centralized `GlobalExceptionHandler` provides consistent JSON error responses.

| HTTP Status | Description |
|---|---|
| 400 Bad Request | Invalid input or validation failure |
| 404 Not Found | Requested local product does not exist |
| 502 Bad Gateway | FakeStore API communication failure |
| 500 Internal Server Error | Unexpected server-side error |

## Testing

Run the automated tests using:

**Windows:**

```powershell
.\mvnw.cmd clean test
```

**macOS/Linux:**

```bash
./mvnw clean test
```

The test configuration uses an in-memory H2 database, keeping tests independent of the local MySQL database.

## Postman API Testing

The project includes a Postman collection:

`postman/Ecommerce-Backend.postman_collection.json`

To test the APIs:

1. Open Postman.
2. Import the collection JSON file.
3. Start the Spring Boot application.
4. Execute the requests to test product CRUD, pagination, validation, and FakeStore integration.
5. Run the Create request before Delete when following the collection's CRUD sequence.

## Project Structure

```text
src/
 ├── main/
 │    ├── java/com/hcl/spring_demo/
 │    │    ├── config/
 │    │    ├── controller/
 │    │    ├── dto/
 │    │    ├── exception/
 │    │    ├── handler/
 │    │    ├── model/
 │    │    ├── repository/
 │    │    ├── service/
 │    │    └── SpringDemoApplication.java
 │    └── resources/
 │         └── application.properties
 └── test/
      └── java/com/hcl/spring_demo/
           └── SpringDemoApplicationTests.java

postman/
 └── Ecommerce-Backend.postman_collection.json
```

## Implementation Notes

The package root `com.hcl.spring_demo` and the Product fields `name`, `qty`, and `price` retain continuity with the professor's reference project.

The application follows a layered architecture:

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains product business logic and FakeStore integration.
- **Repository:** Handles database operations using Spring Data JPA.
- **Model:** Defines the Product entity.
- **DTO:** Represents external API and response data.
- **Config:** Configures application components.
- **Exception and Handler:** Define custom exceptions and centralized error handling.

