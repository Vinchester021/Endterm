package com.example.endterm.controller;

import com.example.endterm.dto.StudentResponseDto;
import com.example.endterm.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/students")
    public List<StudentResponseDto> getStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public StudentResponseDto getStudentById(@PathVariable("id") int id) {
        return service.getStudentById(id);
    }
}
