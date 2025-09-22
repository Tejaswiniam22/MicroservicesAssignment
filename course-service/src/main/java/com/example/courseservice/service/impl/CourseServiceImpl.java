package com.example.courseservice.service.impl;

import com.example.courseservice.dto.CourseDTO;
import com.example.courseservice.entity.Course;
import com.example.courseservice.exception.NotFoundException;
import com.example.courseservice.repository.CourseRepository;
import com.example.courseservice.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repo;

    public CourseServiceImpl(CourseRepository repo) { this.repo = repo; }

    @Override
    public CourseDTO createCourse(CourseDTO dto) {
        Course c = new Course(dto.getCourseName(), dto.getDuration());
        c = repo.save(c);
        return mapToDto(c);
    }

    @Override
    public CourseDTO getCourse(Long id) {
        Course c = repo.findById(id).orElseThrow(() -> new NotFoundException("Course not found"));
        return mapToDto(c);
    }

    @Override
    public List<CourseDTO> getAllCourses() {
        return repo.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    private CourseDTO mapToDto(Course c) {
        return new CourseDTO(c.getId(), c.getCourseName(), c.getDuration());
    }
}
