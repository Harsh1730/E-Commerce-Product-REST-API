# E-Commerce Product REST API

A RESTful backend for managing products in an e-commerce system, built with **Java**, **Spring Boot**, **Spring Data JPA**, and **Hibernate**. It handles the usual CRUD operations, plus image upload/retrieval and product search.

---

## What it does

- Create, read, update, and delete products
- Upload a product image alongside the product data (multipart/form-data)
- Fetch a product's image back out
- Search products by name, brand, category, price, quantity, or availability
- Follows a clean layered architecture: Controller → Service → Repository
- Uses JPA/Hibernate for persistence
- Returns proper HTTP status codes throughout

---

## Tech Stack

- Java 17
- Spring Boot 3.5.4
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database (swap in MySQL if you'd rather)
- Lombok
- Maven
- Spring Boot DevTools (for auto-restart during development)

---

## Project Structure

```
src
├── controller
│   └── ProductController.java
├── service
│   └── ProductService.java
├── repo
│   └── ProductRepo.java
├── model
│   └── Product.java
└── resources
    └── application.properties
```

---

## Base URL

```
http://localhost:8080/api
```

---

# API Endpoints

## 1. Get All Products

**Request**
```
GET /products
```

**Frontend**
```javascript
fetch("http://localhost:8080/api/products")
```

---

## 2. Get a Single Product

**Request**
```
GET /products/{id}
```

**Example**
```
GET /products/1
```

**Frontend**
```javascript
fetch("http://localhost:8080/api/products/1")
```

---

## 3. Add a Product

**Request**
```
POST /product
```

**Content-Type**
```
multipart/form-data
```

Send the product data as JSON alongside the image file:

| Key | Type |
|------|------|
| product | JSON |
| image | File |

Example JSON:
```json
{
  "id": 1,
  "name": "iPhone 15",
  "brand": "Apple",
  "price": 79999,
  "category": "Mobile",
  "releaseDate": "15-07-2026",
  "available": true,
  "quantity": 10
}
```

---

## 4. Update a Product

**Request**
```
PUT /product/{id}
```

Example
```
PUT /product/1
```

**Content-Type**
```
multipart/form-data
```

Same format as creating a product — send the updated JSON and (optionally) a new image.

---

## 5. Delete a Product

**Request**
```
DELETE /product/{id}
```

Example
```
DELETE /product/1
```

---

## 6. Get a Product's Image

**Request**
```
GET /product/{id}/image
```

Example
```
GET /product/1/image
```

Frontend
```html
<img src="http://localhost:8080/api/product/1/image" />
```

---

## 7. Search Products

**Request**
```
GET /product/search?keyword={keyword}
```

Example
```
GET /product/search?keyword=apple
```

Frontend
```javascript
fetch("http://localhost:8080/api/product/search?keyword=apple")
```

The search looks across:
- Product name
- Brand
- Category
- Price
- Quantity
- Availability

---

## Response Format

A typical product looks like this:

```json
{
  "id": 1,
  "name": "iPhone 15",
  "brand": "Apple",
  "price": 79999,
  "category": "Mobile",
  "releaseDate": "15-07-2026",
  "available": true,
  "quantity": 10
}
```

---

## Running It Locally

Clone the repo:
```bash
git clone https://github.com/your-username/your-repository.git
```

Move into the project folder:
```bash
cd your-repository
```

Fire it up:
```bash
mvn spring-boot:run
```

Once it's running, you'll find it at:
```
http://localhost:8080
```

---

## What's Next

A few things on the roadmap:

- JWT authentication
- Pagination and sorting for list endpoints
- Bean Validation for cleaner input checking
- A global exception handler instead of scattered try/catch blocks
- Swagger/OpenAPI docs
- Docker support
- Deployment on MySQL/PostgreSQL

---

## Author

Harsh
