# Student Mark Management System

## 📌 Project Overview

The **Student Mark Management System** is a web-based application developed using Java, Spring Boot, and MySQL. It helps manage student academic records efficiently by allowing users to add, view, search, update, and delete student marks.

The application provides RESTful APIs for managing student information and academic performance. It also includes a simple web interface to interact with the system.

## 🎯 Objectives

- To maintain student marks and academic records digitally.
- To reduce manual record-keeping.
- To provide easy access to student information.
- To perform CRUD operations efficiently.
- To generate student performance reports based on marks and subjects.

## 🚀 Features

- **Add Student:** Add student details, subject, marks, and exam date.
- **View Students:** Retrieve all student records.
- **Search Student:** Find student records using Student ID.
- **Update Student:** Modify existing student details and marks.
- **Delete Student:** Remove student records from the database.
- **Marks Threshold Report:** Retrieve students who scored above a specified minimum mark.
- **Subject-wise Report:** Retrieve student records based on a particular subject.
- **Top Scorers Report:** Display students with the highest marks.
- **Input Validation:** Validate student names, subjects, marks, and exam dates.
- **Exception Handling:** Handle errors such as invalid requests and records not found.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot 3.3.5 | Application development |
| Spring Data JPA | Database operations |
| MySQL | Database management |
| Maven | Dependency management and build |
| HTML | Frontend structure |
| CSS | Frontend styling |
| JavaScript | Frontend functionality |
| REST API | Communication between frontend and backend |

## 🏗️ Project Architecture

The project follows a layered architecture:

1. **Controller Layer:** Handles HTTP requests and REST API endpoints.
2. **Service Layer:** Contains business logic and validation.
3. **Repository Layer:** Communicates with the MySQL database using Spring Data JPA.
4. **Entity Layer:** Represents the student marks database table.
5. **DTO Layer:** Transfers student information between application layers.
6. **Exception Layer:** Handles application errors and exceptions.

## 📂 Project Structure

```text
StudentMarkManagementSystem/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/marks/
│       │       ├── StudentMarkManagementApplication.java
│       │       │
│       │       ├── controller/
│       │       │   └── MarkController.java
│       │       │
│       │       ├── dto/
│       │       │   └── StudentMarkDTO.java
│       │       │
│       │       ├── entity/
│       │       │   └── StudentMark.java
│       │       │
│       │       ├── exception/
│       │       │   ├── GlobalExceptionHandler.java
│       │       │   └── ResourceNotFoundException.java
│       │       │
│       │       ├── repository/
│       │       │   └── MarkRepository.java
│       │       │
│       │       └── service/
│       │           ├── MarkService.java
│       │           └── MarkServiceImpl.java
│       │
│       └── resources/
│           ├── application.properties
│           ├── schema.sql
│           └── static/
│               ├── index.html
│               └── test.html
│
├── pom.xml
└── README.md
```

## ⚙️ Installation and Setup

Follow these steps to run the project locally.

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Open the cloned project in IntelliJ IDEA, Eclipse, or Visual Studio Code.

### Step 3: Install Requirements

Make sure you have installed:

- Java JDK 17 or above
- MySQL Server
- Maven
- Visual Studio Code or IntelliJ IDEA

### Step 4: Configure MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE student_marks_db;
```

Open `src/main/resources/application.properties` and configure your MySQL username and password:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_marks_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC

spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Replace `YOUR_MYSQL_PASSWORD` with your actual MySQL password.

### Step 5: Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run the main Java class:

```text
StudentMarkManagementApplication.java
```

### Step 6: Open the Application

After successfully starting the Spring Boot application, open:

```text
http://localhost:8080
```

The student marks management web interface will be displayed.

## 🔗 REST API Endpoints

Base URL:

```text
http://localhost:8080/api/v1/marks
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/marks` | Add student marks |
| GET | `/api/v1/marks` | View all students |
| GET | `/api/v1/marks/{studentId}` | Search student by ID |
| PUT | `/api/v1/marks/{studentId}` | Update student marks |
| DELETE | `/api/v1/marks/{studentId}` | Delete student record |
| GET | `/api/v1/marks/reports/threshold?minMarks=75` | Filter by minimum marks |
| GET | `/api/v1/marks/reports/subject?subject=Java` | Filter by subject |
| GET | `/api/v1/marks/reports/top?limit=5` | Get top scorers |

## 📥 Sample JSON Request

To add a new student, send a POST request with the following JSON:

```json
{
  "studentName": "Rahul",
  "subject": "Java",
  "marks": 85,
  "examDate": "2026-12-08"
}
```

## 🗄️ Database Structure

**Database Name:** `student_marks_db`

**Table Name:** `StudentMarks`

| Column Name | Data Type | Description |
|---|---|---|
| StudentID | INT | Primary key, auto-increment |
| StudentName | VARCHAR(100) | Student name |
| Subject | VARCHAR(50) | Subject name |
| Marks | INT | Marks obtained (0–100) |
| ExamDate | DATE | Examination date |

## 🔒 Validation and Exception Handling

The application includes validation rules to maintain data accuracy:

- Student name cannot be empty.
- Subject cannot be empty.
- Student name must not exceed 100 characters.
- Subject must not exceed 50 characters.
- Marks must be between 0 and 100.
- Exam date is mandatory.
- Appropriate error responses are provided when a student record is not found.

## 🔮 Future Enhancements

- Student login and authentication.
- Admin dashboard.
- Graphical representation of student performance.
- Export student reports into PDF or Excel.
- Attendance management.
- Grade calculation and result generation.

## 👨‍💻 Author

**Developed as an academic project.**

## 📜 License

This project is intended for educational and learning purposes.

-------------------------------------------------------------------------------------------

Screenshot

--------------------------------------------------------------------------------------------


##output 1:

<img width="1916" height="796" alt="add student" src="https://github.com/user-attachments/assets/65a559ca-8271-4337-8ac3-3233402b0ca0" />


##output 2:

<img width="1607" height="961" alt="delete student" src="https://github.com/user-attachments/assets/f5a2f40b-cff5-48b9-a3a6-4e59eb573ad7" />


 ##output 3:

<img width="1647" height="432" alt="search student" src="https://github.com/user-attachments/assets/84d2958b-fde3-47e5-9669-5a5c204579b7" />

##output 4:

<img width="1552" height="610" alt="update student" src="https://github.com/user-attachments/assets/b957fa70-65d9-4517-a55c-7d2fa7242c27" />

##output 5:

<img width="1372" height="961" alt="view student" src="https://github.com/user-attachments/assets/cab29604-71eb-4fa9-8511-53fb56f3b914" />
