# Inventory Management System

## About the Project
The Inventory Management System is a Java-based web application developed using Spring Boot and MySQL.

It helps manage product details and track stock availability.

## Technologies Used
- Java
- Spring Boot
- MySQL
- Spring Data JPA
- Postman
- Eclipse IDE

## Features
- Add new products
- View all products
- Search products by name
- View product details by ID
- Update product details
- Delete products
- Check low-stock products

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/products` | Add product |
| GET | `/products` | View all products |
| GET | `/products/id/{id}` | Get product by ID |
| PUT | `/products/{id}` | Update product |
| DELETE | `/products/{id}` | Delete product |
| GET | `/products/low-stock` | View low-stock products |
| GET | `/products/search?name=Laptop` | Search product |

## Database
Database: MySQL

Table: product

## Developed By
Subathra Devi G.

B.Tech Information Technology
