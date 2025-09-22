# enrollment-service
Run with `mvn spring-boot:run`. Database config in src/main/resources/application.yml (schema: enrollment_db). Create DB before running:
`CREATE DATABASE enrollment_db;`

The service calls student-service (http://localhost:8081) and course-service (http://localhost:8082) using RestTemplate.
