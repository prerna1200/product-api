Product Catalog API

Overview  
This project is built using Spring Boot and provides REST APIs to manage product data. It demonstrates how to perform basic CRUD operations using a layered architecture.

Description  
The application allows users to create, read, update, and delete products. It uses a simple in-memory database for storage and follows the standard structure of Controller, Service, and Repository.

Features
- Add a new product
- View all products
- Get product by ID
- Update existing product
- Delete product

Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- H2 Database
- REST API

Project Structure

controller  
Handles incoming HTTP requests and returns responses

service  
Contains business logic

repository  
Handles database operations

entity  
Represents Product data model

API Endpoints

POST /products  
Used to add a new product

Example request  
{
"name": "Laptop",
"price": 50000,
"quantity": 5
}

GET /products  
Used to get all products

GET /products/{id}  
Used to get a product by ID

PUT /products/{id}  
