package com.example.courseservice.service;

import com.example.courseservice.dto.CourseDTO;

import java.util.List;

public interface CourseService {
    CourseDTO createCourse(CourseDTO dto);
    CourseDTO getCourse(Long id);
    List<CourseDTO> getAllCourses();
}
