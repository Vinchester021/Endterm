package com.example.endterm.patterns;

import com.example.endterm.exception.InvalidInputException;
import com.example.endterm.model.Enrollment;

import java.time.LocalDate;

public class EnrollmentBuilder {

    private Integer studentId;
    private Integer courseId;
    private LocalDate enrolledAt;

    public EnrollmentBuilder studentId(int studentId) {
        this.studentId = studentId;
        return this;
    }

    public EnrollmentBuilder courseId(int courseId) {
        this.courseId = courseId;
        return this;
    }

    public EnrollmentBuilder enrolledAt(LocalDate enrolledAt) {
        this.enrolledAt = enrolledAt;
        return this;
    }

    public Enrollment build() {
        if (studentId == null || studentId <= 0) {
            throw new InvalidInputException("studentId must be > 0");
        }
        if (courseId == null || courseId <= 0) {
            throw new InvalidInputException("courseId must be > 0");
        }
        if (enrolledAt == null) {
            throw new InvalidInputException("enrolledAt must not be null");
        }
        return new Enrollment(0, studentId, courseId, enrolledAt);
    }
}
