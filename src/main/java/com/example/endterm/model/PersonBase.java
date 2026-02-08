package com.example.endterm.model;

import com.example.endterm.exception.InvalidInputException;

public abstract class PersonBase {

    protected int id;
    protected String name;
    protected String email;
    protected String role;

    protected PersonBase() {

    }

    protected PersonBase(int id, String name, String email, String role) {
        this.id = id;
        setName(name);
        setEmail(email);
        this.role = role;
    }


    public abstract String getRole();


    public void validate() {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name must not be empty");
        }
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new InvalidInputException("Email must be valid");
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
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name must not be empty");
        }
        this.name = name.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new InvalidInputException("Email must be valid");
        }
        this.email = email.trim();
    }

    public String getRoleField() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
