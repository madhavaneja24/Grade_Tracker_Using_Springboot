# GradeTracker

Simple Grade Tracker using Java Spring Boot + MongoDB + Thymeleaf (Bootstrap-based UI).

## Requirements
- Java 17+
- Maven
- MongoDB running locally (or update `spring.data.mongodb.uri` in `src/main/resources/application.properties`)

## How to run (IntelliJ)
1. Extract the zip.
2. Open the project folder in IntelliJ as a Maven project.
3. Make sure MongoDB is running (default URI `mongodb://localhost:27017/gradetracker`).
4. Run `GradeTrackerApplication.java` from IntelliJ (Run -> Run).
5. Open http://localhost:8080 in your browser.

## Features
- Signup / Login
- Roles: TEACHER and STUDENT
- Passwords stored hashed with BCrypt
- Teacher can add/edit/delete students and edit grades
- Teacher can add new teacher accounts from dashboard
- Students can only view their own grades

## Notes
- This is a minimal starter project. For production you should:
  - Add proper session security (Spring Security).
  - Add input validation and CSRF protection.
  - Add pagination and richer UI features.
Enjoy!
