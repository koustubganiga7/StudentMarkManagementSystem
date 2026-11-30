# Student Mark Management System REST API

Spring Boot 3.3.5 + Java 17 + Spring Data JPA + MySQL. This is a Maven project that can be imported directly into Eclipse.

## 1. Requirements
- JDK 17 or later (configure Eclipse to use JDK 17)
- Eclipse IDE for Enterprise Java and Web Developers (or Eclipse with Spring Tools)
- MySQL Server 8.x
- Internet connection on the first Maven build so dependencies can download

## 2. Configure MySQL
Start MySQL, then open MySQL Workbench or a MySQL terminal and run `src/main/resources/schema.sql`.

In `src/main/resources/application.properties`, set the username and password to your own MySQL credentials. The ZIP currently uses:
- username: `root`
- password: `root`

Change `spring.datasource.password` if your MySQL root password is different. The JDBC URL creates the database automatically if permitted; running schema.sql manually is also fine.

## 3. Import into Eclipse
1. Extract the ZIP.
2. Open Eclipse.
3. Select **File > Import > Maven > Existing Maven Projects**.
4. Browse to the extracted `StudentMarkManagementSystem` folder.
5. Select the `pom.xml` and click **Finish**.
6. Wait for Maven dependencies to finish downloading.
7. Right-click `StudentMarkManagementApplication.java` > **Run As > Java Application** (or Spring Boot App).

If Eclipse shows a Java version error: right-click project > Properties > Java Compiler and select 17; also check Java Build Path > Libraries uses JDK 17.

## 4. API endpoints
Base URL: `http://localhost:8080/api/v1/marks`

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/v1/marks` | Add a mark record (201) |
| GET | `/api/v1/marks` | Display all records (200) |
| GET | `/api/v1/marks/{studentId}` | Get one record (200) |
| PUT | `/api/v1/marks/{studentId}` | Update a record (200) |
| DELETE | `/api/v1/marks/{studentId}` | Delete a record (204) |
| GET | `/api/v1/marks/reports/threshold?minMarks=75` | Marks greater than or equal to threshold |
| GET | `/api/v1/marks/reports/subject?subject=Java` | Case-insensitive subject search |
| GET | `/api/v1/marks/reports/top?limit=3` | Top N scorers, highest marks first |

## 5. Test the API
A browser can directly test GET endpoints. For POST, PUT and DELETE use Eclipse's built-in HTTP client if available, curl, or another REST client.

### Add record (POST)
URL: `http://localhost:8080/api/v1/marks`
Header: `Content-Type: application/json`
Body:
```json
{
  "studentName": "Aarav Sharma",
  "subject": "Java",
  "marks": 92,
  "examDate": "2026-11-20"
}
```
The response should be HTTP 201 and include the generated `studentId`.

### Add two more sample records
```json
{
  "studentName": "Diya Rao",
  "subject": "Database",
  "marks": 86,
  "examDate": "2026-11-20"
}
```
```json
{
  "studentName": "Rohan Kumar",
  "subject": "Java",
  "marks": 98,
  "examDate": "2026-11-20"
}
```

### Example GET URLs
- All records: `http://localhost:8080/api/v1/marks`
- Record 1: `http://localhost:8080/api/v1/marks/1`
- Threshold: `http://localhost:8080/api/v1/marks/reports/threshold?minMarks=80`
- Subject: `http://localhost:8080/api/v1/marks/reports/subject?subject=java`
- Top 2: `http://localhost:8080/api/v1/marks/reports/top?limit=2`

### curl examples (Mac/Linux terminal)
Add:
```bash
curl -X POST http://localhost:8080/api/v1/marks -H "Content-Type: application/json" -d '{"studentName":"Aarav Sharma","subject":"Java","marks":92,"examDate":"2026-11-20"}'
```
Update:
```bash
curl -X PUT http://localhost:8080/api/v1/marks/1 -H "Content-Type: application/json" -d '{"studentName":"Aarav Sharma","subject":"Java","marks":95,"examDate":"2026-11-20"}'
```
Delete:
```bash
curl -X DELETE http://localhost:8080/api/v1/marks/1
```

## 6. Validation and error handling
- Marks must be between 0 and 100 inclusive.
- Student name and subject cannot be blank.
- Subject and name length limits match the database schema.
- Exam date is required and must use `yyyy-MM-dd`.
- Invalid input returns HTTP 400 with a JSON error.
- Missing student ID returns HTTP 404 with a JSON error.
- Delete returns HTTP 204 with no response body.

## 7. Layer structure
- Presentation: `controller/MarkController`
- Business: `service/MarkService`, `service/MarkServiceImpl`
- Persistence: `repository/MarkRepository`, `entity/StudentMark`
- Database: MySQL `StudentMarks` table
- DTO and centralized exception handling: `dto/`, `exception/`

Note: The requirement calls the dynamic ranking method `findTopNByOrderByMarksDesc(Pageable)`. Spring Data derived-query keywords use a numeric literal after `Top` (for example `findTop5...`), so this project uses the correct dynamic equivalent `findAllByOrderByMarksDesc(Pageable)` and passes `PageRequest.of(0, limit)` from the service. This supports any requested N without changing the repository method.
