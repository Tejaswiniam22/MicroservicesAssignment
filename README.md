Microservices Student Management System
Three separate Spring Boot projects:
- student-service (port 8081) -> manages students
- course-service (port 8082) -> manages courses
- enrollment-service (port 8083) -> manages enrollments and calls other services via RestTemplate

Instructions:
1. Ensure Java 17, Maven and PostgreSQL are installed.
2. Create three databases:
   - CREATE DATABASE student_db;
   - CREATE DATABASE course_db;
   - CREATE DATABASE enrollment_db;
3. Update postgres username/password in each project's application.yml.
4. Start services in any order (student and course must be up before enroll endpoints are used):
   - cd student-service && mvn spring-boot:run
   - cd course-service && mvn spring-boot:run
   - cd enrollment-service && mvn spring-boot:run
5. Example requests:
   POST http://localhost:8081/students  {"name":"Alice","age":22,"course":"CS"}
   POST http://localhost:8082/courses   {"courseName":"Spring Boot","duration":"3 months"}
   POST http://localhost:8083/enroll/1/1
   GET  http://localhost:8083/enrollments/1
