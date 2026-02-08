package com.example.endterm.dto;

import java.time.LocalDate;

public class EnrollmentResponseDto {
    private int id;
    private int studentId;
    private int courseId;
    private LocalDate enrolledAt;

    public EnrollmentResponseDto(int id, int studentId, int courseId, LocalDate enrolledAt) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrolledAt = enrolledAt;
    }

    public int getId() { return id; }
    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }
    public LocalDate getEnrolledAt() { return enrolledAt; }
}
