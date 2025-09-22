package com.example.enrollmentservice.controller;

import com.example.enrollmentservice.dto.EnrollmentResponseDTO;
import com.example.enrollmentservice.entity.Enrollment;
import com.example.enrollmentservice.exception.BadRequestException;
import com.example.enrollmentservice.exception.NotFoundException;
import com.example.enrollmentservice.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class EnrollmentController {

    private final EnrollmentRepository repo;
    private final RestTemplate rest;
    @Value("${services.student}") private String studentServiceBase;
    @Value("${services.course}") private String courseServiceBase;

    public EnrollmentController(EnrollmentRepository repo, RestTemplate rest) {
        this.repo = repo; this.rest = rest;
    }

    @PostMapping("/enroll/{studentId}/{courseId}")
    public ResponseEntity<?> enroll(@PathVariable Long studentId, @PathVariable Long courseId) {
        // validate student exists
        try {
            var student = rest.getForObject(studentServiceBase + "/students/" + studentId, Object.class);
            if (student == null) throw new NotFoundException("Student not found");
        } catch (RestClientException ex) {
            throw new NotFoundException("Student not found");
        }
        // validate course exists
        try {
            var course = rest.getForObject(courseServiceBase + "/courses/" + courseId, Object.class);
            if (course == null) throw new NotFoundException("Course not found");
        } catch (RestClientException ex) {
            throw new NotFoundException("Course not found");
        }
        // save enrollment
        Enrollment e = new Enrollment(studentId, courseId);
        e = repo.save(e);
        return ResponseEntity.status(201).body(e);
    }

    @GetMapping("/enrollments/{studentId}")
    public ResponseEntity<EnrollmentResponseDTO> getEnrollments(@PathVariable Long studentId) {
        // fetch student (to return name and for 404)
        var student = rest.getForObject(studentServiceBase + "/students/" + studentId, java.util.Map.class);
        if (student == null) throw new NotFoundException("Student not found");
        String studentName = (String) student.getOrDefault("name", "#");

        List<Enrollment> enrollments = repo.findByStudentId(studentId);
        List<String> courses = enrollments.stream().map(e -> {
            try {
                var c = rest.getForObject(courseServiceBase + "/courses/" + e.getCourseId(), java.util.Map.class);
                if (c == null) throw new RuntimeException();
                return (String) c.getOrDefault("courseName", "#");
            } catch (Exception ex) {
                return "<unknown>";
            }
        }).collect(Collectors.toList());

        return ResponseEntity.ok(new EnrollmentResponseDTO(studentName, courses));
    }
}
