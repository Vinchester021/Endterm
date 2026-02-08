package com.example.endterm.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class EnrollmentCreateRequestDto {

    @Min(value = 1, message = "studentId must be > 0")
    private int studentId;

    @JsonAlias({"courseId", "courseID", "CourseId", "course_id"})
    @Min(value = 1, message = "courseId must be > 0")
    private int courseId;

    @NotNull(message = "enrolledAt must not be null")
    private LocalDate enrolledAt;

    public EnrollmentCreateRequestDto() {}

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public LocalDate getEnrolledAt() { return enrolledAt; }
    public void setEnrolledAt(LocalDate enrolledAt) { this.enrolledAt = enrolledAt; }
}

