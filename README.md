# Batch Portal

This is a Spring Boot REST API project developed using layered architecture.  
The application performs CRUD operations on batch data using MongoDB as the database.

---

##  Technologies Used
- Java
- Spring Boot
- Spring Data MongoDB
- REST API
- MongoDB
- Postman
- Maven

---

##  Project Architecture
Controller → Service → Repository → MongoDB

---

##  Features
- Create batch details
- Retrieve all batch records
- Update batch information by ID
- Delete batch by ID
- RESTful API design with proper HTTP status codes

---

## API Endpoints

| Method | Endpoint | Description |
|------|--------|-------------|
| GET | /batches | Get all batch records |
| POST | /batches | Create new batch |
| PUT | /batches/id/{id} | Update batch by ID |
| DELETE | /batches/id/{id} | Delete batch by ID |

---

## API Testing
All REST APIs are tested using **Postman**.  
Requests such as GET, POST, PUT, and DELETE were verified with appropriate JSON request bodies and responses.

---

## How to Run the Project
1. Clone the repository  
2. Configure MongoDB connection in `application.properties`  
3. Run the project using:
   mvn spring-boot:run
