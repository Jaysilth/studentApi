# 🎓 Student API (Spring Boot)

A simple Spring Boot REST API project for managing students.
This project is designed for beginners to learn the fundamentals of Spring Boot and RESTful web services.

---

## 📖 Description

The Student API allows users to:
- Add a new student
- Retrieve all students
- Retrieve a student by ID
- Delete a student by ID

This project uses an in-memory list instead of a database and is intended for learning purposes only.

---

## 🚀 Features

- Create student records
- View all students
- View a student by ID
- Delete students
- Test endpoints using a browser or a simple HTML page

---

## 🛠️ Technologies Used

- Java
- Spring Boot
- Spring Web
- Maven
- HTML (for testing)

---

## 📂 Project Structure

studentapi/
│
├── src/main/java/com/example/studentapi
│ ├── StudentapiApplication.java
│ ├── controller
│ │ └── StudentController.java
│ └── model
│ └── Student.java
│
├── src/main/resources
│ └── static
│ └── test.html
│
└── README.md


---

## ▶️ Getting Started

### Prerequisites
- Java 17 or higher
- Maven
- IntelliJ IDEA or any Java IDE

---

### Running the Application

1. Clone the repository: git clone <https://github.com/Jaysilth/studentApi.git>
2. Open the project in your IDE.

3. Run the main class:StudentapiApplication.java
4. The application will start on:
   http://localhost:8080


---

## 🌐 API Endpoints

### Get all students


GET /students


Example:


http://localhost:8080/students


---

### Get student by ID


GET /students/{id}


Example:


http://localhost:8080/students/1
---

### Add a student
POST /students


Form fields:
- id
- name
- age

---

### Delete a student


DELETE /students/{id}


Example:


http://localhost:8080/students/1


---

## 🧠 Learning Objectives

This project helps beginners understand:
- Spring Boot project structure
- REST controllers
- HTTP methods (GET, POST, DELETE)
- Data binding with Java objects
- Serving static HTML content
- Basic API testing without Postman

---

## ⚠️ Limitations

- Data is stored in memory and will be lost when the application restarts.
- No database integration yet.
- No authentication or validation implemented.

---

## 🚀 Future Improvements

- Integrate a database (MySQL/PostgreSQL)
- Add update student endpoint
- Add validation and error handling
- Add Swagger API documentation
- Build a frontend UI

---

## 👨‍💻 Author

John Onadipe  
Beginner Spring Boot Project – Student API

---

## 📜 License

This project is for educational purposes only.

