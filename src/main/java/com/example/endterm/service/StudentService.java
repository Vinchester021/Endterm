package com.example.endterm.service;

import com.example.endterm.dto.StudentResponseDto;
import com.example.endterm.exception.ResourceNotFoundException;
import com.example.endterm.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<StudentResponseDto> getAllStudents() {
        return repository.findAll();
    }

    public StudentResponseDto getStudentById(int id) {
        StudentResponseDto dto = repository.findById(id);
        if (dto == null) {
            throw new ResourceNotFoundException("Enrollment with id=" + id + " not found");
        }
        return dto;
    }

}
