package com.example.studentservice.service.impl;

import com.example.studentservice.dto.StudentDTO;
import com.example.studentservice.entity.Student;
import com.example.studentservice.exception.NotFoundException;
import com.example.studentservice.repository.StudentRepository;
import com.example.studentservice.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) { this.repo = repo; }

    @Override
    public StudentDTO createStudent(StudentDTO dto) {
        Student s = new Student(dto.getName(), dto.getAge(), dto.getCourse());
        s = repo.save(s);
        return mapToDto(s);
    }

    @Override
    public StudentDTO getStudent(Long id) {
        Student s = repo.findById(id).orElseThrow(() -> new NotFoundException("Student not found"));
        return mapToDto(s);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return repo.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    private StudentDTO mapToDto(Student s) {
        return new StudentDTO(s.getId(), s.getName(), s.getAge(), s.getCourse());
    }
}
