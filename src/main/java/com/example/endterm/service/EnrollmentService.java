package com.example.endterm.service;

import com.example.endterm.dto.EnrollmentCreateRequestDto;
import com.example.endterm.dto.EnrollmentResponseDto;
import com.example.endterm.dto.EnrollmentUpdateRequestDto;
import com.example.endterm.exception.ResourceNotFoundException;
import com.example.endterm.model.Enrollment;
import com.example.endterm.patterns.EnrollmentBuilder;
import com.example.endterm.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repository;

    public EnrollmentService(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public List<EnrollmentResponseDto> getAll() {
        return repository.findAll();
    }

    public EnrollmentResponseDto getById(int id) {
        EnrollmentResponseDto dto = repository.findById(id);
        if (dto == null) {
            throw new ResourceNotFoundException("Enrollment with id=" + id + " not found");
        }
        return dto;
    }

    public EnrollmentResponseDto create(EnrollmentCreateRequestDto req) {

        Enrollment enrollment = new EnrollmentBuilder()
                .studentId(req.getStudentId())
                .courseId(req.getCourseId())
                .enrolledAt(req.getEnrolledAt())
                .build();


        int newId = repository.insert(enrollment.getStudentId(), enrollment.getCourseId(), enrollment.getEnrolledAt());
        return getById(newId);
    }

    public EnrollmentResponseDto update(int id, EnrollmentUpdateRequestDto req) {
        // убеждаемся что существует
        getById(id);

        int updated = repository.update(id, req.getStudentId(), req.getCourseId(), req.getEnrolledAt());
        if (updated == 0) {
            throw new ResourceNotFoundException("Enrollment with id=" + id + " not found");
        }
        return getById(id);
    }

    public void delete(int id) {
        int deleted = repository.delete(id);
        if (deleted == 0) {
            throw new ResourceNotFoundException("Enrollment with id=" + id + " not found");
        }
    }
}
