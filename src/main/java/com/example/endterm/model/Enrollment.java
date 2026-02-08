package com.example.endterm.model;

import com.example.endterm.exception.InvalidInputException;
import java.time.LocalDate;

public class Enrollment {

    private int id;
    private int studentId;
    private int courseId;
    private LocalDate enrolledAt;

    public Enrollment() {}

    public Enrollment(int id, int studentId, int courseId, LocalDate enrolledAt) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrolledAt = enrolledAt;
        validate();
    }

    public void validate() {
        if (studentId <= 0) {
            throw new InvalidInputException("StudentId must be > 0");
        }
        if (courseId <= 0) {
            throw new InvalidInputException("CourseId must be > 0");
        }
        if (enrolledAt == null) {
            throw new InvalidInputException("EnrolledAt must not be null");
        }
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public LocalDate getEnrolledAt() { return enrolledAt; }
    public void setEnrolledAt(LocalDate enrolledAt) {
        this.enrolledAt = enrolledAt;
    }
}
