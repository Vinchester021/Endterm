package com.example.endterm.model;

import com.example.endterm.exception.InvalidInputException;

public class Student extends PersonBase {

    private int personId;
    private String level;
    private int discountPercent;

    public Student() {

    }

    public Student(int id, String name, String email, int personId, String level, int discountPercent) {
        super(id, name, email, "STUDENT");
        setPersonId(personId);
        setLevel(level);
        setDiscountPercent(discountPercent);
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }


    public double calculateMonthlyPayOrDiscountValue() {
        return discountPercent;
    }

    @Override
    public void validate() {
        super.validate();
        if (personId <= 0) {
            throw new InvalidInputException("PersonId must be > 0");
        }
        if (level == null || level.trim().isEmpty()) {
            throw new InvalidInputException("Student level must not be empty");
        }
        if (discountPercent < 0 || discountPercent > 50) {
            throw new InvalidInputException("Discount percent must be 0..50");
        }
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        if (personId <= 0) {
            throw new InvalidInputException("PersonId must be > 0");
        }
        this.personId = personId;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level == null || level.trim().isEmpty()) {
            throw new InvalidInputException("Student level must not be empty");
        }
        this.level = level.trim();
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(int discountPercent) {
        if (discountPercent < 0 || discountPercent > 50) {
            throw new InvalidInputException("Discount percent must be 0..50");
        }
        this.discountPercent = discountPercent;
    }
}
