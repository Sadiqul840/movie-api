# Movie API – Spring Boot Backend Application

This is a simple Java Spring Boot backend application that implements RESTful APIs
to manage a collection of movies. The project is created as part of a freelance
selection task and demonstrates basic backend concepts such as REST APIs,
validation, and in-memory data storage.

---

## 🚀 Features
- Add a new movie
- Get a movie by ID
- Input validation using Jakarta Validation
- RESTful API design
- In-memory data storage using ArrayList (no database)

---

## 🛠 Tech Stack
- Java 17
- Spring Boot
- Maven
- REST APIs
- In-memory storage (ArrayList)

---

## ▶️ How to Run the Application

1. Clone the project repository
2. Open the project in Eclipse / IntelliJ
3. Ensure Java 17 is installed
4. Run the application using:
   Run As → Spring Boot App
5. The application will start on:
   http://localhost:8080

---

## 📌 API Endpoints

### 1️ Add Movie
POST /api/movies

Request Body (JSON)
{
  "name": "Inception",
  "description": "Sci-fi movie",
  "rating": 8.8
}

Response
{
  "id": 1,
  "name": "Inception",
  "description": "Sci-fi movie",
  "rating": 8.8
}

---

### 2️ Get Movie by ID
GET /api/movies/{id}

Example:
GET /api/movies/1

Response
{
  "id": 1,
  "name": "Inception",
  "description": "Sci-fi movie",
  "rating": 8.8
}

---

## ⚠️ Important Notes
- This application uses in-memory storage (ArrayList)
- Data will be lost when the application restarts
- No database is used as per task requirement

---

## 📬 Purpose
This project is developed as a sample task to demonstrate Java and Spring Boot
backend development skills, including RESTful API creation and validation.
