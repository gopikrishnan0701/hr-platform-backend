package com.hrplatform.backend.model;

import org.springframework.data.annotation.Id;

public class Admin {

    @Id
    private String id;
    private String email;
    private String password;

    public String getEmail() { return email; }
    public String getPassword() { return password; }
}
