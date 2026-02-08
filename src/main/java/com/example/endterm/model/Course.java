package com.example.endterm.model;

import com.example.endterm.exception.InvalidInputException;


public class Course {

    private int id;
    private String name;
    private String level;
    private double price;
    private int teacherId;

    public Course() {
    }

    public Course(int id, String name, String level, double price, int teacherId) {
        this.id = id;
        setName(name);
        setLevel(level);
        setPrice(price);
        setTeacherId(teacherId);
    }

    public void validate() {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Course name must not be empty");
        }
        if (level == null || level.trim().isEmpty()) {
            throw new InvalidInputException("Course level must not be empty");
        }
        if (price <= 0) {
            throw new InvalidInputException("Course price must be > 0");
        }
        if (teacherId <= 0) {
            throw new InvalidInputException("TeacherId must be > 0");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        validate();
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
        validate();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
        validate();
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
        validate();
    }
}
