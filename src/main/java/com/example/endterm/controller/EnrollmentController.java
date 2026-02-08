package com.example.endterm.controller;

import com.example.endterm.dto.EnrollmentCreateRequestDto;
import com.example.endterm.dto.EnrollmentResponseDto;
import com.example.endterm.dto.EnrollmentUpdateRequestDto;
import com.example.endterm.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<EnrollmentResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public EnrollmentResponseDto getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponseDto create(@Valid @RequestBody EnrollmentCreateRequestDto req) {
        return service.create(req);
    }

    @PutMapping("/{id}")
    public EnrollmentResponseDto update(@PathVariable int id, @Valid @RequestBody EnrollmentUpdateRequestDto req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}
