package com.example.springvalidation.Entities;

import jakarta.validation.constraints.NotBlank;

public class LoginData {


    @NotBlank(message = "Username cannot be blank")
    private String username;
    private String email;
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {
        return "LoginData [username=" + username + ", email=" + email + "]";
    }
    



}
