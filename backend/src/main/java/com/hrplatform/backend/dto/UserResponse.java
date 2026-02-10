package com.hrplatform.backend.dto;

public class UserResponse {

    private String id;
    private String email;
    private String role;

    // No-args constructor (required by Spring)
    public UserResponse() {
    }

    // ✅ THIS is the constructor your controller needs
    public UserResponse(String id, String email, String role) {
        this.id = id;
        this.email = email;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
