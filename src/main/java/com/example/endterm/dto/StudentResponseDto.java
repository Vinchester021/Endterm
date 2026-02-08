package com.example.endterm.dto;

public class StudentResponseDto {
    private int id;
    private String name;
    private String email;
    private String course;
    private String level;

    public StudentResponseDto(int id, String name, String email, String course, String level) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.level = level;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public String getLevel() { return level; }
}
