# Customer Account Management Service

A Spring Boot REST API application that performs CRUD operations on Customer Accounts using Spring Data JPA and H2 Database.

---
## Running the Application

### Build

```bash
mvn clean install
```

### Start Application

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

## H2 Database Console

URL:

```text
http://localhost:8080/h2-console
```

Connection Details:

```text
JDBC URL : jdbc:h2:mem:customerdb
Username : sa
Password :
```

---

## Swagger UI

Swagger URL:

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI Docs:

```text
http://localhost:8080/v3/api-docs
```

---

# API Endpoints

## Create Customer

### Request

```http
POST /api/customers
```

### Sample Request

```json
{
  "firstName": "Steve",
  "lastName": "Smith",
  "email": "smith@gmail.com",
  "phoneNumber": "147852369",
  "accountBalance": 1000.50
}
```

### Success Response

```json
{
  "customerId": 1,
  "firstName": "Steve",
  "lastName": "Smith",
  "email": "smith@gmail.com",
  "phoneNumber": "147852369",
  "accountBalance": 1000.50
}
```

### Response Code

```text
201 CREATED
```

---

## Get Customer By ID

### Request

```http
GET /api/customers/{id}
```

### Example

```http
GET /api/customers/1
```

### Success Response

```json
{
  "customerId": 1,
  "firstName": "Steve",
  "lastName": "Smith",
  "email": "smith@gmail.com",
  "phoneNumber": "147852369",
  "accountBalance": 1000.50
}
```

### Response Code

```text
200 OK
```

---

## Get All Customers

### Request

```http
GET /api/customers
```

### Success Response

```json
[
  {
    "customerId": 1,
    "firstName": "Steve",
    "lastName": "Smith",
    "email": "smith@gmail.com",
    "phoneNumber": "147852369",
    "accountBalance": 1000.50
  }
]
```

### Response Code

```text
200 OK
```

---

## Update Customer

### Request

```http
PUT /api/customers/{id}
```

### Sample Request

```json
{
  "firstName": "Steve Updated",
  "lastName": "Smith",
  "email": "updated@gmail.com",
  "phoneNumber": "9999999999",
  "accountBalance": 2500.00
}
```

### Response Code

```text
200 OK
```

---

## Delete Customer

### Request

```http
DELETE /api/customers/{id}
```

### Example

```http
DELETE /api/customers/1
```

### Response Code

```text
204 NO CONTENT
```

---

# Error Responses

## Customer Not Found

```json
{
  "message": "Customer not found with id 1"
}
```

Response Code:

```text
404 NOT FOUND
```

---

# Testing

Run all tests:

```bash
mvn test
```

Run with clean build:

```bash
mvn clean test
```

---

# Unit Testing Coverage

### Service Layer

* createCustomer()
* getCustomer()
* getAllCustomers()
* updateCustomer()
* deleteCustomer()

### Controller Layer

* POST /api/customers
* GET /api/customers/{id}
* GET /api/customers
* PUT /api/customers/{id}
* DELETE /api/customers/{id}

---

## Author

Customer Account Management Service

Spring Boot + JPA + H2 + Swagger + JUnit
