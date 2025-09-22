package com.example.studentservice.service;

import com.example.studentservice.dto.StudentDTO;

import java.util.List;

public interface StudentService {
    StudentDTO createStudent(StudentDTO dto);
    StudentDTO getStudent(Long id);
    List<StudentDTO> getAllStudents();
}
