# Product Manager

A web app for managing products, built with Spring Boot and MySQL.

## Features
- View all products, sorted by name
- Search by ID
- Add, update and delete products
- Handles missing and duplicate products

## Built with
Java, Spring Boot, Spring Data JPA, MySQL, Maven, HTML

## How to run
1. Create a MySQL database called `shop` with a `products` table (`id`, `name`, `price`, `stock`).
2. Create `secret.properties` in the project folder:
   ```
   spring.datasource.password=your_password
   ```
3. Run `ProductManagerApplication`.
4. Open http://localhost:8080