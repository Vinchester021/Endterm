package com.example.endterm.model;

import com.example.endterm.exception.InvalidInputException;

public class Teacher extends PersonBase {

    private int personId;          // FK to persons.id
    private String specialization;
    private double salaryPerMonth;

    public Teacher() {
    }

    public Teacher(int id,
                   String name,
                   String email,
                   int personId,
                   String specialization,
                   double salaryPerMonth) {

        super(id, name, email, "TEACHER");
        setPersonId(personId);
        setSpecialization(specialization);
        setSalaryPerMonth(salaryPerMonth);
    }

    @Override
    public String getRole() {
        return "TEACHER";
    }


    public double calculateMonthlyPayOrDiscountValue() {
        return salaryPerMonth;
    }

    @Override
    public void validate() {
        super.validate();

        if (personId <= 0) {
            throw new InvalidInputException("PersonId must be > 0");
        }
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new InvalidInputException("Specialization must not be empty");
        }
        if (salaryPerMonth <= 0) {
            throw new InvalidInputException("Salary must be > 0");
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

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new InvalidInputException("Specialization must not be empty");
        }
        this.specialization = specialization.trim();
    }

    public double getSalaryPerMonth() {
        return salaryPerMonth;
    }

    public void setSalaryPerMonth(double salaryPerMonth) {
        if (salaryPerMonth <= 0) {
            throw new InvalidInputException("Salary must be > 0");
        }
        this.salaryPerMonth = salaryPerMonth;
    }
}
