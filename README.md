# BookStore API

A Spring Boot REST API for managing book data.

---

## Table of Contents

- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Running the Server](#running-the-server)
- [Running Integration Tests](#running-integration-tests)
- [API Endpoints](#api-endpoints)
    - [Save Book](#Save-Book)
    - [Get Book By Author](#get-book-by-author)
    - [Get Book By Author and Max Result](#get-book-by-author-and-max-results)

---

## Prerequisites
### Before running this project, make sure you have the following installed:

- **Java 21** or later
- **Maven 3.9+**
- **MySQL 8.0+**
- **Spring Boot 3.5.7** (managed by `spring-boot-starter-parent`)
- IDE such as **IntelliJ IDEA** or **VS Code** with Java support

📘 **อธิบาย:**
- **Java 21** → มาจาก `<java.version>21</java.version>` ใน `pom.xml`
- **Maven** → ใช้ในการ build/run Spring Boot
- **MySQL** → ใช้เป็นฐานข้อมูลตาม dependency `<artifactId>mysql-connector-j</artifactId>`
- **Postman** → ใช้ทดสอบ API

---

## Database Setup


1. **Create the database**

```sql
CREATE DATABASE IF NOT EXISTS booksApi
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE booksApi;

```
2. **Create the book_data tables**
```sql
create table IF NOT EXISTS book_data
(
    id             bigint auto_increment
    primary key,
    title          varchar(255) not null,
    author         varchar(255) not null,
    create_date    datetime     null,
    published_date date         not null,
    constraint uq_title_author_date
    unique (author, published_date, title)
)COLLATE=utf8mb4_unicode_ci;
```
3. **Create Index**
```sql
-- Create Index
create index book_data_author_index
    on book_data (author);
```

4. **Configure application.properties**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/booksApi
spring.datasource.username=root
spring.datasource.password=your_password

# Optional: Hibernate settings
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.database=mysql
```
---

## Running the Server
1. **Build Project**
```
mvn clean install
```
2. **Run application**
```
mvn spring-boot:run
```
---
## Running Integration Tests
Run all integration tests using Maven:
```
mvn test
```
---

## API Endpoints
### Save Book

- URL: /books

- Method: POST

- Request Body:
```json
{
  "title": "Book store",
  "author": "JAVA Test",
  "publishedDate": "28-10-2568"
}
```
- Response:
```json
{
  "message": "Book Data Saved Successfully",
  "code": 200
}
```

### Get Book By Author
- URL: /books?author="JAVA Test"
- Method: GET
- Response:
```json
{
    "message": "Search Successful",
    "code": 200,
    "bookDataDTOList": [
        {
            "title": "Book store",
            "author": "JAVA Test",
            "publishedDate": "28-10-2568"
        },
        {
            "title": "Test Book API",
            "author": "JAVA Test",
            "publishedDate": "28-10-2568"
        }
    ]
}
```
### Get Book By Author and Max Results
- URL: /books?author="JAVA Test"&maxResult=1
- Method: GET
- Response:
```json
{
    "message": "Search Successful",
    "code": 200,
    "bookDataDTOList": [
        {
            "title": "Book store",
            "author": "JAVA Test",
            "publishedDate": "28-10-2568"
        }
    ]
}
```

