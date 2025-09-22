package com.example.courseservice.controller;

import com.example.courseservice.dto.CourseDTO;
import com.example.courseservice.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<CourseDTO> addCourse(@Valid @RequestBody CourseDTO dto) {
        CourseDTO created = service.createCourse(dto);
        return ResponseEntity.created(URI.create("/courses/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> getCourse(@PathVariable Long id) { return ResponseEntity.ok(service.getCourse(id)); }

    @GetMapping
    public ResponseEntity<List<CourseDTO>> getAll() { return ResponseEntity.ok(service.getAllCourses()); }
}
