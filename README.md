# PharmaCare – Pharmaceutical Inventory Management System

## Project Overview

PharmaCare is a backend-based Pharmaceutical Inventory Management System developed using Java and Spring Boot.

The application helps pharmaceutical distributors manage medicines, suppliers, purchases, inventory batches, stock levels and medicine expiry information through RESTful APIs.

The system uses MySQL for storing and managing application data.## Technology Stack

- **Programming Language:** Java 21
- **Backend Framework:** Spring Boot
- **Data Access:** Spring Data JPA
- **ORM:** Hibernate
- **Database:** MySQL
- **Build Tool:** Maven
- **API Testing:** Postman
- **IDE:** Eclipse## Features

### 1. Medicine Management
- Add new medicines.
- Retrieve all active medicines.
- Retrieve medicine details by ID.
- Update medicine information.
- Soft delete medicines.

### 2. Supplier Management
- Add suppliers.
- View all suppliers.
- Retrieve supplier details by ID.
- Update supplier information.

### 3. Batch and Inventory Management
- Maintain medicine batch details.
- Track manufacturing and expiry dates.
- Maintain received and available quantities.
- Calculate saleable stock.

### 4. Stock Reports
- Identify low-stock medicines.
- Retrieve expired medicine batches.
- Retrieve batches expiring within the next 30 days.

### 5. Purchase Management
- Create purchases with multiple medicine items.
- Automatically generate inventory batches.
- Calculate purchase totals.
- Retrieve all purchase records.
- Retrieve individual purchase details.

### 6. Input Validation
- Validate required fields.
- Prevent invalid quantities and purchase prices.
- Validate batch manufacturing and expiry dates.
- Handle invalid requests using exception handling.## API Endpoints

### Medicine APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/medicines` | Add medicine |
| GET | `/api/medicines` | Get all active medicines |
| GET | `/api/medicines/{id}` | Get medicine by ID |
| PUT | `/api/medicines/{id}` | Update medicine |
| DELETE | `/api/medicines/{id}` | Soft delete medicine |
| GET | `/api/medicines/low-stock` | Get low-stock medicines |

### Supplier APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/suppliers` | Add supplier |
| GET | `/api/suppliers` | Get all suppliers |
| GET | `/api/suppliers/{id}` | Get supplier by ID |
| PUT | `/api/suppliers/{id}` | Update supplier |

### Batch APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/medicines/{medicineId}/batches` | Add batch |
| GET | `/api/medicines/{medicineId}/batches` | Get batches by medicine |
| GET | `/api/medicines/{medicineId}/batches/{batchId}` | Get batch by ID |
| GET | `/api/medicines/{medicineId}/batches/saleable-stock` | Get saleable stock |

### Expiry Report APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/batches/expired` | Get expired batches |
| GET | `/api/batches/expiring-soon` | Get batches expiring within 30 days |

### Purchase APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/purchases` | Create purchase |
| GET | `/api/purchases` | Get all purchases |
| GET | `/api/purchases/{id}` | Get purchase by ID |## Database Configuration

PharmaCare uses MySQL as its database.

### Database Setup

1. Install and start MySQL (or XAMPP).
2. Open phpMyAdmin or MySQL command line.
3. Create a database named:

```sql
CREATE DATABASE pharmacare_db;
```

4. Update the database credentials in `src/main/resources/application.properties`.

Example:

```properties
spring.application.name=pharmacare

spring.datasource.url=jdbc:mysql://localhost:3306/pharmacare_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `your_password` with your own MySQL password.## How to Run the Project

1. Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project in Eclipse as an existing Maven project.

3. Start MySQL.

4. Create the `pharmacare_db` database.

5. Configure the database username and password in `application.properties`.

6. Update Maven dependencies.

7. Run the main Spring Boot application class.

The application will start at:

```text
http://localhost:8080
```

Use Postman to test the REST APIs.## Project Structure

```text
pharmacare/
│
├── src/main/java/com/pharmacare/
│   ├── controller/
│   ├── dto/
│   ├── entity/
│   ├── exception/
│   ├── repository/
│   ├── service/
│   └── PharmacareApplication.java
│
├── src/main/resources/
│   └── application.properties
│
├── src/test/
│
├── pom.xml
└── README.md
```

## Future Enhancements

- Add medicine sales management.
- Implement FIFO/FEFO-based stock deduction.
- Add user authentication and role-based access.
- Develop a frontend interface.

## Author

Developed as an academic MCA project.